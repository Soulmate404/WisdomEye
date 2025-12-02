package com.module;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Builder
public class LoginResult {
    @Getter
    private int id;
    @Getter
    private String username;
    @Getter
    private String token;
    private boolean is_admin;
    public boolean getIs_admin(){
        return is_admin;
    }
}
