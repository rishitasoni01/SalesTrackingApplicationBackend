package com.dollop.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeadRequest {
	 private String name;
	    private String email;
	    private String phone;
	    private String companyName;
	    private String source;
	   // private String status;
      //  private Long assignedToId;
}
