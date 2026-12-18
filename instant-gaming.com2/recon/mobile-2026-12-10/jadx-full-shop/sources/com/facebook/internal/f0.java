package com.facebook.internal;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f8124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Exception f8125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bitmap f8127d;

    public f0(e0 request, Exception exc, boolean z10, Bitmap bitmap) {
        kotlin.jvm.internal.j.f(request, "request");
        this.f8124a = request;
        this.f8125b = exc;
        this.f8126c = z10;
        this.f8127d = bitmap;
    }

    public final Bitmap a() {
        return this.f8127d;
    }

    public final Exception b() {
        return this.f8125b;
    }

    public final e0 c() {
        return this.f8124a;
    }

    public final boolean d() {
        return this.f8126c;
    }
}
