package com.securepulse.breach.dto;

import lombok.Data;

@Data
public class HibpBreachResponse {

    private String Name;

    private String BreachDate;

    private String[] DataClasses;
}