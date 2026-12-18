package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class cz extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10808a;

    cz(String str) {
        super(str);
        this.f10808a = -1;
    }

    cz(String str, int i10) {
        super(str);
        this.f10808a = i10;
    }

    cz(String str, Exception exc) {
        super(str, exc);
        this.f10808a = -1;
    }

    cz(String str, Exception exc, int i10) {
        super(str, exc);
        this.f10808a = i10;
    }
}
