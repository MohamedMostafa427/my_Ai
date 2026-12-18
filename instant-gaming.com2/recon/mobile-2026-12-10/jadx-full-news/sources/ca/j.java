package ca;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f6558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f6559b;

    j() {
    }

    synchronized void a(i iVar) {
        try {
            if (iVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            i iVar2 = this.f6559b;
            if (iVar2 != null) {
                iVar2.f6557c = iVar;
                this.f6559b = iVar;
            } else {
                if (this.f6558a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f6559b = iVar;
                this.f6558a = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized i b() {
        i iVar;
        iVar = this.f6558a;
        if (iVar != null) {
            i iVar2 = iVar.f6557c;
            this.f6558a = iVar2;
            if (iVar2 == null) {
                this.f6559b = null;
            }
        }
        return iVar;
    }

    synchronized i c(int i10) {
        try {
            if (this.f6558a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
