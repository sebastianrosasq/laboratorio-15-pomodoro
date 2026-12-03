# Estado del laboratorio 15

## Implementación

Fork creado a partir de develop del profesor (8c7b36b). Se conservaron base-docente y guiada. Los commits propios se hicieron por tema, en inglés, en codex/lab15.

Se adaptó la configuración local a AGP 8.11.1 y Gradle 8.14.3 con JDK 17. Se mantuvieron los componentes originales de Pomodoro, widgets y las fuentes Wear OS. Solo se compiló el módulo app, que es el requerido por el laboratorio; no se acredita funcionamiento en un reloj.

Se incorporaron el Worker real para entregar avisos, el modo debug visible de 20/12 segundos, y la personalización mediante icono monocromático, texto expandible, colores y acciones. CountDownTimer sigue controlando la duración y ViewModel conserva estados observables. El modo normal mantiene 25/5 minutos.

## Comprobaciones

Compilación inicial: BUILD SUCCESSFUL en 5 min 33 s. Versión guiada: BUILD SUCCESSFUL en 9 s tras corregir un fragmento sobrante de la pantalla. Versión personalizada: assembleDebug y lintDebug terminaron con BUILD SUCCESSFUL en 1 min 3 s. Lint: 0 errores, 73 advertencias y 2 sugerencias. No se ejecutaron pruebas unitarias o baterías de regresión.

En el emulador Lab67_Check se observaron los tres avisos de fase con intervalos cortos identificados, la pausa estable en 00:18 en dos capturas y la reanudación a 00:13 sin reiniciar la sesión al abrir la notificación. Se grabaron dos videos. Los resultados no acreditan funcionamiento después de matar el proceso ni temporización exacta con el dispositivo dormido.

También se comprobó Detener desde la notificación: desapareció el aviso y el contador quedó estable en 00:20 / 0% en dos capturas. Se publicaron codex/lab15, los tags base-docente/guiada y los dos videos en el fork del alumno; GitHub Pages fue activado. No se hizo push a main ni PR al docente.

Se añadió un criterio de JVM 17 para el daemon de Gradle, evitando que la versión de JBR usada por el IDE cambie la compatibilidad del proyecto.

Pendientes del cierre actual: recibir capturas del código y completar Word/PDF sobre la guía del profesor. Los puntos adicionales no tienen tareas disponibles en la hoja consultada.

Corrección posterior: la detección automática de JVM falló en la apertura real del IDE. Se retiró ese criterio del repositorio y se configuró GRADLE_LOCAL_JAVA_HOME con el JDK 17 instalado en los archivos ignorados del equipo. :app:help --offline pasó (BUILD SUCCESSFUL, 52 s); los ajustes del IDE muestran Microsoft OpenJDK 17.0.20. La sincronización real queda en comprobación.

