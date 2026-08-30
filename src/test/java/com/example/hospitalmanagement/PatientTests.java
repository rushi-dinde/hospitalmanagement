package com.example.hospitalmanagement;


import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;
import com.example.hospitalmanagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Test
    public void testPatientRepository(){

        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);

        Patient p1 = new Patient();
        patientRepository.save(p1);
    }

    @Test
    public void testTransactionMethods() {
//        Patient patient = patientRepository.findByName("Ram");

      //  List<Patient> patientList = patientRepository.findByAfterBornDate(LocalDate.of(1995,05,15));

        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(0,2));
        for (Patient patient : patientList) {
            System.out.println(patient);
        }

//        int updatedData = patientRepository.updateNameWithId("Rushi", 1L);
//        System.out.println(updatedData);
    }
}
