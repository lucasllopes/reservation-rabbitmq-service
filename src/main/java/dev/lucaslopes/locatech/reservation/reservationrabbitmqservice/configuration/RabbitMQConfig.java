package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.configuration;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
  
  public static final String EXCHANGE_NAME = "reservation_exchange";
  public static final String PAYMENT_QUEUE= "payment_queue";
  public static final String REFOUND_QUEUE = "refound_queue";
  
  public static final String ROUTING_KEY_NEW = "reservation.new";
  public static final String ROUTING_KEY_CANCEL = "reservation.cancel";
  
  @Bean
  public DirectExchange reservationExchange() {
    return new DirectExchange(EXCHANGE_NAME);
  }
  
  @Bean
  public Queue reservationQueue() {
    return new Queue(PAYMENT_QUEUE, true);
  }
  
  @Bean
  public Queue refoundQueue() {
    return new Queue(REFOUND_QUEUE, true);
  }
  
  @Bean
  public Binding paymentBinding(Queue reservationQueue, DirectExchange reservationExchange) {
    return BindingBuilder
        .bind(reservationQueue)
        .to(reservationExchange)
        .with(ROUTING_KEY_NEW);
  }  
  
  @Bean
  public Binding refoundBinding(Queue refoundQueue, DirectExchange reservationExchange) {
    return BindingBuilder
        .bind(refoundQueue)
        .to(reservationExchange)
        .with(ROUTING_KEY_CANCEL);
  }
  
  @Bean
  public Jackson2JsonMessageConverter jackson2JsonMessageConverter(){
    return new Jackson2JsonMessageConverter();
  }
  
  @Bean
  public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory){
    RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
    rabbitTemplate.setMessageConverter(jackson2JsonMessageConverter());
    return rabbitTemplate;
  }

  @Bean
  public SimpleRabbitListenerContainerFactory manualAckListenerContainerFactory(ConnectionFactory connectionFactory) {
    SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
    factory.setConnectionFactory(connectionFactory);
    factory.setAcknowledgeMode(AcknowledgeMode.MANUAL);
    factory.setMessageConverter(jackson2JsonMessageConverter());
    return factory;
  }

}
