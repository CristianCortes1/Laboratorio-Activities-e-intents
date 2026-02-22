# MyMessenger Chat App

Aplicación de mensajería que simula una conversación entre un cliente y un empleado de una estación de servicio, incluyendo la interacción con un distribuidor de combustible.

## Criterios de Evaluación

### 1. Invocación de Actividades y Paso de Mensajes
La aplicación cumple con la guía del laboratorio al invocar una actividad desde otra y pasar mensajes entre ellas. Se utilizan `Intent` para iniciar las actividades y `putExtra()` para adjuntar los mensajes y el historial de la conversación.

### 2. Extensión de Funcionalidad (Chat Cliente-Estación y Estación-Distribuidor)
Se ha extendido la funcionalidad para crear un chat con los siguientes roles y características:

*   **Cliente (`CreateMessageActivity`):**
    *   Puede solicitar el precio del combustible.
    *   Puede consultar la disponibilidad de combustible.
    *   Puede realizar un pedido de combustible.
    *   Puede enviar mensajes personalizados.

*   **Estación de Servicio (`ReceiveMessageActivity`):**
    *   Recibe las solicitudes del cliente.
    *   Puede responder con el precio actual.
    *   Puede confirmar la disponibilidad.
    *   Puede procesar un pedido, lo que simula una comunicación con el distribuidor para confirmar y despachar el pedido.
    *   Puede enviar mensajes personalizados.

La comunicación entre la estación y el distribuidor se simula dentro de la `ReceiveMessageActivity` al seleccionar la opción "Procesar pedido".

### 3. Historial de Mensajes
La aplicación mantiene y muestra el historial completo de la conversación en ambas actividades. Cada vez que se envía un mensaje, el historial actualizado se pasa a la otra actividad, creando un eco de la conversación. El historial se muestra en un `TextView` en cada pantalla.

---

**Estudiante:** Cristian Cortes  
**Docente:** Gilberto Pedraza  
**Asignatura:** Desarrollo de aplicaciones para dispositivos convergentes