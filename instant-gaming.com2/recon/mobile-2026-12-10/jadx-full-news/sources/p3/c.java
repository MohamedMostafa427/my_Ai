package p3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16568a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16569c;

    private c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f16568a = j10;
    }

    private int a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f16569c += i10;
            return i10;
        }
        if (this.f16568a - ((long) this.f16569c) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f16568a + ", but read: " + this.f16569c);
    }

    public static InputStream b(InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f16568a - ((long) this.f16569c), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        return a(super.read(bArr, i10, i11));
    }
}
