package org.bouncycastle.cms;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class CMSStreamException extends IOException {
    private final Throwable underlying;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlying;
    }
}
