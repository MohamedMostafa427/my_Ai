package j9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.collections.d f14192a = new kotlin.collections.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14193b;

    protected final void a(char[] array) {
        kotlin.jvm.internal.k.f(array, "array");
        synchronized (this) {
            try {
                if (this.f14193b + array.length < c.f14190a) {
                    this.f14193b += array.length;
                    this.f14192a.addLast(array);
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f14192a.t();
            if (cArr != null) {
                this.f14193b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
