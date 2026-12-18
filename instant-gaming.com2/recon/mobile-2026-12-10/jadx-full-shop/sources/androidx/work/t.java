package androidx.work;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f6004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile t f6005b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f6006c = 20;

    public t(int i10) {
    }

    public static t e() {
        t tVar;
        synchronized (f6004a) {
            try {
                if (f6005b == null) {
                    f6005b = new a(3);
                }
                tVar = f6005b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    public static void h(t tVar) {
        synchronized (f6004a) {
            try {
                if (f6005b == null) {
                    f6005b = tVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i10 = f6006c;
        if (length >= i10) {
            sb.append(str.substring(0, i10));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f6007d;

        public a(int i10) {
            super(i10);
            this.f6007d = i10;
        }

        @Override // androidx.work.t
        public void a(String str, String str2) {
        }

        @Override // androidx.work.t
        public void c(String str, String str2) {
        }

        @Override // androidx.work.t
        public void f(String str, String str2) {
        }

        @Override // androidx.work.t
        public void j(String str, String str2) {
        }

        @Override // androidx.work.t
        public void k(String str, String str2) {
        }

        @Override // androidx.work.t
        public void b(String str, String str2, Throwable th) {
        }

        @Override // androidx.work.t
        public void d(String str, String str2, Throwable th) {
        }

        @Override // androidx.work.t
        public void g(String str, String str2, Throwable th) {
        }

        @Override // androidx.work.t
        public void l(String str, String str2, Throwable th) {
        }
    }
}
