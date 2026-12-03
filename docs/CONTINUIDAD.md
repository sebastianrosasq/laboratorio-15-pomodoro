# Laboratorio 15: continuidad

## Encargo y origen

Trabajar la guía GLAB-S15-BPAREJA-2026-01.docx con el mismo método del laboratorio 14. Codex desarrolla, compila, maneja el emulador en segundo plano y prepara sus capturas y videos. El alumno toma únicamente las capturas del código cuando el proyecto esté preparado. El informe se completa sobre una copia de la guía original y distingue el apoyo recibido.

Fork público: sebastianrosasq/laboratorio-15-pomodoro. Base: develop de BparejaTec/PomodoroTec, commit 8c7b36b, conservada en base-docente. Trabajo en codex/lab15, sin push a main. La base ya incluye widgets, animaciones y notificaciones avanzadas aportadas por otras personas; no atribuirlas a este laboratorio.

## Plan antes de implementar

1. Ajustar la configuración de compilación a las herramientas locales y conservar el proyecto Android original y Wear OS.
2. Demostrar inicio, fin de concentración y fin de descanso. Mantener 25/5 minutos de uso normal y añadir un modo de demostración debug visible de 20/12 segundos. Incorporar el envío mediante un Worker de WorkManager y conservar CountDownTimer y ViewModel.
3. Marcar la versión guiada. Personalizar icono, texto, color y acciones con PendingIntent, con un máximo de tres acciones y sin reiniciar el contador al abrir una notificación.
4. Compilar y comprobar el recorrido en Lab67_Check; capturar y grabar solo el emulador. No ejecutar baterías unitarias o de regresión ajenas a este recorrido.
5. Solicitar las capturas precisas del código, preparar Word/PDF con enlaces y publicar el avance en el fork como en el laboratorio 14.

## Puntos adicionales

La hoja enlazada por la guía fue consultada el 2 de diciembre de 2026: todas sus tareas están marcadas como Completada. No hay una tarea libre que se pueda asignar sin coordinación. No editar asignaciones, duplicar tareas ni presentar un PR como puntos obtenidos. La fecha de junio de la guía es una referencia histórica; la hoja contiene cierres de noviembre/diciembre. La parte adicional queda documentada como no disponible hasta indicación del docente.

La guía pide una explicación personal de las notificaciones (No IA). Preparar evidencias y un apoyo técnico basado en el código, pero no afirmar que un texto generado se redactó sin asistencia; el alumno revisará esa explicación con sus palabras.

## Estado

Implementación y comprobación del módulo app completadas. La última compilación con lint pasó con 0 errores, 73 advertencias y 2 sugerencias. Se conservaron base-docente y guiada; la versión final está en codex/lab15, publicada en el fork del alumno con dos videos y una galería Pages. No hubo push a main ni PR al repositorio docente.

Se guardaron 20 capturas de emulador. Se observaron las tres notificaciones de fase, pausa estable, reanudación sin reinicio al abrir el aviso y detención con retirada de la notificación y contador estable. Las pruebas usan el modo visible de 20/12 segundos. Ver docs/EVIDENCIAS.md y docs/TAREAS.md para alcance y límites.

Siguiente paso: el alumno abre Android Studio y envía las capturas indicadas en docs/CAPTURAS.md. Después completar Word/PDF sobre la guía original y verificar todas las páginas y enlaces. Grupo sigue siendo un dato no proporcionado; no inventarlo. La sección de explicación personal solicitada por la guía se prepara como apoyo para revisión del alumno, sin afirmar autoría sin asistencia. No se necesitan más capturas de emulador salvo que se detecte un fallo nuevo.

## Corrección de sincronización del IDE
La apertura del alumno reveló que la detección del daemon JDK 17 desde JBR no encontraba la instalación local. Se retira gradle-daemon-jvm.properties y se configura el IDE mediante GRADLE_LOCAL_JAVA_HOME y .gradle/config.properties, ambos locales/ignorados, apuntando al JDK 17 instalado. El repositorio sigue exigiendo JDK 17 sin publicar rutas personales. Se comprueba sincronización antes de retomar capturas.

