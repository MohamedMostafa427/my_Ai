package org.bouncycastle.openssl;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class PEMException extends IOException {
    Exception underlying;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlying;
    }
}
