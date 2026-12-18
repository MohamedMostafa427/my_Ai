package org.bouncycastle.openssl;

/* JADX INFO: loaded from: classes2.dex */
public class EncryptionException extends PEMException {
    private Throwable cause;

    @Override // org.bouncycastle.openssl.PEMException, java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
