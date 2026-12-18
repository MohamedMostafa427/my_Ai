package org.bouncycastle.x509.util;

/* JADX INFO: loaded from: classes2.dex */
public class StreamParsingException extends Exception {
    Throwable _e;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._e;
    }
}
