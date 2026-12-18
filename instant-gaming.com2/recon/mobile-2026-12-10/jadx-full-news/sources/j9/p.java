package j9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f14206a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f14207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14208c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14209a = new a();

        private a() {
        }
    }

    public p() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f14207b = iArr;
        this.f14208c = -1;
    }

    private final void e() {
        int i10 = this.f14208c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f14206a, i10);
        kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(...)");
        this.f14206a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f14207b, i10);
        kotlin.jvm.internal.k.e(iArrCopyOf, "copyOf(...)");
        this.f14207b = iArrCopyOf;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i10 = this.f14208c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f14206a[i11];
            if (obj instanceof f9.d) {
                f9.d dVar = (f9.d) obj;
                if (!kotlin.jvm.internal.k.a(dVar.e(), f9.g.b.f13409a)) {
                    int i12 = this.f14207b[i11];
                    if (i12 >= 0) {
                        sb.append(".");
                        sb.append(dVar.g(i12));
                    }
                } else if (this.f14207b[i11] != -1) {
                    sb.append("[");
                    sb.append(this.f14207b[i11]);
                    sb.append("]");
                }
            } else if (obj != a.f14209a) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "toString(...)");
        return string;
    }

    public final void b() {
        int i10 = this.f14208c;
        int[] iArr = this.f14207b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f14208c = i10 - 1;
        }
        int i11 = this.f14208c;
        if (i11 != -1) {
            this.f14208c = i11 - 1;
        }
    }

    public final void c(f9.d sd) {
        kotlin.jvm.internal.k.f(sd, "sd");
        int i10 = this.f14208c + 1;
        this.f14208c = i10;
        if (i10 == this.f14206a.length) {
            e();
        }
        this.f14206a[i10] = sd;
    }

    public final void d() {
        int[] iArr = this.f14207b;
        int i10 = this.f14208c;
        if (iArr[i10] == -2) {
            this.f14206a[i10] = a.f14209a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f14207b;
        int i10 = this.f14208c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f14208c = i11;
            if (i11 == this.f14206a.length) {
                e();
            }
        }
        Object[] objArr = this.f14206a;
        int i12 = this.f14208c;
        objArr[i12] = obj;
        this.f14207b[i12] = -2;
    }

    public final void g(int i10) {
        this.f14207b[this.f14208c] = i10;
    }

    public String toString() {
        return a();
    }
}
