package j9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.collections.d f14209a = new kotlin.collections.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14210b;

    protected final void a(char[] array) {
        kotlin.jvm.internal.j.f(array, "array");
        synchronized (this) {
            try {
                if (this.f14210b + array.length < c.f14207a) {
                    this.f14210b += array.length;
                    this.f14209a.addLast(array);
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f14209a.t();
            if (cArr != null) {
                this.f14210b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
