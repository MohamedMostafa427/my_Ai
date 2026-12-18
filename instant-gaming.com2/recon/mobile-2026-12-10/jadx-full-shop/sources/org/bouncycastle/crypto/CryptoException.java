package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes2.dex */
public class CryptoException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
