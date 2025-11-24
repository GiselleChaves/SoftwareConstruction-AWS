package com.construcaosoftware.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "appointment_bookings")
public class AppointmentBooking {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long appointmentBookingId;
  private UserEntity userId;
  private ProfessionalEntity professionalId;
  private ServiceEntity serviceId;
  private String appointmentDate; // YYYY-MM-DD
  private String appointmentStartTime; // HH:MM
  private String appointmentEndTime; // HH:MM
  private String status; // SCHEDULED, COMPLETED, CANCELED
}
