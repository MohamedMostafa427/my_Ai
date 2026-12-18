package org.bouncycastle.tsp;

/* JADX INFO: loaded from: classes2.dex */
public class TSPException extends Exception {
    Throwable underlyingException;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlyingException;
    }
}
