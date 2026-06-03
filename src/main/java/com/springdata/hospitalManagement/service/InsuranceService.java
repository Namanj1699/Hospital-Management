package com.springdata.hospitalManagement.service;

import com.springdata.hospitalManagement.entity.Insurance;
import com.springdata.hospitalManagement.entity.Patient;
import com.springdata.hospitalManagement.repository.InsuranceRepository;
import com.springdata.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId)
    {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not Found"));
        patient.setInsurance(insurance);

        insurance.setPatient(patient); //bidirectional consistency maintain
        return patient;
    }
}
