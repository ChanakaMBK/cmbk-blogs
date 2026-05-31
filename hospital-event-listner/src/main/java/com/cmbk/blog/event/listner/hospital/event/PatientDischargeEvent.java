package com.cmbk.blog.event.listner.hospital.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class PatientDischargeEvent extends ApplicationEvent {

  private String patientId;
  private String patientName;

  public PatientDischargeEvent(
      final Object source, final String patientId, final String patientName) {
    super(source);
    this.patientId = patientId;
    this.patientName = patientName;
  }
}
