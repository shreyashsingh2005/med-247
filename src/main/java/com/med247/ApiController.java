package com.med247;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Frontend ko block na kare isliye
public class ApiController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Booking Endpoint
    @PostMapping("/appointments/book")
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appointment) {
        // Data database me save karo
        appointmentRepository.save(appointment);
        
        // Success response wapas bhejo
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Appointment Saved!");
        return ResponseEntity.ok(response);
    }
}