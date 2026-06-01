package com.springdata.hospitalManagement.repository;

import com.springdata.hospitalManagement.dto.BloodGroupCountDto;
import com.springdata.hospitalManagement.entity.Patient;
import com.springdata.hospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    //JPA Query Methods
    List<Patient> findByGender(String gender);

    List<Patient> findByNameContaining(String st);


    //JPQL
    @Query("select p from Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bG);

    @Query("select p from Patient p where p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate")LocalDate date);

    @Query("select p.bloodGroup, Count(p) from Patient p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

    @Transactional
    @Modifying
    @Query("Update Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name,@Param("id") Long id);

    //Native Queries -- Pure Sql Queries
    @Query(value = "select * from patient", nativeQuery = true)
    List<Patient> findAllPatients();

    //Projection
    @Query("select new com.springdata.hospitalManagement.dto.BloodGroupCountDto( p.bloodGroup, Count(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupCountDto> countAllBloodGroupType();

    //Pagination -- for getting paginated data
    @Query(value = "select * from patient", nativeQuery = true)
    Page<Patient> findAllPatientsP(Pageable pageable);


}
