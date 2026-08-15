package com.dollop.service;

import java.util.List;

import com.dollop.dto.request.LeadActivityRequest;
import com.dollop.dto.request.LeadRequest;
import com.dollop.dto.response.LeadResponse;
import com.dollop.enums.LeadStatus;

public interface LeadService {
	// LeadService methods will be declared here
	public LeadResponse createLead(LeadRequest leadRequest);

	public LeadResponse updateLead(LeadRequest leadRequest, Long leadId);

	public String updateStatus(Long leadId, LeadStatus status, String notes);

	public void assignLead(Long leadId, Long userID);

	//public List<LeadActivityResponse> getLeadActivities(Long leadId);

	public LeadResponse getLeadById(Long LeadId);

	public void softDeleteLead(Long LeadId);

	public List<LeadResponse> geAllLeads();

	public void createLeadActivity(LeadActivityRequest request);
}