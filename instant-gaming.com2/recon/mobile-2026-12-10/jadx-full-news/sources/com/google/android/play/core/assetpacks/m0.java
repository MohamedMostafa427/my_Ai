package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f10984a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10985c;

    m0(InputStream inputStream, long j10) {
        this.f10984a = inputStream;
        this.f10985c = j10;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f10984a.close();
        this.f10985c = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        long j10 = this.f10985c;
        if (j10 <= 0) {
            return -1;
        }
        this.f10985c = j10 - 1;
        return this.f10984a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.f10985c;
        if (j10 <= 0) {
            return -1;
        }
        int i12 = this.f10984a.read(bArr, i10, (int) Math.min(i11, j10));
        if (i12 != -1) {
            this.f10985c -= (long) i12;
        }
        return i12;
    }
}
