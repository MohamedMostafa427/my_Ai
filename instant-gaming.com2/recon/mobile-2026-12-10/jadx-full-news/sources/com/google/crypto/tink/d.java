package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static KeyTemplate a(String str) throws GeneralSecurityException {
        KeyTemplate keyTemplate = (KeyTemplate) h.i().get(str);
        if (keyTemplate != null) {
            return keyTemplate;
        }
        throw new GeneralSecurityException("cannot find key template: " + str);
    }
}
