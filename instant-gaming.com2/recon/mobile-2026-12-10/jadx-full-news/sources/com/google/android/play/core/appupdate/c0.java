package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c0 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10713b;

    /* synthetic */ c0(int i10, boolean z10, b0 b0Var) {
        this.f10712a = i10;
        this.f10713b = z10;
    }

    @Override // com.google.android.play.core.appupdate.d
    public final boolean a() {
        return this.f10713b;
    }

    @Override // com.google.android.play.core.appupdate.d
    public final int b() {
        return this.f10712a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f10712a == dVar.b() && this.f10713b == dVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f10712a ^ 1000003) * 1000003) ^ (true != this.f10713b ? 1237 : 1231);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f10712a + ", allowAssetPackDeletion=" + this.f10713b + "}";
    }
}
