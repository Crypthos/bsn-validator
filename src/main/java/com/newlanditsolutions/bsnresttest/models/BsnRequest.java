package com.newlanditsolutions.bsnresttest.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BsnRequest {

    private String bsn;

    public BsnRequest() {
    }

    public BsnRequest(String bsn) {
        this.bsn = bsn;
    }

    @Override
    public String toString() {
        return "BsnRequest{" + "bsn='" + bsn + '\'' + '}';
    }

}
