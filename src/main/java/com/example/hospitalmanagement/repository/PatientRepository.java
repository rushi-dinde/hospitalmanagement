package com.example.hospitalmanagement.repository;

import com.example.hospitalmanagement.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient ,Long> {

    Patient findByName(String name);
   List <Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);


    @Query("SELECT p from Patient p where p.birthDate > :birthDate")
    List <Patient> findByAfterBornDate(@Param("birthDate") LocalDate birthDate);

    @Query(value = "select * from patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

     @Transactional
     @Modifying
     @Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
     int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();
}
