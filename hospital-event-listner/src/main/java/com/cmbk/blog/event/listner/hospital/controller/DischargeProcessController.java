package com.cmbk.blog.event.listner.hospital.controller;

import com.cmbk.blog.event.listner.hospital.dto.PatientDischargeRequest;
import com.cmbk.blog.event.listner.hospital.service.PatientDischargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/discharge")
public class DischargeProcessController {

  @Autowired private PatientDischargeService patientDischargeService;

  @PostMapping("/process")
  public String dischargePatient(@RequestBody final PatientDischargeRequest request) {
    return patientDischargeService.dischargePatient(
        request.getPatientId(), request.getPatientName());
  }
}
