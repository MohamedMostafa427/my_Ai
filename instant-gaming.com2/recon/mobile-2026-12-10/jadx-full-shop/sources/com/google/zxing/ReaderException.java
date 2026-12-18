package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ReaderException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f12850a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final StackTraceElement[] f12851c;

    static {
        f12850a = System.getProperty("surefire.test.class.path") != null;
        f12851c = new StackTraceElement[0];
    }

    ReaderException() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
