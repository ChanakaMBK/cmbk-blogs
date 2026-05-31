package com.cmbk.blog.event.listner.hospital.handler;

import com.cmbk.blog.event.listner.hospital.event.PatientDischargeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class HouseKeepingServiceHandler {

  @EventListener
  @Async
  public void processCleanAndAssign(PatientDischargeEvent patientDischargeEvent) {

    log.info(
        "HouseKeepingService : Processing patient room cleaning service after discharge..."
            + patientDischargeEvent.getPatientId()
            + " "
            + patientDischargeEvent.getPatientName()
            + " "
            + "########### "
            + Thread.currentThread().getName());
  }
}
