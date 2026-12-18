package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class u implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f1396a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int[] f1397c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object[] f1398e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ int f1399h;

    public u() {
        this(0, 1, null);
    }

    public void d(int i10, Object obj) {
        int i11 = this.f1399h;
        if (i11 != 0 && i10 <= this.f1397c[i11 - 1]) {
            j(i10, obj);
            return;
        }
        if (this.f1396a && i11 >= this.f1397c.length) {
            v.d(this);
        }
        int i12 = this.f1399h;
        if (i12 >= this.f1397c.length) {
            int iE = u.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f1397c, iE);
            kotlin.jvm.internal.j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f1397c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1398e, iE);
            kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1398e = objArrCopyOf;
        }
        this.f1397c[i12] = i10;
        this.f1398e[i12] = obj;
        this.f1399h = i12 + 1;
    }

    public void e() {
        int i10 = this.f1399h;
        Object[] objArr = this.f1398e;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f1399h = 0;
        this.f1396a = false;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public u clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.j.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        u uVar = (u) objClone;
        uVar.f1397c = (int[]) this.f1397c.clone();
        uVar.f1398e = (Object[]) this.f1398e.clone();
        return uVar;
    }

    public Object g(int i10) {
        return v.c(this, i10);
    }

    public int h(Object obj) {
        if (this.f1396a) {
            v.d(this);
        }
        int i10 = this.f1399h;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f1398e[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public int i(int i10) {
        if (this.f1396a) {
            v.d(this);
        }
        return this.f1397c[i10];
    }

    public void j(int i10, Object obj) {
        int iA = u.a.a(this.f1397c, this.f1399h, i10);
        if (iA >= 0) {
            this.f1398e[iA] = obj;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.f1399h && this.f1398e[i11] == v.f1400a) {
            this.f1397c[i11] = i10;
            this.f1398e[i11] = obj;
            return;
        }
        if (this.f1396a && this.f1399h >= this.f1397c.length) {
            v.d(this);
            i11 = ~u.a.a(this.f1397c, this.f1399h, i10);
        }
        int i12 = this.f1399h;
        if (i12 >= this.f1397c.length) {
            int iE = u.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f1397c, iE);
            kotlin.jvm.internal.j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f1397c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1398e, iE);
            kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1398e = objArrCopyOf;
        }
        int i13 = this.f1399h;
        if (i13 - i11 != 0) {
            int[] iArr = this.f1397c;
            int i14 = i11 + 1;
            kotlin.collections.e.h(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f1398e;
            kotlin.collections.e.j(objArr, objArr, i14, i11, this.f1399h);
        }
        this.f1397c[i11] = i10;
        this.f1398e[i11] = obj;
        this.f1399h++;
    }

    public int k() {
        if (this.f1396a) {
            v.d(this);
        }
        return this.f1399h;
    }

    public Object l(int i10) {
        if (this.f1396a) {
            v.d(this);
        }
        return this.f1398e[i10];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1399h * 28);
        sb.append('{');
        int i10 = this.f1399h;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            sb.append(i(i11));
            sb.append('=');
            Object objL = l(i11);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "buffer.toString()");
        return string;
    }

    public u(int i10) {
        if (i10 == 0) {
            this.f1397c = u.a.f17593a;
            this.f1398e = u.a.f17595c;
        } else {
            int iE = u.a.e(i10);
            this.f1397c = new int[iE];
            this.f1398e = new Object[iE];
        }
    }

    public /* synthetic */ u(int i10, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
