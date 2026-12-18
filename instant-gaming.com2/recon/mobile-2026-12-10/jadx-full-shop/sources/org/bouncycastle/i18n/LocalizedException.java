package org.bouncycastle.i18n;

/* JADX INFO: loaded from: classes2.dex */
public class LocalizedException extends Exception {
    private Throwable cause;
    protected a message;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
