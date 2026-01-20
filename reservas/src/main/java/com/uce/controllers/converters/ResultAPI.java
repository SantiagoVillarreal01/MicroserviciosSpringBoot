package com.uce.controllers.converters;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultAPI {
    String status;
    Object result;

    public ResultAPI(Object result) {
        this.status = "Success 200 Ok";
        this.result = result;
    }

    public ResultAPI(String status) {
        this.status = status;
        this.result = null;
    }
}
