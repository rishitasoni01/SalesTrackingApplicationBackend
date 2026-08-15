package com.dollop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dollop.dto.request.LeadActivityRequest;
import com.dollop.dto.request.LeadRequest;
import com.dollop.dto.response.LeadResponse;
import com.dollop.enums.LeadStatus;
import com.dollop.service.LeadService;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

	@Autowired
	private LeadService leadService;

	@PostMapping("/save")
	public ResponseEntity<LeadResponse> createLead(@RequestBody LeadRequest request) {

		LeadResponse response = leadService.createLead(request);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@PutMapping("/{leadId}")
	public ResponseEntity<LeadResponse> updateLead(@PathVariable Long leadId, @RequestBody LeadRequest request) {

		LeadResponse response = leadService.updateLead(request, leadId);

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{leadId}/assign/{userId}")
	public ResponseEntity<String> assignLead(@PathVariable Long leadId, @PathVariable Long userId) {

		leadService.assignLead(leadId, userId);

		return ResponseEntity.ok("Lead Assigned Successfully");
	}

	@PutMapping("/status")
	public ResponseEntity<String> updateStatus(@RequestParam Long leadId, @RequestParam LeadStatus status,
			@RequestParam String notes) {
		leadService.updateStatus(leadId, status, notes);
		return ResponseEntity.ok("Lead Status Updated Successfully");
	}

//    @GetMapping("/{leadId}/activities")
//    public ResponseEntity<List<LeadActivityResponse>> getLeadActivities(
//            @PathVariable Long leadId) {
//
//        return ResponseEntity.ok(leadService.getLeadActivities(leadId));
//    }

	@DeleteMapping("/delete/{leadId}")
	public ResponseEntity<String> deleteLead(@PathVariable Long leadId) {
		leadService.softDeleteLead(leadId);
		return ResponseEntity.ok("Lead Deleted Successfully");
	}

	@GetMapping("/byId/{leadId}")
	public ResponseEntity<LeadResponse> getLeadById(@PathVariable Long leadId) {

		return ResponseEntity.ok(leadService.getLeadById(leadId));
	}

	@PostMapping("/leadActivity")
	public ResponseEntity<String> createLeadActivity(@RequestBody LeadActivityRequest request) {

		leadService.createLeadActivity(request);
		return ResponseEntity.ok("lead activity created");
	}

	@GetMapping("/allLeads")
	public ResponseEntity<List<LeadResponse>> getAllLeads() {

		return ResponseEntity.ok(leadService.geAllLeads());
	}
}