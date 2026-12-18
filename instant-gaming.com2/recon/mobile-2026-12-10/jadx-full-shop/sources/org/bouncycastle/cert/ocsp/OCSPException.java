package org.bouncycastle.cert.ocsp;

/* JADX INFO: loaded from: classes2.dex */
public class OCSPException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
