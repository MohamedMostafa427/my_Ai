package x8;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 implements n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18566a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadLocal f18567c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.coroutines.d.c f18568e;

    public i0(Object obj, ThreadLocal threadLocal) {
        this.f18566a = obj;
        this.f18567c = threadLocal;
        this.f18568e = new j0(threadLocal);
    }

    @Override // kotlinx.coroutines.n2
    public void V(kotlin.coroutines.d dVar, Object obj) {
        this.f18567c.set(obj);
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        if (!kotlin.jvm.internal.j.a(getKey(), cVar)) {
            return null;
        }
        kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return n2.a.b(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public kotlin.coroutines.d.c getKey() {
        return this.f18568e;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, m8.p pVar) {
        return n2.a.a(this, obj, pVar);
    }

    @Override // kotlinx.coroutines.n2
    public Object s0(kotlin.coroutines.d dVar) {
        Object obj = this.f18567c.get();
        this.f18567c.set(this.f18566a);
        return obj;
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f18566a + ", threadLocal = " + this.f18567c + ')';
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return kotlin.jvm.internal.j.a(getKey(), cVar) ? EmptyCoroutineContext.f14994a : this;
    }
}
