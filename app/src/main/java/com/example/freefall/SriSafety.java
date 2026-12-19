package com.example.freefall;
import java.util.Locale;
final class SriSafety {
 static boolean packageAllowed(String p){if(p==null||p.isEmpty()||p.equals("null"))return false;String x=p.toLowerCase(Locale.ROOT);return !x.matches(".*(bank|wallet|payment|finance|upi|authenticator|password|permissioncontroller|packageinstaller|systemui|settings|phonepe|paytm|gpay|google.android.apps.nbu.paisa|sbi|hdfc|icici|axisbank|kotak|bhim).*");}
 static boolean labelAllowed(String p){if(p==null)return false;return !p.toLowerCase(Locale.ROOT).matches(".*(otp|passcode|password|cvv|pin code|card number|account number|verification code|one.time.password|transfer|payment|pay now).*");}
}
