package com.dollop.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeadResponse {
    private Long id;
    private String name;
    private String company;
    private String status;
}
