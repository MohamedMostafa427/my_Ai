package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p0 extends AssetPackState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f11050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f11051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f11054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f11055i;

    p0(String str, int i10, int i11, long j10, long j11, int i12, int i13, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f11047a = str;
        this.f11048b = i10;
        this.f11049c = i11;
        this.f11050d = j10;
        this.f11051e = j11;
        this.f11052f = i12;
        this.f11053g = i13;
        if (str2 == null) {
            throw new NullPointerException("Null availableVersionTag");
        }
        this.f11054h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null installedVersionTag");
        }
        this.f11055i = str3;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String b() {
        return this.f11054h;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long d() {
        return this.f11050d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.f11047a.equals(assetPackState.h()) && this.f11048b == assetPackState.i() && this.f11049c == assetPackState.f() && this.f11050d == assetPackState.d() && this.f11051e == assetPackState.j() && this.f11052f == assetPackState.k() && this.f11053g == assetPackState.l() && this.f11054h.equals(assetPackState.b()) && this.f11055i.equals(assetPackState.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int f() {
        return this.f11049c;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String g() {
        return this.f11055i;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String h() {
        return this.f11047a;
    }

    public final int hashCode() {
        int iHashCode = this.f11047a.hashCode() ^ 1000003;
        long j10 = this.f11051e;
        String str = this.f11054h;
        long j11 = this.f11050d;
        return (((((((((((((((iHashCode * 1000003) ^ this.f11048b) * 1000003) ^ this.f11049c) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f11052f) * 1000003) ^ this.f11053g) * 1000003) ^ str.hashCode()) * 1000003) ^ this.f11055i.hashCode();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int i() {
        return this.f11048b;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long j() {
        return this.f11051e;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int k() {
        return this.f11052f;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int l() {
        return this.f11053g;
    }

    public final String toString() {
        return "AssetPackState{name=" + this.f11047a + ", status=" + this.f11048b + ", errorCode=" + this.f11049c + ", bytesDownloaded=" + this.f11050d + ", totalBytesToDownload=" + this.f11051e + ", transferProgressPercentage=" + this.f11052f + ", updateAvailability=" + this.f11053g + ", availableVersionTag=" + this.f11054h + ", installedVersionTag=" + this.f11055i + "}";
    }
}
