package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11027e;

    o0(int i10, String str, String str2) {
        this.f11025c = i10;
        this.f11026d = str;
        this.f11027e = str2;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final String a() {
        return this.f11027e;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final int b() {
        return this.f11025c;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final String c() {
        return this.f11026d;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f11025c == aVar.b() && ((str = this.f11026d) != null ? str.equals(aVar.c()) : aVar.c() == null) && ((str2 = this.f11027e) != null ? str2.equals(aVar.a()) : aVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11026d;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i10 = this.f11025c;
        String str2 = this.f11027e;
        return ((iHashCode ^ ((i10 ^ 1000003) * 1000003)) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AssetPackLocation{packStorageMethod=" + this.f11025c + ", path=" + this.f11026d + ", assetsPath=" + this.f11027e + "}";
    }
}
