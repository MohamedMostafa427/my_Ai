package com.facebook;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends FilterOutputStream implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f8327a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8328c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f8329e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f8330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f8331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f8332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n0 f8333k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(OutputStream out, e0 requests, Map progressMap, long j10) {
        super(out);
        kotlin.jvm.internal.k.f(out, "out");
        kotlin.jvm.internal.k.f(requests, "requests");
        kotlin.jvm.internal.k.f(progressMap, "progressMap");
        this.f8327a = requests;
        this.f8328c = progressMap;
        this.f8329e = j10;
        this.f8330h = z.E();
    }

    private final void b(long j10) {
        n0 n0Var = this.f8333k;
        if (n0Var != null) {
            n0Var.a(j10);
        }
        long j11 = this.f8331i + j10;
        this.f8331i = j11;
        if (j11 >= this.f8332j + this.f8330h || j11 >= this.f8329e) {
            d();
        }
    }

    private final void d() {
        if (this.f8331i > this.f8332j) {
            for (e0.a aVar : this.f8327a.r()) {
            }
            this.f8332j = this.f8331i;
        }
    }

    @Override // com.facebook.m0
    public void a(GraphRequest graphRequest) {
        this.f8333k = graphRequest != null ? (n0) this.f8328c.get(graphRequest) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator it = this.f8328c.values().iterator();
        while (it.hasNext()) {
            ((n0) it.next()).c();
        }
        d();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer) throws IOException {
        kotlin.jvm.internal.k.f(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        b(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws IOException {
        kotlin.jvm.internal.k.f(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, i10, i11);
        b(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        b(1L);
    }
}
