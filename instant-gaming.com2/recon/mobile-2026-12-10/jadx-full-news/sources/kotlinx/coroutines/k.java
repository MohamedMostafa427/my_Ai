package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface k extends g2 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m8.l f15258a;

        public a(m8.l lVar) {
            this.f15258a = lVar;
        }

        @Override // kotlinx.coroutines.k
        public void a(Throwable th) {
            this.f15258a.invoke(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + n0.a(this.f15258a) + '@' + n0.b(this) + ']';
        }
    }

    void a(Throwable th);
}
