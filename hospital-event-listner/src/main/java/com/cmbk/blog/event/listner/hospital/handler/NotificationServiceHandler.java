package com.cmbk.blog.event.listner.hospital.handler;

import com.cmbk.blog.event.listner.hospital.event.PatientDischargeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationServiceHandler {

  @EventListener
  @Async
  public void processCleaningService(PatientDischargeEvent patientDischargeEvent) {
    log.info(
        "NotificationService : Sending discharge notification to the patient"
            + patientDischargeEvent.getPatientId()
            + " "
            + patientDischargeEvent.getPatientName()
            + " "
            + "############## "
            + Thread.currentThread().getName());
  }
}
