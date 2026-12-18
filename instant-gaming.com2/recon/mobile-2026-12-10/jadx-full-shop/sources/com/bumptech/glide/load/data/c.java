package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f6736a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f6737c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x2.b f6738e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6739h;

    public c(OutputStream outputStream, x2.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f6739h;
        if (i10 > 0) {
            this.f6736a.write(this.f6737c, 0, i10);
            this.f6739h = 0;
        }
    }

    private void b() throws IOException {
        if (this.f6739h == this.f6737c.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f6737c;
        if (bArr != null) {
            this.f6738e.put(bArr);
            this.f6737c = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f6736a.close();
            release();
        } catch (Throwable th) {
            this.f6736a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f6736a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f6737c;
        int i11 = this.f6739h;
        this.f6739h = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    c(OutputStream outputStream, x2.b bVar, int i10) {
        this.f6736a = outputStream;
        this.f6738e = bVar;
        this.f6737c = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f6739h;
            if (i15 == 0 && i13 >= this.f6737c.length) {
                this.f6736a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f6737c.length - i15);
            System.arraycopy(bArr, i14, this.f6737c, this.f6739h, iMin);
            this.f6739h += iMin;
            i12 += iMin;
            b();
        } while (i12 < i11);
    }
}
