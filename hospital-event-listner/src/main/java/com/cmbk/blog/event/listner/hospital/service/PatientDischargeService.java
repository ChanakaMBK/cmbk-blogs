package com.cmbk.blog.event.listner.hospital.service;

import com.cmbk.blog.event.listner.hospital.event.PatientDischargeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PatientDischargeService {

  @Autowired private ApplicationEventPublisher applicationEventPublisher;

  public String dischargePatient(final String patientId, final String patientName) {

    log.info("Patient Discharge process initiated - ID: {} and Name: {}", patientId, patientName);

    // Publish the event
    applicationEventPublisher.publishEvent(new PatientDischargeEvent(this, patientId, patientName));

    log.info("Patient Discharge process completed - ID: {} and Name: {}", patientId, patientName);

    return "Patient Name: "
        + patientName
        + " with ID: "
        + patientId
        + " discharged successfully. "
        + "Event published for further processing. "
        + "Check the logs for more details. "
        + this.getClass().getSimpleName()
        + " "
        + Thread.currentThread().getName()
        + " "
        + System.currentTimeMillis()
        + ".";
  }
}
