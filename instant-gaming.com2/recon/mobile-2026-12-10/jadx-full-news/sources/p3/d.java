package p3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Queue f16570e = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f16571a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f16572c;

    d() {
    }

    public static d b(InputStream inputStream) {
        d dVar;
        Queue queue = f16570e;
        synchronized (queue) {
            dVar = (d) queue.poll();
        }
        if (dVar == null) {
            dVar = new d();
        }
        dVar.d(inputStream);
        return dVar;
    }

    public IOException a() {
        return this.f16572c;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f16571a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16571a.close();
    }

    void d(InputStream inputStream) {
        this.f16571a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f16571a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f16571a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f16571a.read();
        } catch (IOException e10) {
            this.f16572c = e10;
            throw e10;
        }
    }

    public void release() {
        this.f16572c = null;
        this.f16571a = null;
        Queue queue = f16570e;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f16571a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f16571a.skip(j10);
        } catch (IOException e10) {
            this.f16572c = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f16571a.read(bArr);
        } catch (IOException e10) {
            this.f16572c = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f16571a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f16572c = e10;
            throw e10;
        }
    }
}
