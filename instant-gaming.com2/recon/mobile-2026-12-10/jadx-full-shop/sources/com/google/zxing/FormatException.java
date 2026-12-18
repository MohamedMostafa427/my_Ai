package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FormatException f12848e;

    static {
        FormatException formatException = new FormatException();
        f12848e = formatException;
        formatException.setStackTrace(ReaderException.f12851c);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f12850a ? new FormatException() : f12848e;
    }
}
