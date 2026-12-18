package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l1 extends h0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15261e = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends kotlin.coroutines.b {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l1 d(kotlin.coroutines.d.b bVar) {
            if (bVar instanceof l1) {
                return (l1) bVar;
            }
            return null;
        }

        private a() {
            super(h0.f15242c, new m8.l() { // from class: kotlinx.coroutines.k1
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return l1.a.d((kotlin.coroutines.d.b) obj);
                }
            });
        }
    }

    public abstract Executor J0();
}
