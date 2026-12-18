package org.bouncycastle.cert.crmf;

/* JADX INFO: loaded from: classes2.dex */
public class CRMFRuntimeException extends RuntimeException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
