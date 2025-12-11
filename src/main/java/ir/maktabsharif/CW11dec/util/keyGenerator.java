package ir.maktabsharif.CW11dec.util;

import java.security.SecureRandom;
import java.util.Base64;

public class keyGenerator {
    public static String secretKey() {
        byte[] key = new byte[64];
        new SecureRandom().nextBytes(key);
        return Base64.getEncoder().encodeToString(key);
    }
}
