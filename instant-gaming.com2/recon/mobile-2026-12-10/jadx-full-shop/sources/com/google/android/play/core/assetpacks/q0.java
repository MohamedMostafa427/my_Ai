package com.google.android.play.core.assetpacks;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class q0 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11065b;

    q0(long j10, Map map) {
        this.f11064a = j10;
        this.f11065b = map;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final Map c() {
        return this.f11065b;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final long d() {
        return this.f11064a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f11064a == bVar.d() && this.f11065b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f11064a;
        return ((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f11065b.hashCode();
    }

    public final String toString() {
        return "AssetPackStates{totalBytes=" + this.f11064a + ", packStates=" + this.f11065b.toString() + "}";
    }
}
