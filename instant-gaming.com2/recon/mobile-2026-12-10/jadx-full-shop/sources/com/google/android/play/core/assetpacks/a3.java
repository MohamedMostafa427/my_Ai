package com.google.android.play.core.assetpacks;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f10788a = new byte[BlockstoreClient.MAX_SIZE];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f10796i;

    public a3() {
        d();
    }

    private final int e(int i10, byte[] bArr, int i11, int i12) {
        int i13 = this.f10789b;
        if (i13 >= i10) {
            return 0;
        }
        int iMin = Math.min(i12, i10 - i13);
        System.arraycopy(bArr, i11, this.f10788a, this.f10789b, iMin);
        int i14 = this.f10789b + iMin;
        this.f10789b = i14;
        if (i14 < i10) {
            return -1;
        }
        return iMin;
    }

    public final int a() {
        return this.f10793f;
    }

    public final int b(byte[] bArr, int i10, int i11) {
        int iE = e(30, bArr, i10, i11);
        if (iE == -1) {
            return -1;
        }
        if (this.f10790c == -1) {
            long jB = a1.b(this.f10788a, 0);
            this.f10790c = jB;
            if (jB == 67324752) {
                this.f10795h = false;
                this.f10791d = a1.b(this.f10788a, 18);
                this.f10794g = a1.a(this.f10788a, 8);
                this.f10792e = a1.a(this.f10788a, 26);
                int iA = this.f10792e + 30 + a1.a(this.f10788a, 28);
                this.f10793f = iA;
                int length = this.f10788a.length;
                if (length < iA) {
                    do {
                        length += length;
                    } while (length < iA);
                    this.f10788a = Arrays.copyOf(this.f10788a, length);
                }
            } else {
                this.f10795h = true;
            }
        }
        int iE2 = e(this.f10793f, bArr, i10 + iE, i11 - iE);
        if (iE2 == -1) {
            return -1;
        }
        int i12 = iE + iE2;
        if (!this.f10795h && this.f10796i == null) {
            this.f10796i = new String(this.f10788a, 30, this.f10792e);
        }
        return i12;
    }

    public final d4 c() {
        int i10 = this.f10789b;
        int i11 = this.f10793f;
        if (i10 < i11) {
            return new s0(this.f10796i, this.f10791d, this.f10794g, true, this.f10795h, Arrays.copyOf(this.f10788a, i10));
        }
        s0 s0Var = new s0(this.f10796i, this.f10791d, this.f10794g, false, this.f10795h, Arrays.copyOf(this.f10788a, i11));
        d();
        return s0Var;
    }

    public final void d() {
        this.f10789b = 0;
        this.f10792e = -1;
        this.f10790c = -1L;
        this.f10795h = false;
        this.f10793f = 30;
        this.f10791d = -1L;
        this.f10794g = -1;
        this.f10796i = null;
    }
}
