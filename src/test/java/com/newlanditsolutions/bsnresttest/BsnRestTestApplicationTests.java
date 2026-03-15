package com.newlanditsolutions.bsnresttest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BsnRestTestApplicationTests {

    @Test
    void contextLoads() {
    }


    @Test
     void isValidBsnTest() {
        assertTrue(BsnValidator.isValidBsn("123456789"));   
    }
    @Test
     void isInvalidBsnTest() {
        assertFalse(BsnValidator.isValidBsn(""));
    }
    
    @Test
     void  shortBsnTest() {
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
    
    @Test
    void noneNumericCharacterBsnTest() {
        assertFalse(BsnValidator.isValidBsn("12345678A"));
    }
    
}
