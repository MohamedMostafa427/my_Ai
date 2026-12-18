package com.google.android.play.core.assetpacks;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f10774a = new byte[BlockstoreClient.MAX_SIZE];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f10782i;

    public a3() {
        d();
    }

    private final int e(int i10, byte[] bArr, int i11, int i12) {
        int i13 = this.f10775b;
        if (i13 >= i10) {
            return 0;
        }
        int iMin = Math.min(i12, i10 - i13);
        System.arraycopy(bArr, i11, this.f10774a, this.f10775b, iMin);
        int i14 = this.f10775b + iMin;
        this.f10775b = i14;
        if (i14 < i10) {
            return -1;
        }
        return iMin;
    }

    public final int a() {
        return this.f10779f;
    }

    public final int b(byte[] bArr, int i10, int i11) {
        int iE = e(30, bArr, i10, i11);
        if (iE == -1) {
            return -1;
        }
        if (this.f10776c == -1) {
            long jB = a1.b(this.f10774a, 0);
            this.f10776c = jB;
            if (jB == 67324752) {
                this.f10781h = false;
                this.f10777d = a1.b(this.f10774a, 18);
                this.f10780g = a1.a(this.f10774a, 8);
                this.f10778e = a1.a(this.f10774a, 26);
                int iA = this.f10778e + 30 + a1.a(this.f10774a, 28);
                this.f10779f = iA;
                int length = this.f10774a.length;
                if (length < iA) {
                    do {
                        length += length;
                    } while (length < iA);
                    this.f10774a = Arrays.copyOf(this.f10774a, length);
                }
            } else {
                this.f10781h = true;
            }
        }
        int iE2 = e(this.f10779f, bArr, i10 + iE, i11 - iE);
        if (iE2 == -1) {
            return -1;
        }
        int i12 = iE + iE2;
        if (!this.f10781h && this.f10782i == null) {
            this.f10782i = new String(this.f10774a, 30, this.f10778e);
        }
        return i12;
    }

    public final d4 c() {
        int i10 = this.f10775b;
        int i11 = this.f10779f;
        if (i10 < i11) {
            return new s0(this.f10782i, this.f10777d, this.f10780g, true, this.f10781h, Arrays.copyOf(this.f10774a, i10));
        }
        s0 s0Var = new s0(this.f10782i, this.f10777d, this.f10780g, false, this.f10781h, Arrays.copyOf(this.f10774a, i11));
        d();
        return s0Var;
    }

    public final void d() {
        this.f10775b = 0;
        this.f10778e = -1;
        this.f10776c = -1L;
        this.f10781h = false;
        this.f10779f = 30;
        this.f10777d = -1L;
        this.f10780g = -1;
        this.f10782i = null;
    }
}
