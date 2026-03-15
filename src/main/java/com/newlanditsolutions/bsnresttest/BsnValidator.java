package com.newlanditsolutions.bsnresttest;

public final class BsnValidator {
    
    private static final int BSN_LENGTH = 9;
    private static final int ELEVEN_PROOF = 11;
    
    public static boolean isValidBsn(String bsn) {
        
        if(bsn != null && bsn.length() == BSN_LENGTH) {
            return true;
        } else {
            return false;
        }
    }
    
}
