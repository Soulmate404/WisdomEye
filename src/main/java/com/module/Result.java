package com.module;

import lombok.Data;

@Data
public class Result {
    private boolean has_defection;
    private String defection_type;
    private String time;
    private String userid;
    private String pic_address;
}
