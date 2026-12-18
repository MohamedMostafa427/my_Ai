package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l1 extends h0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15277e = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            super(h0.f15258c, new m8.l() { // from class: kotlinx.coroutines.k1
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return l1.a.d((kotlin.coroutines.d.b) obj);
                }
            });
        }
    }

    public abstract Executor J0();
}
