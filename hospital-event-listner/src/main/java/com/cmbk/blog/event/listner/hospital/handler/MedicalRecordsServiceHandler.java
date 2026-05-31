package com.cmbk.blog.event.listner.hospital.handler;

import com.cmbk.blog.event.listner.hospital.event.PatientDischargeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MedicalRecordsServiceHandler {

  @EventListener
  @Async
  public void processMedicalRecords(PatientDischargeEvent patientDischargeEvent) {
    log.info(
        "MedicalRecordsService : Processing medical reports and other documents..."
            + patientDischargeEvent.getPatientId()
            + " "
            + patientDischargeEvent.getPatientName()
            + " "
            + " #############"
            + Thread.currentThread().getName());
  }
}
