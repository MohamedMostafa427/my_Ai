package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface u1 extends kotlin.coroutines.d.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f15345f = b.f15346a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public static /* synthetic */ void a(u1 u1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            u1Var.d(cancellationException);
        }

        public static Object b(u1 u1Var, Object obj, m8.p pVar) {
            return kotlin.coroutines.d.b.a.a(u1Var, obj, pVar);
        }

        public static kotlin.coroutines.d.b c(u1 u1Var, kotlin.coroutines.d.c cVar) {
            return kotlin.coroutines.d.b.a.b(u1Var, cVar);
        }

        public static kotlin.coroutines.d d(u1 u1Var, kotlin.coroutines.d.c cVar) {
            return kotlin.coroutines.d.b.a.c(u1Var, cVar);
        }

        public static kotlin.coroutines.d e(u1 u1Var, kotlin.coroutines.d dVar) {
            return kotlin.coroutines.d.b.a.d(u1Var, dVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements kotlin.coroutines.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f15346a = new b();

        private b() {
        }
    }

    boolean b();

    void d(CancellationException cancellationException);

    boolean i0();

    boolean isCancelled();

    a1 n(m8.l lVar);

    CancellationException p();

    boolean start();

    s u0(u uVar);

    a1 z(boolean z10, boolean z11, m8.l lVar);
}
