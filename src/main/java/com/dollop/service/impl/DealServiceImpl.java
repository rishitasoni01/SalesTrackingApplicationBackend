package com.dollop.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dollop.dto.request.DealRequest;
import com.dollop.dto.response.DealResponse;
import com.dollop.entity.Deal;
import com.dollop.entity.Lead;
import com.dollop.exception.ResourceNotFoundException;
import com.dollop.repository.DealRepository;
import com.dollop.repository.LeadRepository;
import com.dollop.service.DealService;

@Service
public class DealServiceImpl implements DealService {

	@Autowired
	private DealRepository dealRepo;
	@Autowired
	private LeadRepository leadRepo;
	@Autowired
	private ModelMapper modelMapper;

	public DealResponse createDeal(DealRequest dealRequest, Long dealId, Long leadId) {

		Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new ResourceNotFoundException("lead doesn't exist"));
		if (dealRepo.existsByLeadId(leadId)) {
			throw new RuntimeException("deal already created");
		}
		Deal deal = modelMapper.map(dealRequest, Deal.class);
		deal.setLead(lead);
		Deal saveDeals = dealRepo.save(deal);
		DealResponse dealResponse = modelMapper.map(saveDeals, DealResponse.class);

		return dealResponse;

	}
//
//		public LeadResponse updateLead(LeadRequest leadRequest, Long leadId) {
//
//			Lead lead = modelMapper.map(leadRequest, Lead.class);
//			lead.setId(leadId);
//			
//			Lead updateLead = dealRepo.save(lead);
//			LeadResponse map = modelMapper.map(updateLead, LeadResponse.class);
//			return map;
//
//		}

//		public void assignLead(Long leadId, Long userID) {
//
//			Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("doesn't exst lead"));
//			User user = userRepo.findById(userID).orElseThrow(() -> new RuntimeException("doesn't exst user"));
//
//			lead.setAssignedTo(user);
//			leadRepo.save(lead);
//
//		}

//		public void updateStatus(Long leadId, LeadStatus status,String notes) {
//
//			Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("lead doesn't exist"));
//			lead.setStatus(status);
//			Lead updatedLead = leadRepo.save(lead);
//
//			LeadActivity leadActivity = new LeadActivity();
//			leadActivity.setLead(updatedLead);
//			leadActivity.setActivityType(LeadStatus.getStaus());
//			leadActivity.setNotes(notes);
//			// leadRepo.save(leadActivity);
//			//lead.setLeadActivities(leadActivity);
//			leadActivityRepo.save(leadActivity);
//
//		}

//		@Override
//		public List<LeadActivityResponse> getLeadActivities(Long leadId) {
//
//		}
//
//		public void deleteLead(Long LeadId) {
//			leadRepo.deleteById(LeadId);
//
//		}

	public DealResponse getDealById(Long dealId) {
		Deal deal = dealRepo.findById(dealId).orElseThrow(() -> new RuntimeException("lead doesn't exist"));

		return modelMapper.map(deal, DealResponse.class);

	}

//		public List<DealResponse> geAllDeals() {
//			List<DealResponse> dealList = dealRepo.findAll().stream().map(Deal -> modelMapper.map(deal, DealResponse.class))
//					.toList();
//			return dealList;
//		}

}
