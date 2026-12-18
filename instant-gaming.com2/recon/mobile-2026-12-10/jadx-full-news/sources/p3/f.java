package p3;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f16576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f16577b;

        a(b bVar) {
            this.f16577b = bVar;
        }

        @Override // p3.f.b
        public Object get() {
            if (this.f16576a == null) {
                synchronized (this) {
                    try {
                        if (this.f16576a == null) {
                            this.f16576a = k.e(this.f16577b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f16576a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
