package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final NotFoundException f12835e;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f12835e = notFoundException;
        notFoundException.setStackTrace(ReaderException.f12837c);
    }

    private NotFoundException() {
    }
}
