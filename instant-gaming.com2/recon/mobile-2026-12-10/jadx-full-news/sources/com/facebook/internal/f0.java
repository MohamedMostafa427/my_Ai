package com.facebook.internal;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f8122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Exception f8123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bitmap f8125d;

    public f0(e0 request, Exception exc, boolean z10, Bitmap bitmap) {
        kotlin.jvm.internal.k.f(request, "request");
        this.f8122a = request;
        this.f8123b = exc;
        this.f8124c = z10;
        this.f8125d = bitmap;
    }

    public final Bitmap a() {
        return this.f8125d;
    }

    public final Exception b() {
        return this.f8123b;
    }

    public final e0 c() {
        return this.f8122a;
    }

    public final boolean d() {
        return this.f8124c;
    }
}
