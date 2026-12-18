package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FormatException f12834e;

    static {
        FormatException formatException = new FormatException();
        f12834e = formatException;
        formatException.setStackTrace(ReaderException.f12837c);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f12836a ? new FormatException() : f12834e;
    }
}
