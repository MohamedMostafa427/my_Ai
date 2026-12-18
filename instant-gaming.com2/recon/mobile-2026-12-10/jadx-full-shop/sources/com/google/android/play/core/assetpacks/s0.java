package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class s0 extends d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f11105f;

    s0(String str, long j10, int i10, boolean z10, boolean z11, byte[] bArr) {
        this.f11100a = str;
        this.f11101b = j10;
        this.f11102c = i10;
        this.f11103d = z10;
        this.f11104e = z11;
        this.f11105f = bArr;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final int a() {
        return this.f11102c;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final long b() {
        return this.f11101b;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final String c() {
        return this.f11100a;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final boolean d() {
        return this.f11104e;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final boolean e() {
        return this.f11103d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d4) {
            d4 d4Var = (d4) obj;
            String str = this.f11100a;
            if (str != null ? str.equals(d4Var.c()) : d4Var.c() == null) {
                if (this.f11101b == d4Var.b() && this.f11102c == d4Var.a() && this.f11103d == d4Var.e() && this.f11104e == d4Var.d()) {
                    if (Arrays.equals(this.f11105f, d4Var instanceof s0 ? ((s0) d4Var).f11105f : d4Var.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.d4
    final byte[] f() {
        return this.f11105f;
    }

    public final int hashCode() {
        String str = this.f11100a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f11101b;
        int i10 = this.f11102c;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ i10) * 1000003) ^ (true != this.f11103d ? 1237 : 1231)) * 1000003) ^ (true != this.f11104e ? 1237 : 1231)) * 1000003) ^ Arrays.hashCode(this.f11105f);
    }

    public final String toString() {
        return "ZipEntry{name=" + this.f11100a + ", size=" + this.f11101b + ", compressionMethod=" + this.f11102c + ", isPartial=" + this.f11103d + ", isEndOfArchive=" + this.f11104e + ", headerBytes=" + Arrays.toString(this.f11105f) + "}";
    }
}
