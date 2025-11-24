package com.construcaosoftware.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NonNull;

@Entity
@Data
@Table(name = "services")
public class ServiceEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long serviceId;
  @NonNull
  private String serviceName;
  private String description;
  @NonNull
  private Double price;
  @NonNull
  private Integer estimatedDuration; // in minutes
}
