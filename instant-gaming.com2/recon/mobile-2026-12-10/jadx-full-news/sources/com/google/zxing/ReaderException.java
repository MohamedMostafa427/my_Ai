package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ReaderException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f12836a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final StackTraceElement[] f12837c;

    static {
        f12836a = System.getProperty("surefire.test.class.path") != null;
        f12837c = new StackTraceElement[0];
    }

    ReaderException() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
