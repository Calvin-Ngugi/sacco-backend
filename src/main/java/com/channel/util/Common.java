package com.channel.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.resource.spi.work.WorkManager;
import log.Logging;

/**
 *
 * @author Stephen.Okoth
 */
public class Common {

    public static String generateRandom(int length) {
        Random random = new Random();
        char[] digits = new char[length];
        digits[0] = (char) (random.nextInt(9) + '1');
        for (int i = 1; i < length; i++) {
            digits[i] = (char) (random.nextInt(10) + '0');
        }

        return new String(digits);
    }

    public static WorkManager getWorkManager() {
        WorkManager wm = null;
        // some code..
        return wm;
    }

    public static String formatDateToday(String format) {
        try {
            if ("".equals(format)) {
                format = "yyyy-MM-dd HH:mm:ss";
            }
            SimpleDateFormat formatter = new SimpleDateFormat(format);
            Date today = new Date();
            return formatter.format(today);
        } catch (Exception ex) {
            Logging lg = new Logging();
            lg.applicationLog(lg.logPreString() + "Error at formatDateToday: " + ex.getMessage() + "\n\n", "", 5);
            return "";
        }
    }

    public static String dateTimeStr() {
        Date date = new Date();
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(date);
        return currentTime;
    }

    public static String formatDateRemoveExtras(String dateStr) {
        String newDate = null;
        if (dateStr.equals(null)) {
            newDate = "00000000000000";
        } else {
            newDate = dateStr.replaceAll("[-:. ]", "");
        }
        return newDate;
    }

    public static String getMemberRole(String currentStr) {
        String defaultReturnStr = "";
        if (currentStr.equals("2")) {
            defaultReturnStr = "Secretary";

        } else if (currentStr.equals("1")) {
            defaultReturnStr = "Signatory";

        } else if (currentStr.equals("3")) {
            defaultReturnStr = "Member";
        }
        return defaultReturnStr;
    }

    public static String getMemberStatus(String currentStr) {
        String defaultReturnStr = "false";
        if (currentStr.equals("1")) {
            defaultReturnStr = "true";

        }

        return defaultReturnStr;
    }

    public static String getTransactionStatus(String currentStr) {
        String defaultReturnStr = "unprocessed";
        if (currentStr.equals("1")) {
            defaultReturnStr = "processed";
        }

        return defaultReturnStr;
    }

    public static String getTransactionStatusNew(String currentStr) {
        String defaultReturnStr = "unprocessed";
        if (currentStr.equals("1")) {
            defaultReturnStr = "authorised";
        } else if (currentStr.equals("2")) {
            defaultReturnStr = "processed";
        } else if (currentStr.equals("3")) {
            defaultReturnStr = "rejected";
        }

        return defaultReturnStr;
    }

    public static String transactionNarrationCheck(String currentStr) {
        String defaultReturnStr = currentStr;
        if (currentStr.equals("0")) {
            defaultReturnStr = "NA";
        }
        return defaultReturnStr;
    }

    public static String secretaryCheck(String currentStr) {
        String defaultReturnStr = "0";
        if (currentStr.equals("2")) {
            defaultReturnStr = "1";
        }
        return defaultReturnStr;
    }

    public static String signatoryCheck(String currentStr) {
        String defaultReturnStr = "0";
        if (currentStr.equals("1")) {
            defaultReturnStr = "1";
        }
        return defaultReturnStr;
    }

    public String generateNewPinRandomFour() {
        String generatedStr = null;
        Random random = new Random();
        generatedStr = String.format("%04d", random.nextInt(10000));
        return generatedStr;
    }

    public static String generatedHashedPin(String unhashedPin, String lastName, String idNumber) {
        String hashedPin = null;
        String toHash = unhashedPin + lastName + idNumber;
        try {
            hashedPin = Common.hashSHA256(toHash);
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
        return hashedPin;
    }

    public String generatedHashedPin(String unhashedPin, String surname, String username, String idNumber) {
        String hashedPin = null;
        String toHash = unhashedPin + surname + username + idNumber;
        try {
            hashedPin = Common.hashSHA256(toHash);
        } catch (NoSuchAlgorithmException ex) {
            ex.printStackTrace();
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
        return hashedPin;
    }

    public static String hashSHA256(String data) throws NoSuchAlgorithmException {

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(data.getBytes());

        byte byteData[] = md.digest();

        StringBuilder hexString = new StringBuilder();
        for (int i = 0; i < byteData.length; i++) {
            String hex = Integer.toHexString(0xff & byteData[i]);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }

        return hexString.toString();
    }

    public static String maskString(String strText, int start, int end, char maskChar)
            throws Exception {

        if (strText == null || strText.equals("")) {
            return "";
        }

        if (start < 0) {
            start = 0;
        }

        if (end > strText.length()) {
            end = strText.length();
        }

        if (start > end) {
            throw new Exception("End index cannot be greater than start index");
        }

        int maskLength = end - start;

        if (maskLength == 0) {
            return strText;
        }

        StringBuilder sbMaskString = new StringBuilder(maskLength);

        for (int i = 0; i < maskLength; i++) {
            sbMaskString.append(maskChar);
        }

        return strText.substring(0, start)
                + sbMaskString.toString()
                + strText.substring(start + maskLength);
    }

    public String generatedHashedPin(String unhashedPin) {
        String hashedPin = null;
        String toHash = unhashedPin;
        try {
            hashedPin = Common.hashSHA256(toHash);
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
        return hashedPin;
    }

    public static String toCamelCase(String input) {
        StringBuilder result = new StringBuilder();
        boolean toUpper = false;
        input = input.toLowerCase();

        for (char c : input.toCharArray()) {
            if (c == '_' || c == ' ') {
                toUpper = true;
            } else {
                if (toUpper) {
                    result.append(Character.toUpperCase(c));
                    toUpper = false;
                } else {
                    result.append(c);
                }
            }
        }

        return result.toString();

    }

    public static String getFirstName(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            return "";
        }
        String[] parts = fullName.trim().split("\\s+");
        return parts.length > 0 ? parts[0] : "";
    }

    public static String getSecondName(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            return "";
        }
        String[] parts = fullName.trim().split("\\s+");
        return parts.length > 1 ? parts[1] : "";
    }

    public static String lowercaseFirstLetter(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return Character.toLowerCase(input.charAt(0)) + input.substring(1);
    }

}
