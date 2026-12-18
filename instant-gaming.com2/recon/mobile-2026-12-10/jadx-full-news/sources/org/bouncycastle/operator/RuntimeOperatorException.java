package org.bouncycastle.operator;

/* JADX INFO: loaded from: classes2.dex */
public class RuntimeOperatorException extends RuntimeException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
