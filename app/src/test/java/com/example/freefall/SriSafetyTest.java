package com.example.freefall;
import org.junit.Test;
import static org.junit.Assert.*;
public class SriSafetyTest {
 @Test public void blocksSensitivePackages(){assertFalse(SriSafety.packageAllowed("com.phonepe.app"));assertFalse(SriSafety.packageAllowed("com.google.android.apps.nbu.paisa.user"));assertFalse(SriSafety.packageAllowed("com.android.settings"));assertTrue(SriSafety.packageAllowed("com.example.reader"));}
 @Test public void blocksSensitiveLabels(){assertFalse(SriSafety.labelAllowed("Enter OTP"));assertFalse(SriSafety.labelAllowed("Card number"));assertTrue(SriSafety.labelAllowed("Search"));}
}
