"""Capturas y acciones del emulador para el laboratorio 15."""
import pathlib
import subprocess
import sys
import time

ADB = r"C:\Users\basti\AppData\Local\Android\Sdk\platform-tools\adb.exe"
ROOT = pathlib.Path(__file__).resolve().parent.parent
SHOTS = ROOT / "evidencias" / "emulador"
SHOTS.mkdir(parents=True, exist_ok=True)
VIDEOS = ROOT / "videos"
VIDEOS.mkdir(parents=True, exist_ok=True)
recording = None
recording_name = None


def adb(*args, **kwargs):
    return subprocess.run([ADB, "-s", "emulator-5554", *args], check=True, **kwargs)


def commands():
    if sys.argv[1:] != ["--interactive"]:
        yield from sys.argv[1:]
        return
    print("Sesión de emulador lista", flush=True)
    for line in sys.stdin:
        if line.strip() == "exit":
            return
        yield from line.split()
        print("Acciones terminadas", flush=True)


for command in commands():
    action, _, value = command.partition(":")
    if action == "ready":
        deadline = time.monotonic() + 120
        while time.monotonic() < deadline:
            state = subprocess.run([ADB, "-s", "emulator-5554", "shell", "getprop", "sys.boot_completed"], capture_output=True, timeout=5)
            if state.stdout.strip() == b"1":
                print("Emulador iniciado", flush=True)
                break
            time.sleep(2)
        else:
            raise TimeoutError("El emulador no terminó de iniciar")
    elif action == "shot":
        result = adb("exec-out", "screencap", "-p", stdout=subprocess.PIPE)
        (SHOTS / (value + ".png")).write_bytes(result.stdout)
        print("Captura:", value)
    elif action == "key":
        adb("shell", "input", "keyevent", value)
    elif action == "tap":
        adb("shell", "input", "tap", *value.split(","))
    elif action == "text":
        adb("shell", "input", "text", value.replace(" ", "%s"))
    elif action == "swipe":
        adb("shell", "input", "swipe", *value.split(","))
    elif action in ("down", "move", "up"):
        adb("shell", "input", "motionevent", action.upper(), *value.split(","))
    elif action == "wait":
        time.sleep(float(value))
    elif action == "start":
        adb("shell", "am", "start", "-n", value)
    elif action == "stop":
        adb("shell", "am", "force-stop", value)
    elif action == "shade":
        adb("shell", "cmd", "statusbar", "expand-notifications")
    elif action == "collapse":
        adb("shell", "cmd", "statusbar", "collapse")
    elif action == "install":
        adb("install", "-r", str(ROOT / "app/build/outputs/apk/debug/app-debug.apk"))
    elif action == "grant":
        adb("shell", "pm", "grant", "com.bpareja.pomodorotec", "android.permission.POST_NOTIFICATIONS")
    elif action == "top":
        result = adb("shell", "dumpsys", "activity", "activities", stdout=subprocess.PIPE, text=True, encoding="utf-8", errors="replace")
        print("\n".join(line.strip() for line in result.stdout.splitlines() if "topResumedActivity" in line))
    elif action == "record":
        recording_name, seconds = value.split(",")
        recording = subprocess.Popen([ADB, "-s", "emulator-5554", "shell", "screenrecord", "--time-limit", seconds, "/sdcard/" + recording_name + ".mp4"], stdin=subprocess.DEVNULL)
        time.sleep(2)
    elif action == "finish":
        if recording is None:
            raise ValueError("No hay grabación activa")
        recording.wait(timeout=180)
        if recording.returncode:
            raise RuntimeError("Falló la grabación del emulador")
        adb("pull", "/sdcard/" + recording_name + ".mp4", str(VIDEOS / (recording_name + ".mp4")))
        print("Video:", recording_name)
    elif action == "pull":
        adb("pull", "/sdcard/" + value + ".mp4", str(VIDEOS / (value + ".mp4")))
    else:
        raise ValueError("Acción no reconocida: " + command)
