package p3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16584a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16585c;

    private c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f16584a = j10;
    }

    private int a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f16585c += i10;
            return i10;
        }
        if (this.f16584a - ((long) this.f16585c) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f16584a + ", but read: " + this.f16585c);
    }

    public static InputStream b(InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f16584a - ((long) this.f16585c), ((FilterInputStream) this).in.available());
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
