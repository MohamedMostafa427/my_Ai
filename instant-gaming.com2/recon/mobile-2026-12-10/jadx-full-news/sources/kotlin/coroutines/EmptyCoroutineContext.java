package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class EmptyCoroutineContext implements d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyCoroutineContext f14977a = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    private EmptyCoroutineContext() {
    }

    private final Object readResolve() {
        return f14977a;
    }

    @Override // kotlin.coroutines.d
    public d.b a(d.c key) {
        k.f(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.d
    public d f(d context) {
        k.f(context, "context");
        return context;
    }

    public int hashCode() {
        return 0;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, p operation) {
        k.f(operation, "operation");
        return obj;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // kotlin.coroutines.d
    public d y(d.c key) {
        k.f(key, "key");
        return this;
    }
}
