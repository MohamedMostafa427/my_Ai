package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXNameConstraintValidatorException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
