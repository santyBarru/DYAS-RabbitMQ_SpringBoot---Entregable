package tutoriales.rabbitmq.spring;

/**
 * Receiver (Consumidor)
 * ---------------------
 * Esta clase representa el consumidor de mensajes en RabbitMQ.
 * Cuando llega un mensaje a la cola configurada, Spring llama
 * automáticamente al método receiveMessage() a través del
 * MessageListenerAdapter definido en RabbitMqConfig.
 */
public class Receiver {

    // Nombre del método que Spring usará para entregar los mensajes.
    // Se referencia desde RabbitMqConfig para configurar el adaptador.
    public static final String RECEIVE_METHOD_NAME = "receiveMessage";

    /**
     * Procesa el mensaje recibido desde la cola de RabbitMQ.
     *
     * @param message contenido del mensaje recibido como String
     */
    public void receiveMessage(String message) {
        System.out.println("[Receiver] ha recibido el mensaje \"" + message + '"');
    }
}
