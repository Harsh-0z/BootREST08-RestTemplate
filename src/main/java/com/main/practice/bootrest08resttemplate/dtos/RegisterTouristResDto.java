package com.main.practice.bootrest08resttemplate.dtos;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterTouristResDto {
    private Integer tid;
    private String tname;
    private String taddrs;
    private LocalDate dob;
    private String startlocation;
    private String endlocation;
    private Double expenditure;


}