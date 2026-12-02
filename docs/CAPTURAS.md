# Capturas de código para el informe

Tomarlas en Android Studio, con el nombre del archivo visible, ajuste de línea y texto legible. Los paneles o bordes de Codex no deben aparecer. Se pueden plegar los imports y las funciones heredadas del widget para mostrar el fragmento solicitado.

| Archivo | Mostrar |
|---|---|
| app/build.gradle.kts | Dependencia work-runtime-ktx y configuración de Compose. |
| AndroidManifest.xml | Permiso POST_NOTIFICATIONS y receptor PomodoroReceiver. Dividir si es necesario. |
| MainActivity.kt | requestNotificationPermission y llamada desde onCreate. |
| PomodoroViewModel.kt | Estados y tiempos normales/de prueba; startFocusSession y startBreakSession; CountDownTimer con onTick/onFinish; pauseTimer/resumeTimer/resetTimer; showNotification que encola el trabajo. Usar varias imágenes. |
| PomodoroNotificationWorker.kt | doWork, permiso, generación, notificación y createChannel. |
| PomodoroNotificationFactory.kt | Texto/BigTextStyle, icono/color y PendingIntent/acciones. Usar dos capturas. |
| PomodoroReceiver.kt | Enrutamiento de las acciones de la notificación. |
| PomodoroUI.kt | Observación del ViewModel y selector Prueba rápida. |
| ic_focus_notification.xml | Icono monocromático personalizado. |

Las capturas y grabaciones del emulador las prepara Codex. El informe se completará con las capturas del alumno y conservará los tiempos reales de la demostración y las limitaciones comprobadas.
