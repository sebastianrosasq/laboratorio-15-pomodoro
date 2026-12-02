# Evidencias del laboratorio 15

## Comprobado

- Se conservó el origen del profesor en el tag base-docente y el desarrollo guiado en guiada.
- La configuración local compiló y la versión guiada terminó con BUILD SUCCESSFUL.
- La pantalla muestra 25:00 en el modo normal y explica los intervalos 25/5 minutos.
- La prueba rápida se activa explícitamente en debug y muestra 20 segundos de concentración y 12 de descanso. Las evidencias de transición usan esos tiempos; no acreditan una espera real de 25/5 minutos.
- Se observaron Inicio de concentración, Concentración terminada y Descanso terminado en el emulador Lab67_Check. Se guardó el video 01_notificaciones_guiadas.mp4 y sus capturas en evidencias/emulador.

## Por completar

Comprobación de los botones personalizados, captura y video de esa versión, capturas del código tomadas por el alumno y Word/PDF con enlaces públicos.

## Límites que deben conservarse en el informe

CountDownTimer controla la sesión dentro del proceso de la aplicación y WorkManager entrega los avisos encolados. No se ha implementado un servicio de temporizador persistente ni se afirma continuidad después de matar el proceso. El texto de tiempo de la notificación es una instantánea al emitirla, no un cronómetro permanente.

Las tareas adicionales de la hoja están marcadas como completadas; no se realizó inscripción ni se envió un PR al docente. No se atribuyen puntos adicionales ni funciones heredadas de otras contribuciones.

La pregunta que exige explicación personal debe ser revisada y expresada por el alumno. El informe no debe afirmar autoría sin asistencia si hubo apoyo en la preparación.
