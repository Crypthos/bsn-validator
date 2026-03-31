package com.newlanditsolutions.bsnresttest;

public final class BsnValidator {

    private BsnValidator() {
    }

    private static final int BSN_LENGTH = 9;
    private static final int ELEVEN_PROOF = 11;
    private static final int[] WEIGHTS = {9, 8, 7, 6, 5, 4, 3, 2, 1};


    /**
     * Validates a Dutch BSN (Burgerservicenummer) using the eleven-proof algorithm.
     *
     * @param bsn the BSN to validate (must be 9 digits)
     * @return true if the BSN is valid according to the eleven-proof algorithm, false otherwise
     * @see <a href="https://nl.wikipedia.org/wiki/Burgerservicenummer">Dutch BSN</a>
     */
    public static boolean isValidBsn(String bsn) {
//         Check if the bsn is null, has the correct length and contains only digits
        if (bsn == null || bsn.length() != BSN_LENGTH || bsn.isBlank()) {
            return false;
        }

        int sum = 0;

//        Calculate the weight sum of the digits in the BSN using the eleven-proof algorithm
        for (int i = 0; i < BSN_LENGTH; i++) {
            char character = bsn.charAt(i);

            if (!Character.isDigit(character)) {
                return false;
            }
            sum += (character - '0') * WEIGHTS[i];
        }
        return sum % ELEVEN_PROOF == 0;
    }


}


