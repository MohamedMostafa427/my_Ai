package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c0 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10727b;

    /* synthetic */ c0(int i10, boolean z10, b0 b0Var) {
        this.f10726a = i10;
        this.f10727b = z10;
    }

    @Override // com.google.android.play.core.appupdate.d
    public final boolean a() {
        return this.f10727b;
    }

    @Override // com.google.android.play.core.appupdate.d
    public final int b() {
        return this.f10726a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f10726a == dVar.b() && this.f10727b == dVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f10726a ^ 1000003) * 1000003) ^ (true != this.f10727b ? 1237 : 1231);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f10726a + ", allowAssetPackDeletion=" + this.f10727b + "}";
    }
}
