package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r0 extends w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f11065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11066e;

    r0(int i10, String str, long j10, long j11, int i11) {
        this.f11062a = i10;
        this.f11063b = str;
        this.f11064c = j10;
        this.f11065d = j11;
        this.f11066e = i11;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final int a() {
        return this.f11062a;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final int b() {
        return this.f11066e;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final long c() {
        return this.f11064c;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final long d() {
        return this.f11065d;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final String e() {
        return this.f11063b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w3) {
            w3 w3Var = (w3) obj;
            if (this.f11062a == w3Var.a() && ((str = this.f11063b) != null ? str.equals(w3Var.e()) : w3Var.e() == null) && this.f11064c == w3Var.c() && this.f11065d == w3Var.d() && this.f11066e == w3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11063b;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i10 = this.f11062a;
        long j10 = this.f11064c;
        long j11 = this.f11065d;
        return ((((((iHashCode ^ ((i10 ^ 1000003) * 1000003)) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f11066e;
    }

    public final String toString() {
        return "SliceCheckpoint{fileExtractionStatus=" + this.f11062a + ", filePath=" + this.f11063b + ", fileOffset=" + this.f11064c + ", remainingBytes=" + this.f11065d + ", previousChunk=" + this.f11066e + "}";
    }
}
