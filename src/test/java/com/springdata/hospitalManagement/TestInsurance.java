package com.springdata.hospitalManagement;

import com.springdata.hospitalManagement.entity.Appointment;
import com.springdata.hospitalManagement.entity.Insurance;
import com.springdata.hospitalManagement.entity.Patient;
import com.springdata.hospitalManagement.service.AppointmentService;
import com.springdata.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class TestInsurance {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance()
    {
//        Insurance insurance = new Insurance();
        Insurance insurance = Insurance.builder().policyNumber("HDFC_1234")
                .provider("HDFC").validUntil(LocalDate.of(2031,10,24))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance,2L);
        System.out.println(patient);
    }

    @Test
    public void testCreateAppointment()
    {
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026,06,05,14,0,0))
                .reason("Heart").build();

        var newAppointment = appointmentService.createAppointment(appointment,1L,2L);
        System.out.println(newAppointment);
    }

}
