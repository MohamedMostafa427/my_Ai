package x8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static final x b(Object obj) {
        if (obj == b.f18549a) {
            throw new IllegalStateException("Does not contain segment");
        }
        kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (x) obj;
    }

    public static final boolean c(Object obj) {
        return obj == b.f18549a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
