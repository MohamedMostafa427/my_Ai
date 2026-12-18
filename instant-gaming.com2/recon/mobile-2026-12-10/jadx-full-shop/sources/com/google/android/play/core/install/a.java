package com.google.android.play.core.install;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends InstallState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11239e;

    a(int i10, long j10, long j11, int i11, String str) {
        this.f11235a = i10;
        this.f11236b = j10;
        this.f11237c = j11;
        this.f11238d = i11;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f11239e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f11236b;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int b() {
        return this.f11238d;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int c() {
        return this.f11235a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f11239e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f11237c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f11235a == installState.c() && this.f11236b == installState.a() && this.f11237c == installState.e() && this.f11238d == installState.b() && this.f11239e.equals(installState.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f11235a ^ 1000003;
        long j10 = this.f11236b;
        long j11 = this.f11237c;
        return (((((((i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f11238d) * 1000003) ^ this.f11239e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f11235a + ", bytesDownloaded=" + this.f11236b + ", totalBytesToDownload=" + this.f11237c + ", installErrorCode=" + this.f11238d + ", packageName=" + this.f11239e + "}";
    }
}
