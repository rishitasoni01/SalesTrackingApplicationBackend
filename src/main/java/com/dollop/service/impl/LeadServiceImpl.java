package com.dollop.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dollop.dto.request.LeadActivityRequest;
import com.dollop.dto.request.LeadRequest;
import com.dollop.dto.response.LeadResponse;
import com.dollop.entity.Lead;
import com.dollop.entity.LeadActivity;
import com.dollop.entity.User;
import com.dollop.enums.ActivityType;
import com.dollop.enums.LeadStatus;
import com.dollop.repository.LeadActivityRepository;
import com.dollop.repository.LeadRepository;
import com.dollop.repository.UserRepository;
import com.dollop.service.LeadService;

@Service
public class LeadServiceImpl implements LeadService {
	@Autowired
	private LeadRepository leadRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private LeadActivityRepository leadActivityRepo;

	public LeadResponse createLead(LeadRequest leadRequest) {
		Lead lead = modelMapper.map(leadRequest, Lead.class);
		lead.setCreatedAt(LocalDateTime.now());
		lead.setStatus(LeadStatus.NEW);
		Lead saveLeads = leadRepo.save(lead);

		return modelMapper.map(saveLeads, LeadResponse.class);

	}

	public void createLeadActivity(LeadActivityRequest leadActivityRequest) {

		LeadActivity leadActivity = modelMapper.map(leadActivityRequest, LeadActivity.class);
		User byId = userRepo.findById(leadActivityRequest.getCreatedBy()).orElseThrow(()-> new RuntimeException("user doesn't exist"));
		Lead lead= leadRepo.findById(leadActivityRequest.getLead()).orElseThrow(()-> new RuntimeException("lead doesn't exist"));
		leadActivity.setCreatedBy(byId);
		leadActivity.setLead(lead);
		leadActivityRepo.save(leadActivity);

		// return modelMapper.map(saveLeads, LeadResponse.class);

	}

	public LeadResponse updateLead(LeadRequest leadRequest, Long leadId) {
		Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("doesn't exst lead"));

		modelMapper.map(leadRequest, lead);
		lead.setUpdatedAt(LocalDateTime.now());

		Lead updateLead = leadRepo.save(lead);
		return modelMapper.map(updateLead, LeadResponse.class);

	}

	public void assignLead(Long leadId, Long userID) {

		Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("doesn't exst lead"));
		User user = userRepo.findById(userID).orElseThrow(() -> new RuntimeException("doesn't exst user"));

		lead.setAssignedTo(user);
		leadRepo.save(lead);

	}

	public String updateStatus(Long leadId, LeadStatus status, String notes) {
		Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("lead doesn't exist"));
		lead.setStatus(status);
		leadRepo.save(lead);
		return "update sucussesfully";
//		LeadActivity leadActivity = new LeadActivity();
//		leadActivity.setLead(updatedLead);
//		leadActivity.setActivityType(status);
//		leadActivity.setNotes(notes);
		// leadRepo.save(leadActivity);
		// lead.setLeadActivities(leadActivity);
//		leadActivityRepo.save(leadActivity);

	}

	public void softDeleteLead(Long LeadId) {
		Lead lead = leadRepo.findById(LeadId).orElseThrow(() -> new RuntimeException("doesn't exst lead"));
		lead.setIsDeleted(true);
		leadRepo.save(lead);
	}

	public LeadResponse getLeadById(Long LeadId) {
		Lead lead = leadRepo.findById(LeadId).orElseThrow(() -> new RuntimeException("lead doesn't exist"));

		return modelMapper.map(lead, LeadResponse.class);

	}

	public List<LeadResponse> geAllLeads() {
		List<LeadResponse> leadList = leadRepo.findAll().stream().map(lead -> modelMapper.map(lead, LeadResponse.class))
				.toList();
		return leadList;
	}

}
