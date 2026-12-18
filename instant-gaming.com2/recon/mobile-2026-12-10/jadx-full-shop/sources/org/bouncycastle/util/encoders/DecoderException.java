package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes2.dex */
public class DecoderException extends IllegalStateException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
