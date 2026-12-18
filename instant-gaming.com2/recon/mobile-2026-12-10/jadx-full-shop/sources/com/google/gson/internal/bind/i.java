package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends j7.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Writer f12315v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final com.google.gson.i f12316w = new com.google.gson.i("closed");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f12317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f12318t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.gson.f f12319u;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public i() {
        super(f12315v);
        this.f12317s = new ArrayList();
        this.f12319u = com.google.gson.g.f12247a;
    }

    private com.google.gson.f J0() {
        List list = this.f12317s;
        return (com.google.gson.f) list.get(list.size() - 1);
    }

    private void K0(com.google.gson.f fVar) {
        if (this.f12318t != null) {
            if (!fVar.h() || p()) {
                ((com.google.gson.h) J0()).l(this.f12318t, fVar);
            }
            this.f12318t = null;
            return;
        }
        if (this.f12317s.isEmpty()) {
            this.f12319u = fVar;
            return;
        }
        com.google.gson.f fVarJ0 = J0();
        if (!(fVarJ0 instanceof com.google.gson.e)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.e) fVarJ0).l(fVar);
    }

    @Override // j7.b
    public j7.b E(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f12317s.isEmpty() || this.f12318t != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(J0() instanceof com.google.gson.h)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f12318t = str;
        return this;
    }

    @Override // j7.b
    public j7.b G0(boolean z10) {
        K0(new com.google.gson.i(Boolean.valueOf(z10)));
        return this;
    }

    public com.google.gson.f I0() {
        if (this.f12317s.isEmpty()) {
            return this.f12319u;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12317s);
    }

    @Override // j7.b
    public j7.b J() {
        K0(com.google.gson.g.f12247a);
        return this;
    }

    @Override // j7.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12317s.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f12317s.add(f12316w);
    }

    @Override // j7.b
    public j7.b e() {
        com.google.gson.e eVar = new com.google.gson.e();
        K0(eVar);
        this.f12317s.add(eVar);
        return this;
    }

    @Override // j7.b
    public j7.b f() {
        com.google.gson.h hVar = new com.google.gson.h();
        K0(hVar);
        this.f12317s.add(hVar);
        return this;
    }

    @Override // j7.b
    public j7.b n() {
        if (this.f12317s.isEmpty() || this.f12318t != null) {
            throw new IllegalStateException();
        }
        if (!(J0() instanceof com.google.gson.e)) {
            throw new IllegalStateException();
        }
        List list = this.f12317s;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // j7.b
    public j7.b o() {
        if (this.f12317s.isEmpty() || this.f12318t != null) {
            throw new IllegalStateException();
        }
        if (!(J0() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        List list = this.f12317s;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // j7.b
    public j7.b s0(double d10) {
        if (z() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            K0(new com.google.gson.i(Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    @Override // j7.b
    public j7.b u0(long j10) {
        K0(new com.google.gson.i(Long.valueOf(j10)));
        return this;
    }

    @Override // j7.b
    public j7.b w0(Boolean bool) {
        if (bool == null) {
            return J();
        }
        K0(new com.google.gson.i(bool));
        return this;
    }

    @Override // j7.b
    public j7.b y0(Number number) {
        if (number == null) {
            return J();
        }
        if (!z()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        K0(new com.google.gson.i(number));
        return this;
    }

    @Override // j7.b
    public j7.b z0(String str) {
        if (str == null) {
            return J();
        }
        K0(new com.google.gson.i(str));
        return this;
    }

    @Override // j7.b, java.io.Flushable
    public void flush() {
    }
}
