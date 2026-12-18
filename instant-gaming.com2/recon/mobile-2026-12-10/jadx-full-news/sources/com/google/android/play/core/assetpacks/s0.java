package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class s0 extends d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f11091f;

    s0(String str, long j10, int i10, boolean z10, boolean z11, byte[] bArr) {
        this.f11086a = str;
        this.f11087b = j10;
        this.f11088c = i10;
        this.f11089d = z10;
        this.f11090e = z11;
        this.f11091f = bArr;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final int a() {
        return this.f11088c;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final long b() {
        return this.f11087b;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final String c() {
        return this.f11086a;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final boolean d() {
        return this.f11090e;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final boolean e() {
        return this.f11089d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d4) {
            d4 d4Var = (d4) obj;
            String str = this.f11086a;
            if (str != null ? str.equals(d4Var.c()) : d4Var.c() == null) {
                if (this.f11087b == d4Var.b() && this.f11088c == d4Var.a() && this.f11089d == d4Var.e() && this.f11090e == d4Var.d()) {
                    if (Arrays.equals(this.f11091f, d4Var instanceof s0 ? ((s0) d4Var).f11091f : d4Var.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final byte[] f() {
        return this.f11091f;
    }

    public final int hashCode() {
        String str = this.f11086a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f11087b;
        int i10 = this.f11088c;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ i10) * 1000003) ^ (true != this.f11089d ? 1237 : 1231)) * 1000003) ^ (true != this.f11090e ? 1237 : 1231)) * 1000003) ^ Arrays.hashCode(this.f11091f);
    }

    public final String toString() {
        return "ZipEntry{name=" + this.f11086a + ", size=" + this.f11087b + ", compressionMethod=" + this.f11088c + ", isPartial=" + this.f11089d + ", isEndOfArchive=" + this.f11090e + ", headerBytes=" + Arrays.toString(this.f11091f) + "}";
    }
}
