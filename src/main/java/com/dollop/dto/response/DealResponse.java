package com.dollop.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DealResponse {
    private Long id;
    private String title;
    private Double value;
    private String stage;
}
