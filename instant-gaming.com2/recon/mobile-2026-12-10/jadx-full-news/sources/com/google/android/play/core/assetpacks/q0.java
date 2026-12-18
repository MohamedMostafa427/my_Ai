package com.google.android.play.core.assetpacks;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class q0 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11051b;

    q0(long j10, Map map) {
        this.f11050a = j10;
        this.f11051b = map;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final Map c() {
        return this.f11051b;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final long d() {
        return this.f11050a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f11050a == bVar.d() && this.f11051b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f11050a;
        return ((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f11051b.hashCode();
    }

    public final String toString() {
        return "AssetPackStates{totalBytes=" + this.f11050a + ", packStates=" + this.f11051b.toString() + "}";
    }
}
