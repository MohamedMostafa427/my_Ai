package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends OutputStream implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8320a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8321c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GraphRequest f8322e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n0 f8323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8324i;

    public k0(Handler handler) {
        this.f8320a = handler;
    }

    @Override // com.facebook.m0
    public void a(GraphRequest graphRequest) {
        this.f8322e = graphRequest;
        this.f8323h = graphRequest != null ? (n0) this.f8321c.get(graphRequest) : null;
    }

    public final void b(long j10) {
        GraphRequest graphRequest = this.f8322e;
        if (graphRequest == null) {
            return;
        }
        if (this.f8323h == null) {
            n0 n0Var = new n0(this.f8320a, graphRequest);
            this.f8323h = n0Var;
            this.f8321c.put(graphRequest, n0Var);
        }
        n0 n0Var2 = this.f8323h;
        if (n0Var2 != null) {
            n0Var2.b(j10);
        }
        this.f8324i += (int) j10;
    }

    public final int d() {
        return this.f8324i;
    }

    public final Map e() {
        return this.f8321c;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        kotlin.jvm.internal.k.f(buffer, "buffer");
        b(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) {
        kotlin.jvm.internal.k.f(buffer, "buffer");
        b(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        b(1L);
    }
}
