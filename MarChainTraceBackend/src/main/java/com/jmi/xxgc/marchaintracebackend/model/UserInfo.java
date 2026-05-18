package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

@Data
public class UserInfo {
    CommonUserInfo user;
    String[] roles;
    String[] permissions;

}
