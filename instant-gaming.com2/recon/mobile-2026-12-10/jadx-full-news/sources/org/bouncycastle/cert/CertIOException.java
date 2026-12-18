package org.bouncycastle.cert;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class CertIOException extends IOException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
