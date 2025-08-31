package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.consumer;

import com.rabbitmq.client.Channel;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.configuration.RabbitMQConfig;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.CancellationReservationDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;



@Component
public class ReservationConsumer {
  
  private final Logger logger = LoggerFactory.getLogger(ReservationConsumer.class);

  @RabbitListener(
    queues = RabbitMQConfig.REFOUND_QUEUE,
    containerFactory = "manualAckListenerContainerFactory"
  )
  public void processCancellation(CancellationReservationDTO cancellation,
                                  Message message,
                                  Channel channel) {
    try {
      logger.info("Processing cancellation for reservation: {}", cancellation);
      channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    } catch (Exception e) {
      logger.error("Error processing cancellation for reservation: {}", cancellation);
    }
  }

  
}
