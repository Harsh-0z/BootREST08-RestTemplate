package com.main.practice.bootrest08resttemplate.dtos;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTouristDto {

    // We do NOT use @NotNull here because null is valid (it means "ignore this field")
    // We CAN use validation if the user decides to send data
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 chars")
    private String tname;

    private String taddrs;

    private LocalDate dob;

    private String startlocation;

    private String endlocation;


    @Min(value = 0, message = "Expenditure cannot be negative")
    private Double expenditure;

    // REQUIRED for the safety check we discussed
    @NotNull(message = "Version is required for updates")
    private Integer version;
}
