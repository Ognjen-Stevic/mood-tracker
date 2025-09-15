package com.metropolitan.moodTracker.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class DateFilterDto {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dateFilter;
}
