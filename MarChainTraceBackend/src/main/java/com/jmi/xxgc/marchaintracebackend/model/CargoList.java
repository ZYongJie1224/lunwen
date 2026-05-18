package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

@Data
public class CargoList {
    private Long id;
    private String cargoname;
    private Long weight;
    private String carriesshipop;
    private String carriesship;
    private String currentship;
    private Integer status;
    private String owner;
    private boolean isdone;
}