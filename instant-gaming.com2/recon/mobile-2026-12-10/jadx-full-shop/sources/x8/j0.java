package x8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements kotlin.coroutines.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f18569a;

    public j0(ThreadLocal threadLocal) {
        this.f18569a = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && kotlin.jvm.internal.j.a(this.f18569a, ((j0) obj).f18569a);
    }

    public int hashCode() {
        return this.f18569a.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f18569a + ')';
    }
}
