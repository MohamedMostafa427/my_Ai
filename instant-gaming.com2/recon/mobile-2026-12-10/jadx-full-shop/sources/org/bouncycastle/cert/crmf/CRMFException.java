package org.bouncycastle.cert.crmf;

/* JADX INFO: loaded from: classes2.dex */
public class CRMFException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
