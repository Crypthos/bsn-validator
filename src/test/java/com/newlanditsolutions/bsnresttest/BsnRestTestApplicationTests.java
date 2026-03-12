package com.newlanditsolutions.bsnresttest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BsnRestTestApplicationTests {

    @Test
    void contextLoads() {
    }


    @Test
     void isValidBsnTest() {
        assertTrue(BsnValidator.isValidBsn(""));   
    }
    @Test
     void isInvalidBsnTest() {
        assertFalse(BsnValidator.isValidBsn(""));
    }
    
    @Test
     void  ShortBsnTest() {
        assertFalse(BsnValidator.isValidBsn("12345678"));
    }
    
    @Test
     void  longBsnTest() {
        assertFalse(BsnValidator.isValidBsn("1234567890"));
    }
    
    @Test
     void nullBsnTest() {
        assertFalse(BsnValidator.isValidBsn(null));
    }
    
    
    

}
