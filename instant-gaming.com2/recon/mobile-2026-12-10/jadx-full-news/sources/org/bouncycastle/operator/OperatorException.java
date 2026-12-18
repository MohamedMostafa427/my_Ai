package org.bouncycastle.operator;

/* JADX INFO: loaded from: classes2.dex */
public class OperatorException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
