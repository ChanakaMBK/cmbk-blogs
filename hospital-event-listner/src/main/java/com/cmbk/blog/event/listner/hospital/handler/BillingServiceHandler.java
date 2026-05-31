package com.cmbk.blog.event.listner.hospital.handler;

import com.cmbk.blog.event.listner.hospital.event.PatientDischargeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BillingServiceHandler {

  @EventListener
  @Async
  public void processBill(PatientDischargeEvent patientDischargeEvent) {

    log.info(
        "BillingService Processing bill..."
            + patientDischargeEvent.getPatientId()
            + " "
            + patientDischargeEvent.getPatientName()
            + " "
            + "#########"
            + Thread.currentThread().getName());
  }
}
