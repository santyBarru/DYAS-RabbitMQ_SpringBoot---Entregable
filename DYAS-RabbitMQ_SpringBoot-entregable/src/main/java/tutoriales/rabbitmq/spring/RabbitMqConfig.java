package tutoriales.rabbitmq.spring;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMqConfig (Configuración)
 * -------------------------------
 * Clase de configuración de Spring que define todos los beans necesarios
 * para integrar RabbitMQ: la cola, el exchange, el binding y el listener.
 *
 * @Configuration  → indica a Spring que esta clase contiene beans
 * @Bean           → cada método anotado registra un bean en el contexto
 */
@Configuration
public class RabbitMqConfig {

    // Nombre del exchange al que el productor envía los mensajes
    public static final String EXCHANGE_NAME = "exchange_name";

    // Clave de enrutamiento que enlaza el exchange con la cola
    public static final String ROUTING_KEY = "routing_key";

    // Nombre de la cola interna donde se almacenan los mensajes
    private static final String QUEUE_NAME = "queue_name";

    // false = la cola NO sobrevive si RabbitMQ se reinicia (suficiente para el taller)
    private static final boolean IS_DURABLE_QUEUE = false;

    /**
     * Bean: Cola
     * Crea la cola con el nombre y durabilidad configurados.
     */
    @Bean
    Queue queue() {
        return new Queue(QUEUE_NAME, IS_DURABLE_QUEUE);
    }

    /**
     * Bean: Exchange de tipo Topic
     * Permite enrutar mensajes usando patrones en la routing key.
     */
    @Bean
    TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    /**
     * Bean: Binding (enlace)
     * Une la cola al exchange usando la routing key definida.
     * Solo los mensajes enviados con esa routing key llegarán a esta cola.
     */
    @Bean
    Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }

    /**
     * Bean: Contenedor de listeners
     * Conecta la fábrica de conexiones con la cola y el listener,
     * gestionando el ciclo de vida del consumidor automáticamente.
     */
    @Bean
    SimpleMessageListenerContainer container(ConnectionFactory connectionFactory,
                                             MessageListenerAdapter listenerAdapter) {
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.setQueueNames(QUEUE_NAME);
        container.setMessageListener(listenerAdapter);
        return container;
    }

    /**
     * Bean: Receiver
     * Registra el objeto receptor como bean para que Spring lo inyecte.
     */
    @Bean
    Receiver receiver() {
        return new Receiver();
    }

    /**
     * Bean: MessageListenerAdapter
     * Adapta el Receiver para que Spring sepa qué método llamar
     * cuando llegue un mensaje (RECEIVE_METHOD_NAME = "receiveMessage").
     */
    @Bean
    MessageListenerAdapter listenerAdapter(Receiver receiver) {
        return new MessageListenerAdapter(receiver, Receiver.RECEIVE_METHOD_NAME);
    }
}
