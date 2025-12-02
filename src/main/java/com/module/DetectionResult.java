package com.module;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DetectionResult {
    private boolean has_defection;
    private int[] defection_type;
    private String pic_address;
}
