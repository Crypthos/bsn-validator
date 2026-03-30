package com.newlanditsolutions.bsnresttest;

public final class BsnValidator {

    private static final int BSN_LENGTH = 9;
    private static final int ELEVEN_PROOF = 11;


    /**
     * Check if the bsn is valid or not
     *
     * @param bsn
     * @return
     */
    public static boolean isValidBsn(String bsn) {
//         Check if the bsn is null, has the correct length and contains only digits
        if (bsn == null || bsn.length() != BSN_LENGTH) {
            return false;
        }

        int sum = 0;
        int[] weights = {9, 8, 7, 6, 5, 4, 3, 2, 1};

        for (int i = 0; i < BSN_LENGTH; i++) {

            char character = bsn.charAt(i);

            if (!Character.isDigit(character)) {
                return false;
            }
            sum += (character - '0') * weights[i];
        }
        return sum % ELEVEN_PROOF == 0;
    }


}


