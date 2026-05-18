package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

@Data
public class RegisterCargoVO {
    String name;
    String address;
    int weight;
    boolean status;
}
