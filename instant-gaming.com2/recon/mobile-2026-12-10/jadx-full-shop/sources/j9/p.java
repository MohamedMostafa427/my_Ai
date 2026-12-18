package j9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f14223a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f14224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14225c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14226a = new a();

        private a() {
        }
    }

    public p() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f14224b = iArr;
        this.f14225c = -1;
    }

    private final void e() {
        int i10 = this.f14225c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f14223a, i10);
        kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(...)");
        this.f14223a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f14224b, i10);
        kotlin.jvm.internal.j.e(iArrCopyOf, "copyOf(...)");
        this.f14224b = iArrCopyOf;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i10 = this.f14225c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f14223a[i11];
            if (obj instanceof f9.d) {
                f9.d dVar = (f9.d) obj;
                if (!kotlin.jvm.internal.j.a(dVar.e(), f9.g.b.f13426a)) {
                    int i12 = this.f14224b[i11];
                    if (i12 >= 0) {
                        sb.append(".");
                        sb.append(dVar.g(i12));
                    }
                } else if (this.f14224b[i11] != -1) {
                    sb.append("[");
                    sb.append(this.f14224b[i11]);
                    sb.append("]");
                }
            } else if (obj != a.f14226a) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "toString(...)");
        return string;
    }

    public final void b() {
        int i10 = this.f14225c;
        int[] iArr = this.f14224b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f14225c = i10 - 1;
        }
        int i11 = this.f14225c;
        if (i11 != -1) {
            this.f14225c = i11 - 1;
        }
    }

    public final void c(f9.d sd) {
        kotlin.jvm.internal.j.f(sd, "sd");
        int i10 = this.f14225c + 1;
        this.f14225c = i10;
        if (i10 == this.f14223a.length) {
            e();
        }
        this.f14223a[i10] = sd;
    }

    public final void d() {
        int[] iArr = this.f14224b;
        int i10 = this.f14225c;
        if (iArr[i10] == -2) {
            this.f14223a[i10] = a.f14226a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f14224b;
        int i10 = this.f14225c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f14225c = i11;
            if (i11 == this.f14223a.length) {
                e();
            }
        }
        Object[] objArr = this.f14223a;
        int i12 = this.f14225c;
        objArr[i12] = obj;
        this.f14224b[i12] = -2;
    }

    public final void g(int i10) {
        this.f14224b[this.f14225c] = i10;
    }

    public String toString() {
        return a();
    }
}
