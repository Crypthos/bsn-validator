package com.newlanditsolutions.bsnresttest.controllers;

import com.newlanditsolutions.bsnresttest.BsnValidator;
import com.newlanditsolutions.bsnresttest.models.BsnRequest;
import com.newlanditsolutions.bsnresttest.models.BsnResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/bsn")
public class BsnValidationController {

    @PostMapping("/validate")
    public BsnResponse validateBsn(@RequestBody BsnRequest request) {
        String bsn = request.getBsn();
        boolean isValid = BsnValidator.isValidBsn(bsn);
        return new BsnResponse(bsn, isValid);
    }
}
