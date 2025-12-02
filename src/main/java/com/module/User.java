package com.module;

import lombok.Getter;
import lombok.Setter;

@Setter
public class User {
    @Getter
    private int id;
    @Getter
    private String name;
    @Getter
    private String password;
    private boolean is_admin;
    public boolean getIs_admin(){
        return is_admin;
    }


}
