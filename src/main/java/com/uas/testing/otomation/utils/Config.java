package com.uas.testing.otomation.utils;

public class Config {
    // --- KONFIGURASI SYSTEM ---
    public static final String BASE_URL = "https://www.demoblaze.com";
    public static final int IMPLICIT_WAIT_SECONDS = 10;

    // --- DATA LOGIN (VALID) ---
    public static final String VALID_USERNAME = "agusss";
    public static final String VALID_PASSWORD = "kotak";

    // --- DATA CHECKOUT (POSITIF - SESUAI LAPORAN MANUAL) ---
    public static final String BUYER_NAME = "Rizal Nurfajri";
    public static final String BUYER_COUNTRY = "Indonesia";
    public static final String BUYER_CITY = "Jakarta";
    public static final String BUYER_CARD = "1234567890123456";
    public static final String BUYER_MONTH = "12";
    public static final String BUYER_YEAR = "2026";

    // --- DATA CHECKOUT (NEGATIF - DUMMY) ---
    public static final String FAKE_NAME = "Efeuefeobenyosas";
    public static final String FAKE_COUNTRY = "Antah Berantah";
    public static final String FAKE_CITY = "Ghaib";
    public static final String FAKE_CARD = "satuduatiga";
    public static final String FAKE_MONTH = "01";
    public static final String FAKE_YEAR = "2030";

    // --- DATA LOGIN NEGATIF (PREFIX) ---
    public static final String INVALID_USERNAME = "user ngawur cik";
    public static final String INVALID_PASSWORD = "passwordpalsu123";

    // --- EXPECTED MESSAGES ---
    public static final String MSG_USER_NOT_EXIST = "User does not exist.";
    public static final String MSG_PRODUCT_ADDED = "Product added";
}