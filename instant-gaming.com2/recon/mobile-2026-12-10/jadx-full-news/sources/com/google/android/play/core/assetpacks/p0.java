package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p0 extends AssetPackState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f11036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f11037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f11040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f11041i;

    p0(String str, int i10, int i11, long j10, long j11, int i12, int i13, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f11033a = str;
        this.f11034b = i10;
        this.f11035c = i11;
        this.f11036d = j10;
        this.f11037e = j11;
        this.f11038f = i12;
        this.f11039g = i13;
        if (str2 == null) {
            throw new NullPointerException("Null availableVersionTag");
        }
        this.f11040h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null installedVersionTag");
        }
        this.f11041i = str3;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String b() {
        return this.f11040h;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long d() {
        return this.f11036d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.f11033a.equals(assetPackState.h()) && this.f11034b == assetPackState.i() && this.f11035c == assetPackState.f() && this.f11036d == assetPackState.d() && this.f11037e == assetPackState.j() && this.f11038f == assetPackState.k() && this.f11039g == assetPackState.l() && this.f11040h.equals(assetPackState.b()) && this.f11041i.equals(assetPackState.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int f() {
        return this.f11035c;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String g() {
        return this.f11041i;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String h() {
        return this.f11033a;
    }

    public final int hashCode() {
        int iHashCode = this.f11033a.hashCode() ^ 1000003;
        long j10 = this.f11037e;
        String str = this.f11040h;
        long j11 = this.f11036d;
        return (((((((((((((((iHashCode * 1000003) ^ this.f11034b) * 1000003) ^ this.f11035c) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f11038f) * 1000003) ^ this.f11039g) * 1000003) ^ str.hashCode()) * 1000003) ^ this.f11041i.hashCode();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int i() {
        return this.f11034b;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long j() {
        return this.f11037e;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int k() {
        return this.f11038f;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int l() {
        return this.f11039g;
    }

    public final String toString() {
        return "AssetPackState{name=" + this.f11033a + ", status=" + this.f11034b + ", errorCode=" + this.f11035c + ", bytesDownloaded=" + this.f11036d + ", totalBytesToDownload=" + this.f11037e + ", transferProgressPercentage=" + this.f11038f + ", updateAvailability=" + this.f11039g + ", availableVersionTag=" + this.f11040h + ", installedVersionTag=" + this.f11041i + "}";
    }
}
