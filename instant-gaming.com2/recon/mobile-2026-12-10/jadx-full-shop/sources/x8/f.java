package x8;

import java.util.Collection;
import java.util.ServiceLoader;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collection f18554a = t8.g.q(t8.g.b(ServiceLoader.load(kotlinx.coroutines.i0.class, kotlinx.coroutines.i0.class.getClassLoader()).iterator()));

    public static final Collection a() {
        return f18554a;
    }

    public static final void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
