package com.newlanditsolutions.bsnresttest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BsnRestTestApplicationTests {

    @Test
    void validElevenProofBsnTest() {
        assertTrue(BsnValidator.isValidBsn("111111110"));
    }

    @Test
    void invalidElevenProofBsnTest() {
        assertFalse(BsnValidator.isValidBsn("123456782"));}

    @Test
    void shortBsnTest() {
        assertFalse(BsnValidator.isValidBsn("12345678"));
    }

    @Test
    void longBsnTest() {
        assertFalse(BsnValidator.isValidBsn("1234567890"));
    }

    @Test
    void nullBsnTest() {
        assertFalse(BsnValidator.isValidBsn(null));
    }

    @Test
    void nonNumericCharacterBsnTest() {
        assertFalse(BsnValidator.isValidBsn("12345678A"));
    }

    @Test
    void blankBsnTest() {
        assertFalse(BsnValidator.isValidBsn("         "));
    }


}
