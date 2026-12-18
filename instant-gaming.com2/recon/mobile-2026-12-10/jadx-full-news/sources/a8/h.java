package a8;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f320b;

    public h(int i10, Object obj) {
        this.f319a = i10;
        this.f320b = obj;
    }

    public final int a() {
        return this.f319a;
    }

    public final Object b() {
        return this.f320b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f319a == hVar.f319a && k.a(this.f320b, hVar.f320b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f319a) * 31;
        Object obj = this.f320b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f319a + ", value=" + this.f320b + ')';
    }
}
