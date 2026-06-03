package com.springdata.hospitalManagement.service;

import com.springdata.hospitalManagement.entity.Appointment;
import com.springdata.hospitalManagement.entity.Doctor;
import com.springdata.hospitalManagement.entity.Patient;
import com.springdata.hospitalManagement.repository.AppointmentRepository;
import com.springdata.hospitalManagement.repository.DoctorRepository;
import com.springdata.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long doctorId, Long patientId)
    {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()-> new EntityNotFoundException("Doctor not found"));
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() !=null) throw new IllegalArgumentException("Appointment should not have Id");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointment().add(appointment); //to maintain bidirectional consistency

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);
        return appointment;
    }
}
