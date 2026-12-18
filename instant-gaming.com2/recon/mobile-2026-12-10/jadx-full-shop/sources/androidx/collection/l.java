package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class l implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f1379a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long[] f1380c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object[] f1381e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ int f1382h;

    public l() {
        this(0, 1, null);
    }

    public void d() {
        int i10 = this.f1382h;
        Object[] objArr = this.f1381e;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f1382h = 0;
        this.f1379a = false;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.j.d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        l lVar = (l) objClone;
        lVar.f1380c = (long[]) this.f1380c.clone();
        lVar.f1381e = (Object[]) this.f1381e.clone();
        return lVar;
    }

    public Object f(long j10) {
        int iB = u.a.b(this.f1380c, this.f1382h, j10);
        if (iB < 0 || this.f1381e[iB] == m.f1383a) {
            return null;
        }
        return this.f1381e[iB];
    }

    public int g(long j10) {
        if (this.f1379a) {
            int i10 = this.f1382h;
            long[] jArr = this.f1380c;
            Object[] objArr = this.f1381e;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != m.f1383a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f1379a = false;
            this.f1382h = i11;
        }
        return u.a.b(this.f1380c, this.f1382h, j10);
    }

    public long h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f1382h)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f1379a) {
            long[] jArr = this.f1380c;
            Object[] objArr = this.f1381e;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != m.f1383a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f1379a = false;
            this.f1382h = i12;
        }
        return this.f1380c[i10];
    }

    public void i(long j10, Object obj) {
        int iB = u.a.b(this.f1380c, this.f1382h, j10);
        if (iB >= 0) {
            this.f1381e[iB] = obj;
            return;
        }
        int i10 = ~iB;
        if (i10 < this.f1382h && this.f1381e[i10] == m.f1383a) {
            this.f1380c[i10] = j10;
            this.f1381e[i10] = obj;
            return;
        }
        if (this.f1379a) {
            int i11 = this.f1382h;
            long[] jArr = this.f1380c;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f1381e;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != m.f1383a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f1379a = false;
                this.f1382h = i12;
                i10 = ~u.a.b(this.f1380c, i12, j10);
            }
        }
        int i14 = this.f1382h;
        if (i14 >= this.f1380c.length) {
            int iF = u.a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f1380c, iF);
            kotlin.jvm.internal.j.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f1380c = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1381e, iF);
            kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1381e = objArrCopyOf;
        }
        int i15 = this.f1382h;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f1380c;
            int i16 = i10 + 1;
            kotlin.collections.e.i(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f1381e;
            kotlin.collections.e.j(objArr2, objArr2, i16, i10, this.f1382h);
        }
        this.f1380c[i10] = j10;
        this.f1381e[i10] = obj;
        this.f1382h++;
    }

    public void j(long j10) {
        int iB = u.a.b(this.f1380c, this.f1382h, j10);
        if (iB < 0 || this.f1381e[iB] == m.f1383a) {
            return;
        }
        this.f1381e[iB] = m.f1383a;
        this.f1379a = true;
    }

    public void k(int i10) {
        if (this.f1381e[i10] != m.f1383a) {
            this.f1381e[i10] = m.f1383a;
            this.f1379a = true;
        }
    }

    public int l() {
        if (this.f1379a) {
            int i10 = this.f1382h;
            long[] jArr = this.f1380c;
            Object[] objArr = this.f1381e;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != m.f1383a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f1379a = false;
            this.f1382h = i11;
        }
        return this.f1382h;
    }

    public Object m(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f1382h)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f1379a) {
            long[] jArr = this.f1380c;
            Object[] objArr = this.f1381e;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != m.f1383a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f1379a = false;
            this.f1382h = i12;
        }
        return this.f1381e[i10];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1382h * 28);
        sb.append('{');
        int i10 = this.f1382h;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            sb.append(h(i11));
            sb.append('=');
            Object objM = m(i11);
            if (objM != sb) {
                sb.append(objM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public l(int i10) {
        if (i10 == 0) {
            this.f1380c = u.a.f17594b;
            this.f1381e = u.a.f17595c;
        } else {
            int iF = u.a.f(i10);
            this.f1380c = new long[iF];
            this.f1381e = new Object[iF];
        }
    }

    public /* synthetic */ l(int i10, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
