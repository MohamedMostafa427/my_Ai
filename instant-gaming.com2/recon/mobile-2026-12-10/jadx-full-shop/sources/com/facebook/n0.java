package com.facebook;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GraphRequest f8682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8686f;

    public n0(Handler handler, GraphRequest request) {
        kotlin.jvm.internal.j.f(request, "request");
        this.f8681a = handler;
        this.f8682b = request;
        this.f8683c = z.E();
    }

    public final void a(long j10) {
        long j11 = this.f8684d + j10;
        this.f8684d = j11;
        if (j11 >= this.f8685e + this.f8683c || j11 >= this.f8686f) {
            c();
        }
    }

    public final void b(long j10) {
        this.f8686f += j10;
    }

    public final void c() {
        if (this.f8684d > this.f8685e) {
            this.f8682b.o();
        }
    }
}
