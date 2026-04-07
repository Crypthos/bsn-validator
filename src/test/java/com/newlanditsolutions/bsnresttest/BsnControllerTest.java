package com.newlanditsolutions.bsnresttest;

import com.newlanditsolutions.bsnresttest.models.BsnRequest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BsnValidationControllerTest {

    @Test
    void testValidBsnEndpoint() {
        BsnRequest request = new BsnRequest("111111110");

    }

    @Test
    void testInvalidBsnEndpoint(){
        BsnRequest request = new BsnRequest("123456782");
    }

    @Test
    void testNullBsnEndpoint(){
        BsnRequest request = new BsnRequest(null);
    }

    @Test
    void testBlankBsnEndpoint(){
        BsnRequest request = new BsnRequest("         ");
    }

    @Test
    void testShortBsnEndpoint(){
        BsnRequest request = new BsnRequest("12345678");
    }
}
