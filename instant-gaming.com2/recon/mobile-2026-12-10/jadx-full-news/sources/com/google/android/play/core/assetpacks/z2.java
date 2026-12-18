package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class z2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Enumeration f11217a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f11218c;

    public z2(Enumeration enumeration) throws IOException {
        this.f11217a = enumeration;
        a();
    }

    final void a() throws IOException {
        InputStream inputStream = this.f11218c;
        if (inputStream != null) {
            inputStream.close();
        }
        if (this.f11217a.hasMoreElements()) {
            this.f11218c = new FileInputStream((File) this.f11217a.nextElement());
        } else {
            this.f11218c = null;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        InputStream inputStream = this.f11218c;
        if (inputStream != null) {
            inputStream.close();
            this.f11218c = null;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f11218c;
            if (inputStream == null) {
                return -1;
            }
            int i10 = inputStream.read();
            if (i10 != -1) {
                return i10;
            }
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f11218c == null) {
            return -1;
        }
        bArr.getClass();
        if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        do {
            int i12 = this.f11218c.read(bArr, i10, i11);
            if (i12 > 0) {
                return i12;
            }
            a();
        } while (this.f11218c != null);
        return -1;
    }
}
