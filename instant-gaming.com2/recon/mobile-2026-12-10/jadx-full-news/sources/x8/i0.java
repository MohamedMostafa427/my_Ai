package x8;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 implements n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18550a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadLocal f18551c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.coroutines.d.c f18552e;

    public i0(Object obj, ThreadLocal threadLocal) {
        this.f18550a = obj;
        this.f18551c = threadLocal;
        this.f18552e = new j0(threadLocal);
    }

    @Override // kotlinx.coroutines.n2
    public void V(kotlin.coroutines.d dVar, Object obj) {
        this.f18551c.set(obj);
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        if (!kotlin.jvm.internal.k.a(getKey(), cVar)) {
            return null;
        }
        kotlin.jvm.internal.k.d(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return n2.a.b(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public kotlin.coroutines.d.c getKey() {
        return this.f18552e;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, m8.p pVar) {
        return n2.a.a(this, obj, pVar);
    }

    @Override // kotlinx.coroutines.n2
    public Object s0(kotlin.coroutines.d dVar) {
        Object obj = this.f18551c.get();
        this.f18551c.set(this.f18550a);
        return obj;
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f18550a + ", threadLocal = " + this.f18551c + ')';
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return kotlin.jvm.internal.k.a(getKey(), cVar) ? EmptyCoroutineContext.f14977a : this;
    }
}
