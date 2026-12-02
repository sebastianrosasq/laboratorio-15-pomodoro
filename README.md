# Laboratorio 15: notificaciones Pomodoro

Fork de [PomodoroTec de BparejaTec](https://github.com/BparejaTec/PomodoroTec), utilizado como base del laboratorio de Programación en Móviles. Se conserva el historial original; las funciones heredadas de widgets, animaciones y Wear OS pertenecen a sus respectivos autores.

El temporizador conserva sesiones normales de 25 minutos de concentración y 5 de descanso. La versión debug permite activar explícitamente **Prueba rápida**, con intervalos de 20 y 12 segundos, para demostrar los cambios de fase sin confundirlos con los tiempos normales.

Los avisos se entregan mediante WorkManager y muestran un icono monocromático, texto expandible, colores por fase y acciones de pausa, reanudación, detención y salto del descanso. El tiempo mostrado en el aviso es una instantánea al emitirlo. El temporizador depende del proceso de la aplicación; no se afirma que siga activo después de matar el proceso.

## Ejecución

Abrir el proyecto en Android Studio con JDK 17, sincronizar Gradle y ejecutar el módulo app. Conceder el permiso de notificaciones en Android 13 o posterior. Las fuentes de Wear OS se conservan como referencia; las comprobaciones del laboratorio se realizaron sobre app.

Se conservan los tags base-docente y guiada. El trabajo del laboratorio está en codex/lab15.

## Videos

[Galería de demostraciones](https://sebastianrosasq.github.io/laboratorio-15-pomodoro/)

- [Descarga de la parte guiada](https://raw.githubusercontent.com/sebastianrosasq/laboratorio-15-pomodoro/codex/lab15/videos/01_notificaciones_guiadas.mp4)
- [Descarga de personalización y controles](https://raw.githubusercontent.com/sebastianrosasq/laboratorio-15-pomodoro/codex/lab15/videos/02_notificaciones_personalizadas.mp4)

La hoja de tareas adicionales consultada no tenía tareas disponibles. No se reclama una tarea de otro alumno ni puntos adicionales.
