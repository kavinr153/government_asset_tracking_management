package com.gov.asset.controller;

import com.gov.asset.model.Complaint;
import com.gov.asset.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {
    @Autowired
    private ComplaintService complaintService;

    @GetMapping
    public List<Complaint> getAll() {
        return complaintService.getAllComplaints();
    }

    @PostMapping
    public Complaint register(@RequestBody Complaint complaint) {
        return complaintService.registerComplaint(complaint);
    }

    @PatchMapping("/{id}/status")
    public Complaint updateStatus(@PathVariable Long id, @RequestParam String status) {
        return complaintService.updateStatus(id, status);
    }

    @PutMapping("/{id}")
    public Complaint updateComplaint(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        String adminRemarks = body.get("adminRemarks");
        return complaintService.updateComplaint(id, status, adminRemarks);
    }

    @GetMapping("/client/{clientId}")
    public List<Complaint> getByClient(@PathVariable Long clientId) {
        return complaintService.getByClient(clientId);
    }
}
