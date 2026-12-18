package com.facebook;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends FilterOutputStream implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f8341a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8342c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f8343e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f8344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f8345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f8346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n0 f8347k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(OutputStream out, e0 requests, Map progressMap, long j10) {
        super(out);
        kotlin.jvm.internal.j.f(out, "out");
        kotlin.jvm.internal.j.f(requests, "requests");
        kotlin.jvm.internal.j.f(progressMap, "progressMap");
        this.f8341a = requests;
        this.f8342c = progressMap;
        this.f8343e = j10;
        this.f8344h = z.E();
    }

    private final void b(long j10) {
        n0 n0Var = this.f8347k;
        if (n0Var != null) {
            n0Var.a(j10);
        }
        long j11 = this.f8345i + j10;
        this.f8345i = j11;
        if (j11 >= this.f8346j + this.f8344h || j11 >= this.f8343e) {
            d();
        }
    }

    private final void d() {
        if (this.f8345i > this.f8346j) {
            for (e0.a aVar : this.f8341a.r()) {
            }
            this.f8346j = this.f8345i;
        }
    }

    @Override // com.facebook.m0
    public void a(GraphRequest graphRequest) {
        this.f8347k = graphRequest != null ? (n0) this.f8342c.get(graphRequest) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator it = this.f8342c.values().iterator();
        while (it.hasNext()) {
            ((n0) it.next()).c();
        }
        d();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer) throws IOException {
        kotlin.jvm.internal.j.f(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        b(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws IOException {
        kotlin.jvm.internal.j.f(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, i10, i11);
        b(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        b(1L);
    }
}
