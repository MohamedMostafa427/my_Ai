package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes2.dex */
public class CMSException extends Exception {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f16528e;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f16528e;
    }
}
