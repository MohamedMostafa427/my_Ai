package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f10998a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10999c;

    m0(InputStream inputStream, long j10) {
        this.f10998a = inputStream;
        this.f10999c = j10;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f10998a.close();
        this.f10999c = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        long j10 = this.f10999c;
        if (j10 <= 0) {
            return -1;
        }
        this.f10999c = j10 - 1;
        return this.f10998a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.f10999c;
        if (j10 <= 0) {
            return -1;
        }
        int i12 = this.f10998a.read(bArr, i10, (int) Math.min(i11, j10));
        if (i12 != -1) {
            this.f10999c -= (long) i12;
        }
        return i12;
    }
}
