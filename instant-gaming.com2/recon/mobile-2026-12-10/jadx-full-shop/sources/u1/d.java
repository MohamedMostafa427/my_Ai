package u1;

import kotlin.jvm.internal.j;
import kotlinx.coroutines.o2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final kotlin.coroutines.d.b a(ThreadLocal threadLocal, Object obj) {
        j.f(threadLocal, "<this>");
        return o2.a(threadLocal, obj);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }
}
