package x8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static final x b(Object obj) {
        if (obj == b.f18533a) {
            throw new IllegalStateException("Does not contain segment");
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (x) obj;
    }

    public static final boolean c(Object obj) {
        return obj == b.f18533a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
