package org.bouncycastle.cert.dane;

/* JADX INFO: loaded from: classes2.dex */
public class DANEException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
