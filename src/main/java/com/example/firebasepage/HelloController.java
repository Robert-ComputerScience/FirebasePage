package com.example.firebasepage;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label statusText; // Replaces welcomeText to show system logs

    // Helper method to simulate a Firebase action
    private void logAction(String actionName) {
        statusText.setText("Data Flow Triggered: " + actionName);
        System.out.println("Mock Firebase Write -> " + actionName);
    }

    // --- PATIENT ACTIONS ---
    @FXML
    protected void onPatientBook() { logAction("Patient: Search for Doctors & Book"); }
    @FXML
    protected void onPatientProfile() { logAction("Patient: Manage Profile"); }
    @FXML
    protected void onPatientInsurance() { logAction("Patient: Update Insurance Info"); }

    // --- DOCTOR ACTIONS ---
    @FXML
    protected void onDoctorSchedule() { logAction("Doctor: Set Availability Settings"); }
    @FXML
    protected void onDoctorRecords() { logAction("Doctor: View Patient Medical History"); }
    @FXML
    protected void onDoctorPrescription() { logAction("Doctor: Send E-Prescription"); }

    // --- HOSPITAL ACTIONS ---
    @FXML
    protected void onHospitalSync() { logAction("Hospital: Sync Patient Health Records"); }
    @FXML
    protected void onHospitalUpload() { logAction("Hospital: Upload Diagnostic Results"); }
    @FXML
    protected void onHospitalSummary() { logAction("Hospital: Send Discharge Summary"); }

    // --- PHARMACY ACTIONS ---
    @FXML
    protected void onPharmacyFetch() { logAction("Pharmacy: Fetch E-Prescriptions"); }
    @FXML
    protected void onPharmacyInsurance() { logAction("Pharmacy: Verify Insurance"); }
    @FXML
    protected void onPharmacySafety() { logAction("Pharmacy: Check Dosage/Contraindications"); }
}