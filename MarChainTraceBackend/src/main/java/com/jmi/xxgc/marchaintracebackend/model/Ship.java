package com.jmi.xxgc.marchaintracebackend.model;

import lombok.Data;

@Data
public class Ship {
    private Long shipId;           // 船舶ID
    private String shipName;       // 船舶名称
    private Integer status;        // 状态码 (0=停港, 1=正常运行, 2=空闲)
    private String statusStr;      // 状态文字描述
    private String operatorName;   // 船东公司名称

    // 可以添加更多字段，如船舶当前货物数量等
    // private Integer cargoCount;
}