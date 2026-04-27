package com.newlanditsolutions.bsnresttest.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BsnResponse {

    private String bsn;
    private boolean valid;

    public BsnResponse() {
    }

    public BsnResponse(String bsn, boolean valid) {
        this.bsn = bsn;
        this.valid = valid;
    }

    public boolean isValid() {
        return valid;


    }

    @Override
    public String toString () {
        return "BsnResponse{" + "bsn:'" + bsn + '\'' + ", valid:" + valid + '}';
    }
}