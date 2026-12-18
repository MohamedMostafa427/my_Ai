package org.bouncycastle.operator;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class OperatorStreamException extends IOException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
