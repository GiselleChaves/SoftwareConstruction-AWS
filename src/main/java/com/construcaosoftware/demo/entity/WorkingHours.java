package com.construcaosoftware.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "working_hours")
public class WorkingHours {
  private Long workingHoursId;
  private ProfessionalEntity professionalId;
  private String dayOfWeek;
  private String startTime;
  private String endTime;
}
