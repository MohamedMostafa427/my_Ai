package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final NotFoundException f12849e;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f12849e = notFoundException;
        notFoundException.setStackTrace(ReaderException.f12851c);
    }

    private NotFoundException() {
    }
}
