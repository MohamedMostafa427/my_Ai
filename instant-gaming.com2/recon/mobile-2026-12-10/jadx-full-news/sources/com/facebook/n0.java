package com.facebook;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GraphRequest f8668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8672f;

    public n0(Handler handler, GraphRequest request) {
        kotlin.jvm.internal.k.f(request, "request");
        this.f8667a = handler;
        this.f8668b = request;
        this.f8669c = z.E();
    }

    public final void a(long j10) {
        long j11 = this.f8670d + j10;
        this.f8670d = j11;
        if (j11 >= this.f8671e + this.f8669c || j11 >= this.f8672f) {
            c();
        }
    }

    public final void b(long j10) {
        this.f8672f += j10;
    }

    public final void c() {
        if (this.f8670d > this.f8671e) {
            this.f8668b.o();
        }
    }
}
