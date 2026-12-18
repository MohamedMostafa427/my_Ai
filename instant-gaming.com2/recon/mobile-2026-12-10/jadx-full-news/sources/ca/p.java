package ca;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f6582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f6583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f6584c = true;

    p(Object obj, n nVar) {
        this.f6582a = obj;
        this.f6583b = nVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f6582a == pVar.f6582a && this.f6583b.equals(pVar.f6583b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f6582a.hashCode() + this.f6583b.f6569f.hashCode();
    }
}
