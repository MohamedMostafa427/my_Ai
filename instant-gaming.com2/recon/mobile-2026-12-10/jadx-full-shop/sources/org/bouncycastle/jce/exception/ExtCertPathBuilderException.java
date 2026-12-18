package org.bouncycastle.jce.exception;

import java.security.cert.CertPathBuilderException;

/* JADX INFO: loaded from: classes2.dex */
public class ExtCertPathBuilderException extends CertPathBuilderException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
