package androidx.work;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f6009a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile t f6010b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f6011c = 20;

    public t(int i10) {
    }

    public static t e() {
        t tVar;
        synchronized (f6009a) {
            try {
                if (f6010b == null) {
                    f6010b = new a(3);
                }
                tVar = f6010b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    public static void h(t tVar) {
        synchronized (f6009a) {
            try {
                if (f6010b == null) {
                    f6010b = tVar;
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
        int i10 = f6011c;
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f6012d;

        public a(int i10) {
            super(i10);
            this.f6012d = i10;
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
