package com.pm.patientmsservice.services;

import com.pm.patientmsservice.DTO.PatientRequestDTO;
import com.pm.patientmsservice.DTO.PatientResponseDTO;
import com.pm.patientmsservice.exceptions.EmailAlreadyExistException;
import com.pm.patientmsservice.mapper.PatientMapper;
import com.pm.patientmsservice.models.Patient;
import com.pm.patientmsservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public List<PatientResponseDTO> getAllPatients(){
        List<Patient> patients = patientRepository.findAll();
        return patients.stream()
                .map(PatientMapper::toDTO).toList();
    }

    public PatientResponseDTO getPatientByEmail(String email){
        Patient patient = patientRepository.findByEmail(email);
        return PatientMapper.toDTO(patient);
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){
        if(patientRepository.findByEmail(patientRequestDTO.getEmail()) == null){
            throw new EmailAlreadyExistException("A patient with this email already exists: " + patientRequestDTO.getEmail());
        }
        Patient newPatient = patientRepository.save(PatientMapper.toEntity(patientRequestDTO));
        return PatientMapper.toDTO(newPatient);
    }
}
