# Evidencias del laboratorio 15

## Comprobado

- Se conservó el origen del profesor en el tag base-docente y el desarrollo guiado en guiada.
- La configuración local compiló y la versión guiada terminó con BUILD SUCCESSFUL.
- La pantalla muestra 25:00 en el modo normal y explica los intervalos 25/5 minutos.
- La prueba rápida se activa explícitamente en debug y muestra 20 segundos de concentración y 12 de descanso. Las evidencias de transición usan esos tiempos; no acreditan una espera real de 25/5 minutos.
- Se observaron Inicio de concentración, Concentración terminada y Descanso terminado en el emulador Lab67_Check. Se guardó el video 01_notificaciones_guiadas.mp4 y sus capturas en evidencias/emulador.

## Versión personalizada comprobada

El contador permaneció en 00:18 en dos capturas separadas mientras estaba pausado. Reanudar desde la notificación lo llevó a 00:13 al volver a la aplicación, sin reiniciar la sesión. Se observaron la notificación expandida, el icono y color personalizados y los cambios de fase. Detener retiró el aviso y dejó 00:20 / 0% estable en dos capturas. El modo corto sigue identificado como prueba.

Se guardaron 20 capturas del emulador y dos videos, y se publicaron en el fork del alumno. No hay capturas ni videos de Codex en estas evidencias.

## Por completar

Capturas del código tomadas por el alumno y Word/PDF con enlaces públicos.

## Límites que deben conservarse en el informe

CountDownTimer controla la sesión dentro del proceso de la aplicación y WorkManager entrega los avisos encolados. No se ha implementado un servicio de temporizador persistente ni se afirma continuidad después de matar el proceso. El texto de tiempo de la notificación es una instantánea al emitirla, no un cronómetro permanente.

Las tareas adicionales de la hoja están marcadas como completadas; no se realizó inscripción ni se envió un PR al docente. No se atribuyen puntos adicionales ni funciones heredadas de otras contribuciones.

La pregunta que exige explicación personal debe ser revisada y expresada por el alumno. El informe no debe afirmar autoría sin asistencia si hubo apoyo en la preparación.
