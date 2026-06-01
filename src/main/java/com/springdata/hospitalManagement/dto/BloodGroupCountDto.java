package com.springdata.hospitalManagement.dto;

import com.springdata.hospitalManagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloodGroupCountDto {

    private BloodGroupType bloodGroup;
    private Long count;
}
