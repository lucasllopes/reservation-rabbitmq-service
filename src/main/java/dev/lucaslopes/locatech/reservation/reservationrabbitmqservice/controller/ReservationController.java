package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.controller;

import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.CancellationReservationDTO;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto.NewReservationDTO;
import dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.service.ReservationPublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
  
  private final ReservationPublisherService reservationPublisherService;
  
  public ReservationController(ReservationPublisherService reservationPublisherService) {
    this.reservationPublisherService = reservationPublisherService;
  }
  
  @PostMapping("/new")
  public ResponseEntity<String> createNewReservation(@RequestBody NewReservationDTO newReservationDTO) {
    reservationPublisherService.sendNewReservationMessage(newReservationDTO);
    return ResponseEntity.ok("New reservation message sent to RabbitMQ");
  }
  
  @PostMapping("/cancel")
  public ResponseEntity<String> cancelReservation(@RequestBody CancellationReservationDTO cancellationReservationDTO) {
    reservationPublisherService.sendCancellationReservationMessage(cancellationReservationDTO);
    return ResponseEntity.ok("Cancellation reservation message sent to RabbitMQ");
  }
  
}
