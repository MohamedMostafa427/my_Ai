package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class r0 extends w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f11079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11080e;

    r0(int i10, String str, long j10, long j11, int i11) {
        this.f11076a = i10;
        this.f11077b = str;
        this.f11078c = j10;
        this.f11079d = j11;
        this.f11080e = i11;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final int a() {
        return this.f11076a;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final int b() {
        return this.f11080e;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final long c() {
        return this.f11078c;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final long d() {
        return this.f11079d;
    }

    @Override // com.google.android.play.core.assetpacks.w3
    final String e() {
        return this.f11077b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w3) {
            w3 w3Var = (w3) obj;
            if (this.f11076a == w3Var.a() && ((str = this.f11077b) != null ? str.equals(w3Var.e()) : w3Var.e() == null) && this.f11078c == w3Var.c() && this.f11079d == w3Var.d() && this.f11080e == w3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11077b;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i10 = this.f11076a;
        long j10 = this.f11078c;
        long j11 = this.f11079d;
        return ((((((iHashCode ^ ((i10 ^ 1000003) * 1000003)) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f11080e;
    }

    public final String toString() {
        return "SliceCheckpoint{fileExtractionStatus=" + this.f11076a + ", filePath=" + this.f11077b + ", fileOffset=" + this.f11078c + ", remainingBytes=" + this.f11079d + ", previousChunk=" + this.f11080e + "}";
    }
}
