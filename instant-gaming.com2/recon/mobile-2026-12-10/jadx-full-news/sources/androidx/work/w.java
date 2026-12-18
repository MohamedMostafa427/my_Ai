package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c f6015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.C0085b f6016b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f6017a;

            public a(Throwable th) {
                this.f6017a = th;
            }

            public String toString() {
                return "FAILURE (" + this.f6017a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: androidx.work.w$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0085b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0085b() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f6015a = new b.c();
        f6016b = new b.C0085b();
    }

    ListenableFuture getResult();
}
