package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes2.dex */
public class CMSRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f16545e;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f16545e;
    }
}
