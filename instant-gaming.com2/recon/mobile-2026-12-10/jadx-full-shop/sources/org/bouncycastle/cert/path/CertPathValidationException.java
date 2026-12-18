package org.bouncycastle.cert.path;

/* JADX INFO: loaded from: classes2.dex */
public class CertPathValidationException extends Exception {
    private final Exception cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
