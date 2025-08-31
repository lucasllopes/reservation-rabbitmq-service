package dev.lucaslopes.locatech.reservation.reservationrabbitmqservice.dto;

public record CancellationReservationDTO(String reservationId, String clientName, String reason) {
}
