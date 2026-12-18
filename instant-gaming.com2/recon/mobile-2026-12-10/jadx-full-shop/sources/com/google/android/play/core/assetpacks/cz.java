package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class cz extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10822a;

    cz(String str) {
        super(str);
        this.f10822a = -1;
    }

    cz(String str, int i10) {
        super(str);
        this.f10822a = i10;
    }

    cz(String str, Exception exc) {
        super(str, exc);
        this.f10822a = -1;
    }

    cz(String str, Exception exc, int i10) {
        super(str, exc);
        this.f10822a = i10;
    }
}
