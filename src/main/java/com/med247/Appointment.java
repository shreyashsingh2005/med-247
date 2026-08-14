package com.med247;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String patientName;
    private String patientAge;
    private String appointmentDate;
    private String appointmentTime;
    private String specialization;
    private String consultType;
    private String insurance;
    private String concern;
    private boolean hasAttachment;

    // Getters
    public Long getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getPatientAge() { return patientAge; }
    public String getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getSpecialization() { return specialization; }
    public String getConsultType() { return consultType; }
    public String getInsurance() { return insurance; }
    public String getConcern() { return concern; }
    public boolean isHasAttachment() { return hasAttachment; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public void setPatientAge(String patientAge) { this.patientAge = patientAge; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setConsultType(String consultType) { this.consultType = consultType; }
    public void setInsurance(String insurance) { this.insurance = insurance; }
    public void setConcern(String concern) { this.concern = concern; }
    public void setHasAttachment(boolean hasAttachment) { this.hasAttachment = hasAttachment; }
}