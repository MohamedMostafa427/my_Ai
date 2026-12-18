package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f6988a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6989c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6990e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x2.b f6993j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, x2.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f6991h;
        if (i10 != -1) {
            int i11 = this.f6992i - i10;
            int i12 = this.f6990e;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f6989c == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f6993j.d(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f6988a = bArr2;
                    this.f6993j.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f6992i - this.f6991h;
                this.f6992i = i13;
                this.f6991h = 0;
                this.f6989c = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f6992i;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f6989c = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f6991h = -1;
            this.f6992i = 0;
            this.f6989c = i16;
        }
        return i16;
    }

    private static IOException d() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f6988a == null || inputStream == null) {
            throw d();
        }
        return (this.f6989c - this.f6992i) + inputStream.available();
    }

    public synchronized void b() {
        this.f6990e = this.f6988a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f6988a != null) {
            this.f6993j.put(this.f6988a);
            this.f6988a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f6990e = Math.max(this.f6990e, i10);
        this.f6991h = this.f6992i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f6988a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw d();
        }
        if (this.f6992i >= this.f6989c && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f6988a && (bArr = this.f6988a) == null) {
            throw d();
        }
        int i10 = this.f6989c;
        int i11 = this.f6992i;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f6992i = i11 + 1;
        return bArr[i11] & 255;
    }

    public synchronized void release() {
        if (this.f6988a != null) {
            this.f6993j.put(this.f6988a);
            this.f6988a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f6988a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f6991h;
        if (-1 == i10) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f6992i + " markLimit: " + this.f6990e);
        }
        this.f6992i = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f6988a;
        if (bArr == null) {
            throw d();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw d();
        }
        int i10 = this.f6989c;
        int i11 = this.f6992i;
        if (i10 - i11 >= j10) {
            this.f6992i = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f6992i = i10;
        if (this.f6991h == -1 || j10 > this.f6990e) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.f6991h = -1;
            }
            return j11 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f6989c;
        int i13 = this.f6992i;
        if (i12 - i13 >= j10 - j11) {
            this.f6992i = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f6992i = i12;
        return j12;
    }

    RecyclableBufferedInputStream(InputStream inputStream, x2.b bVar, int i10) {
        super(inputStream);
        this.f6991h = -1;
        this.f6993j = bVar;
        this.f6988a = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f6988a;
        if (bArr2 == null) {
            throw d();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f6992i;
            int i15 = this.f6989c;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f6992i += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f6991h == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f6988a && (bArr2 = this.f6988a) == null) {
                        throw d();
                    }
                    int i17 = this.f6989c;
                    int i18 = this.f6992i;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f6992i += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            throw d();
        }
    }
}
