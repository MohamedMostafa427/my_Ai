package org.bouncycastle.cert.cmp;

/* JADX INFO: loaded from: classes2.dex */
public class CMPRuntimeException extends RuntimeException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
