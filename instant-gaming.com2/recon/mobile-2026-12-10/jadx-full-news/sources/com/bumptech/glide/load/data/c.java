package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f6723a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f6724c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x2.b f6725e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6726h;

    public c(OutputStream outputStream, x2.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f6726h;
        if (i10 > 0) {
            this.f6723a.write(this.f6724c, 0, i10);
            this.f6726h = 0;
        }
    }

    private void b() throws IOException {
        if (this.f6726h == this.f6724c.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f6724c;
        if (bArr != null) {
            this.f6725e.put(bArr);
            this.f6724c = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f6723a.close();
            release();
        } catch (Throwable th) {
            this.f6723a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f6723a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f6724c;
        int i11 = this.f6726h;
        this.f6726h = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    c(OutputStream outputStream, x2.b bVar, int i10) {
        this.f6723a = outputStream;
        this.f6725e = bVar;
        this.f6724c = (byte[]) bVar.d(i10, byte[].class);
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
            int i15 = this.f6726h;
            if (i15 == 0 && i13 >= this.f6724c.length) {
                this.f6723a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f6724c.length - i15);
            System.arraycopy(bArr, i14, this.f6724c, this.f6726h, iMin);
            this.f6726h += iMin;
            i12 += iMin;
            b();
        } while (i12 < i11);
    }
}
