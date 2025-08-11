package com.qed42.qa.constants;

import java.util.List;

public class SignUpFormExpectedTexts {

    public static final String FORM_HEADING = "Member Type";
    public static final String FORM_START_LABEL = "My Personal Information";

    public static final String USERNAME_LABEL = "Username";
    public static final String USERNAME_INFO = "Several special characters are allowed, including space, period (.), hyphen (-), apostrophe ('), underscore (_), and the @ sign.";

    public static final String EMAIL_LABEL = "Email address";
    public static final String EMAIL_PLACEHOLDER = "Enter your email address";
    public static final String EMAIL_INFO = "A valid email address is required. Email from this website will be sent to this address.";

    public static final String MOBILE_LABEL = "Mobile phone";
    public static final String MOBILE_PLACEHOLDER = "Enter your mobile number";
    public static final String MOBILE_INFO = "Enter none if you do not have a mobile phone.";

    public static final String ZIP_INFO = "Please enter your zip code. This helps us to offer content that is local to you.";

    public static final String TERMS_LABEL = "I have read and accept the terms of use and privacy policy. field is required.";

    public static final String SUBMIT_BUTTON_TEXT = "Create new account";
   

    public static final List<String> EXPECTED_DROPDOWN_OPTIONS = List.of(
        "Community member",
        "Legal aid advocate",
        "Pro bono professional",
        "Legal self-help center navigator",
        "Law Student"
    );

    public static final List<String> EMPTY_FORM_ERRORS = List.of(
        "Username field is required.",
        "Email address field is required.",
        "Mobile phone field is required.",
        "Zip code field is required.",
        "Website improvement field is required.",
        "I have read and accept the terms of use and privacy policy. field is required.",
        "Please enter valid mobile phone number format or none if you do not have a mobile phone."
    );

}
