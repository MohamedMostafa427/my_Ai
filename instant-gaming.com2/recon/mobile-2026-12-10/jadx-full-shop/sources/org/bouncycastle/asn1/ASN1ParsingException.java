package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes2.dex */
public class ASN1ParsingException extends IllegalStateException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
