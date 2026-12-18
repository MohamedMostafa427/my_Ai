package org.bouncycastle.util;

/* JADX INFO: loaded from: classes2.dex */
public class StoreException extends RuntimeException {
    private Throwable _e;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._e;
    }
}
