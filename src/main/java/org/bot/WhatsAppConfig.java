package org.bot;

public class WhatsAppConfig {

    public static String getAccessToken() {
        return System.getenv("WHATSAPP_TOKEN");
    }

    public static String getVerifyToken() {
        return System.getenv("VERIFY_TOKEN");
    }

    public static String getPhoneNumberId() {
        return System.getenv("PHONE_NUMBER_ID");
    }
}
