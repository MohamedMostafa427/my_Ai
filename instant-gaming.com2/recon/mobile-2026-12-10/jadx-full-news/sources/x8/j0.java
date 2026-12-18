package x8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements kotlin.coroutines.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f18553a;

    public j0(ThreadLocal threadLocal) {
        this.f18553a = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && kotlin.jvm.internal.k.a(this.f18553a, ((j0) obj).f18553a);
    }

    public int hashCode() {
        return this.f18553a.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f18553a + ')';
    }
}
