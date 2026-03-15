package com.newlanditsolutions.bsnresttest;

public final class BsnValidator {

    private static final int BSN_LENGTH = 9;
    private static final int ELEVEN_PROOF = 11;


    /**
     * Check if the bsn is valid or not
     * @param bsn
     * @return
     */
    public static boolean isValidBsn(String bsn) {
//         Check if the bsn is null, has the correct length and contains only digits
        if (bsn == null ||  bsn.length() != BSN_LENGTH || !bsn.matches("\\d+")) {
            return false;
        }
        return true;
    }
}
