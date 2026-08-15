package com.dollop.dto.request;

import com.dollop.enums.ActivityType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeadActivityRequest {
private Long lead;
private String notes;
private ActivityType activityType;
private Long createdBy;
}
