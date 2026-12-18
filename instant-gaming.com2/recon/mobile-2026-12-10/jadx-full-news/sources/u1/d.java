package u1;

import kotlin.jvm.internal.k;
import kotlinx.coroutines.o2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final kotlin.coroutines.d.b a(ThreadLocal threadLocal, Object obj) {
        k.f(threadLocal, "<this>");
        return o2.a(threadLocal, obj);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }
}
