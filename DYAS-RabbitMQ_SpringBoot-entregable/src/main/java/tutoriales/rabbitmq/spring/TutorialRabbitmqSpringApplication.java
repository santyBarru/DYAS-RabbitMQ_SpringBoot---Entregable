package tutoriales.rabbitmq.spring;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * TutorialRabbitmqSpringApplication (Productor + Punto de entrada)
 * ----------------------------------------------------------------
 * Clase principal de la aplicación Spring Boot. Actúa como Productor:
 * al arrancar, envía un mensaje a RabbitMQ a través del RabbitTemplate.
 *
 * @SpringBootApplication equivale a:
 *   @Configuration       → contiene beans
 *   @EnableAutoConfiguration → autoconfiguración del contexto Spring
 *   @ComponentScan       → escanea componentes en el paquete actual
 *
 * Implementa CommandLineRunner para ejecutar lógica al iniciar la app.
 */
@SpringBootApplication
public class TutorialRabbitmqSpringApplication implements CommandLineRunner {

    // Mensaje que se enviará a través de RabbitMQ
    private static final String MESSAGE = "Hello world!";

    /**
     * @Autowired inyecta automáticamente el RabbitTemplate provisto por Spring.
     * RabbitTemplate es la clase helper de Spring para enviar/recibir mensajes.
     */
    @Autowired
    RabbitTemplate rabbitTemplate;

    /**
     * Punto de entrada de la aplicación Spring Boot.
     */
    public static void main(String[] args) {
        SpringApplication.run(TutorialRabbitmqSpringApplication.class, args);
    }

    /**
     * Se ejecuta automáticamente al iniciar la aplicación (CommandLineRunner).
     * Envía el mensaje al exchange con la routing key configurada.
     * Spring + RabbitMQ se encargan de enrutar el mensaje a la cola correcta.
     *
     * @param args argumentos de línea de comandos (no usados aquí)
     */
    @Override
    public void run(String... args) throws InterruptedException {
        System.out.println("[Application] Enviando el mensaje \"" + MESSAGE + "\"...");

        // convertAndSend serializa el mensaje y lo publica en el exchange
        // con la routing key definida en RabbitMqConfig
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.EXCHANGE_NAME,
                RabbitMqConfig.ROUTING_KEY,
                MESSAGE
        );

        // Esperar brevemente para que el Receiver procese el mensaje
        // antes de que la aplicación termine
        Thread.sleep(1000);
    }
}
