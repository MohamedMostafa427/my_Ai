package ca;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f6595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f6596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f6597c = true;

    p(Object obj, n nVar) {
        this.f6595a = obj;
        this.f6596b = nVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f6595a == pVar.f6595a && this.f6596b.equals(pVar.f6596b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f6595a.hashCode() + this.f6596b.f6582f.hashCode();
    }
}
