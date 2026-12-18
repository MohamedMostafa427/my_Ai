package org.bouncycastle.tsp;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class TSPIOException extends IOException {
    Throwable underlyingException;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlyingException;
    }
}
