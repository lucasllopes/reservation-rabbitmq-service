package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.consumer;

import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.configuration.RabbitMQConfig;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.NewReservationDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {
  
  private final Logger logger = LoggerFactory.getLogger(PaymentConsumer.class);
  
  @RabbitListener(queues = RabbitMQConfig.PAYMENT_QUEUE)
  public void processPaymentMessage(NewReservationDTO reservationDTO) {
   logger.info("Received payment message: {}", reservationDTO);
  }  
}
