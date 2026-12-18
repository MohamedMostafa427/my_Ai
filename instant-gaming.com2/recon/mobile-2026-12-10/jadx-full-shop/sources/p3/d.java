package p3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Queue f16586e = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f16587a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f16588c;

    d() {
    }

    public static d b(InputStream inputStream) {
        d dVar;
        Queue queue = f16586e;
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
        return this.f16588c;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f16587a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16587a.close();
    }

    void d(InputStream inputStream) {
        this.f16587a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f16587a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f16587a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f16587a.read();
        } catch (IOException e10) {
            this.f16588c = e10;
            throw e10;
        }
    }

    public void release() {
        this.f16588c = null;
        this.f16587a = null;
        Queue queue = f16586e;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f16587a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f16587a.skip(j10);
        } catch (IOException e10) {
            this.f16588c = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f16587a.read(bArr);
        } catch (IOException e10) {
            this.f16588c = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f16587a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f16588c = e10;
            throw e10;
        }
    }
}
