package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.service;

import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.configuration.RabbitMQConfig;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.CancellationReservationDTO;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.NewReservationDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ReservationPublisherService {
  
  private final RabbitTemplate rabbitTemplate;
  
  public ReservationPublisherService(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
  }  
  
  public void sendNewReservationMessage(NewReservationDTO newReservationDTO) {
    rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_NEW, newReservationDTO);
  }
  
  public void sendCancellationReservationMessage(CancellationReservationDTO cancellationReservationDTO) {
    rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_CANCEL, cancellationReservationDTO);
  }
  
}
