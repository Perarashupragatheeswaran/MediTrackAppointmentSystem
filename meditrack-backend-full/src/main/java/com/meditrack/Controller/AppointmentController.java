package com.meditrack.Controller;


import com.meditrack.Entity.Appointment;
import com.meditrack.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<Appointment> getAppointments() {
        return appointmentService.getAllAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return appointmentService.saveAppointment(appointment);
    }

    // 🔴 Only ADMIN can clear slots
    @DeleteMapping("/clear")
    public ResponseEntity<String> clearAppointments(@RequestHeader("Role") String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not allowed!");
        }
        appointmentService.clearAllAppointments();
        return ResponseEntity.ok("All slots cleared!");
    }
}
