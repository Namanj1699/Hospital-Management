package com.springdata.hospitalManagement;

import com.springdata.hospitalManagement.dto.BloodGroupCountDto;
import com.springdata.hospitalManagement.entity.Patient;
import com.springdata.hospitalManagement.entity.type.BloodGroupType;
import com.springdata.hospitalManagement.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository()
    {
//        List<Patient> patientList =patientRepository.findAll();

//        List<Patient> patientList = patientRepository.findByGender("M");

//        List<Patient> patientList = patientRepository.findByNameContaining("an");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.AB_POSITIVE);

//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//
//        for(Object[] objects : bloodGroupList)
//        {
//            System.out.println(objects[0] + " " + objects[1]);
//        }

//        List<Patient> patientList = patientRepository.findAllPatients();

//        int rowsUpdated = patientRepository.updateNameWithId("namanJ",3l);

//        System.out.println("rowsUpdated"+rowsUpdated);

//        List<BloodGroupCountDto> bloodGroupCount = patientRepository.countAllBloodGroupType();

//        Page<Patient> patientList = patientRepository.findAllPatientsP(PageRequest.of(0,4, Sort.by("name")));
//
//        for(Patient p : patientList)
//        {
//            System.out.println(p);
//        }

    }
}
