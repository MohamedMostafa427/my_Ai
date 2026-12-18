package o0;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f15922a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f15923b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f15924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f15925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f15926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f15927f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f15928b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f15929a;

        private a(boolean z10) {
            this.f15929a = z10;
        }

        @Override // o0.m.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = m.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f15929a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f15929a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f15929a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f15930a = new b();

        private b() {
        }

        @Override // o0.m.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = m.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class d implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f15931a;

        d(c cVar) {
            this.f15931a = cVar;
        }

        private boolean b(CharSequence charSequence, int i10, int i11) {
            int iA = this.f15931a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // o0.l
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f15931a == null ? a() : b(charSequence, i10, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f15932b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f15932b = z10;
        }

        @Override // o0.m.d
        protected boolean a() {
            return this.f15932b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f15933b = new f();

        f() {
            super(null);
        }

        @Override // o0.m.d
        protected boolean a() {
            return n.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f15930a;
        f15924c = new e(bVar, false);
        f15925d = new e(bVar, true);
        f15926e = new e(a.f15928b, false);
        f15927f = f.f15933b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
