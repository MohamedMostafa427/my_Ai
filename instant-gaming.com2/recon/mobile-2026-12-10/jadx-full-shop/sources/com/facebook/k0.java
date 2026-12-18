package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends OutputStream implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8334a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8335c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GraphRequest f8336e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n0 f8337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8338i;

    public k0(Handler handler) {
        this.f8334a = handler;
    }

    @Override // com.facebook.m0
    public void a(GraphRequest graphRequest) {
        this.f8336e = graphRequest;
        this.f8337h = graphRequest != null ? (n0) this.f8335c.get(graphRequest) : null;
    }

    public final void b(long j10) {
        GraphRequest graphRequest = this.f8336e;
        if (graphRequest == null) {
            return;
        }
        if (this.f8337h == null) {
            n0 n0Var = new n0(this.f8334a, graphRequest);
            this.f8337h = n0Var;
            this.f8335c.put(graphRequest, n0Var);
        }
        n0 n0Var2 = this.f8337h;
        if (n0Var2 != null) {
            n0Var2.b(j10);
        }
        this.f8338i += (int) j10;
    }

    public final int d() {
        return this.f8338i;
    }

    public final Map e() {
        return this.f8335c;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        kotlin.jvm.internal.j.f(buffer, "buffer");
        b(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) {
        kotlin.jvm.internal.j.f(buffer, "buffer");
        b(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        b(1L);
    }
}
