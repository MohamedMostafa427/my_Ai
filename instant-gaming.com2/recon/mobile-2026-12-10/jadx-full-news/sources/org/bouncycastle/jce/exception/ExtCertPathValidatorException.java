package org.bouncycastle.jce.exception;

import java.security.cert.CertPathValidatorException;

/* JADX INFO: loaded from: classes2.dex */
public class ExtCertPathValidatorException extends CertPathValidatorException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
