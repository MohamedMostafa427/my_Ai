package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
public class BaseWrapCipher$InvalidKeyOrParametersException extends InvalidKeyException {
    private final Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
