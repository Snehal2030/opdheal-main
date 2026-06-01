package com.krishna.opdheal.dto;

import com.krishna.opdheal.model.Appointment;
import com.krishna.opdheal.model.MedicalRecord;
import com.krishna.opdheal.model.Prescription;
import lombok.Data;

import java.util.List;

@Data
public class PatientHistoryDto {
    private PatientDto patient;
    private List<Appointment> appointments;
    private List<Prescription> prescriptions;
    private List<MedicalRecord> medicalRecords;
}
