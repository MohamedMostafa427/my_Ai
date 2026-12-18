package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmptyCoroutineContext implements d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyCoroutineContext f14994a = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    private EmptyCoroutineContext() {
    }

    private final Object readResolve() {
        return f14994a;
    }

    @Override // kotlin.coroutines.d
    public d.b a(d.c key) {
        j.f(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.d
    public d f(d context) {
        j.f(context, "context");
        return context;
    }

    public int hashCode() {
        return 0;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, p operation) {
        j.f(operation, "operation");
        return obj;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // kotlin.coroutines.d
    public d y(d.c key) {
        j.f(key, "key");
        return this;
    }
}
