package com.google.android.play.core.install;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends InstallState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11225e;

    a(int i10, long j10, long j11, int i11, String str) {
        this.f11221a = i10;
        this.f11222b = j10;
        this.f11223c = j11;
        this.f11224d = i11;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f11225e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f11222b;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int b() {
        return this.f11224d;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int c() {
        return this.f11221a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f11225e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f11223c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f11221a == installState.c() && this.f11222b == installState.a() && this.f11223c == installState.e() && this.f11224d == installState.b() && this.f11225e.equals(installState.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f11221a ^ 1000003;
        long j10 = this.f11222b;
        long j11 = this.f11223c;
        return (((((((i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f11224d) * 1000003) ^ this.f11225e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f11221a + ", bytesDownloaded=" + this.f11222b + ", totalBytesToDownload=" + this.f11223c + ", installErrorCode=" + this.f11224d + ", packageName=" + this.f11225e + "}";
    }
}
