package com.google.android.play.core.assetpacks;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d1 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3 f10809a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10810c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f10811e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10813i;

    d1(InputStream inputStream) {
        super(inputStream);
        this.f10809a = new a3();
        this.f10810c = new byte[BlockstoreClient.MAX_SIZE];
        this.f10812h = false;
        this.f10813i = false;
    }

    private final int f(byte[] bArr, int i10, int i11) {
        return Math.max(0, super.read(bArr, i10, i11));
    }

    private final boolean k(int i10) {
        int iF = f(this.f10810c, 0, i10);
        if (iF != i10) {
            int i11 = i10 - iF;
            if (f(this.f10810c, iF, i11) != i11) {
                this.f10809a.b(this.f10810c, 0, iF);
                return false;
            }
        }
        this.f10809a.b(this.f10810c, 0, i10);
        return true;
    }

    final long a() {
        return this.f10811e;
    }

    final d4 b() {
        byte[] bArr;
        if (this.f10811e > 0) {
            do {
                bArr = this.f10810c;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.f10812h || this.f10813i) {
            return new s0(null, -1L, -1, false, false, null);
        }
        if (!k(30)) {
            this.f10812h = true;
            return this.f10809a.c();
        }
        d4 d4VarC = this.f10809a.c();
        if (d4VarC.d()) {
            this.f10813i = true;
            return d4VarC;
        }
        if (d4VarC.b() == 4294967295L) {
            throw new cz("Files bigger than 4GiB are not supported.");
        }
        int iA = this.f10809a.a() - 30;
        int length = this.f10810c.length;
        long j10 = iA;
        if (j10 > length) {
            do {
                length += length;
            } while (length < j10);
            this.f10810c = Arrays.copyOf(this.f10810c, length);
        }
        if (!k(iA)) {
            this.f10812h = true;
            return this.f10809a.c();
        }
        d4 d4VarC2 = this.f10809a.c();
        this.f10811e = d4VarC2.b();
        return d4VarC2;
    }

    final boolean d() {
        return this.f10813i;
    }

    final boolean e() {
        return this.f10812h;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        long j10 = this.f10811e;
        if (j10 <= 0 || this.f10812h) {
            return -1;
        }
        int iF = f(bArr, i10, (int) Math.min(j10, i11));
        this.f10811e -= (long) iF;
        if (iF != 0) {
            return iF;
        }
        this.f10812h = true;
        return 0;
    }
}
