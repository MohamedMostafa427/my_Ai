package androidx.collection;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f1398a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f1399c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1400e;

    public t() {
        this(0, 1, null);
    }

    private final int c(Object obj, int i10) {
        int i11 = this.f1400e;
        if (i11 == 0) {
            return -1;
        }
        int iA = u.a.a(this.f1398a, i11, i10);
        if (iA < 0 || kotlin.jvm.internal.k.a(obj, this.f1399c[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f1398a[i12] == i10) {
            if (kotlin.jvm.internal.k.a(obj, this.f1399c[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f1398a[i13] == i10; i13--) {
            if (kotlin.jvm.internal.k.a(obj, this.f1399c[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    private final int f() {
        int i10 = this.f1400e;
        if (i10 == 0) {
            return -1;
        }
        int iA = u.a.a(this.f1398a, i10, 0);
        if (iA < 0 || this.f1399c[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f1398a[i11] == 0) {
            if (this.f1399c[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f1398a[i12] == 0; i12--) {
            if (this.f1399c[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int a(Object obj) {
        int i10 = this.f1400e * 2;
        Object[] objArr = this.f1399c;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (kotlin.jvm.internal.k.a(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public void b(int i10) {
        int i11 = this.f1400e;
        int[] iArr = this.f1398a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            kotlin.jvm.internal.k.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f1398a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1399c, i10 * 2);
            kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1399c = objArrCopyOf;
        }
        if (this.f1400e != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f1400e > 0) {
            this.f1398a = u.a.f17578a;
            this.f1399c = u.a.f17580c;
            this.f1400e = 0;
        }
        if (this.f1400e > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public int d(Object obj) {
        return obj == null ? f() : c(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof t) {
                if (size() != ((t) obj).size()) {
                    return false;
                }
                t tVar = (t) obj;
                int i10 = this.f1400e;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objG = g(i11);
                    Object objK = k(i11);
                    Object obj2 = tVar.get(objG);
                    if (objK == null) {
                        if (obj2 != null || !tVar.containsKey(objG)) {
                            return false;
                        }
                    } else if (!kotlin.jvm.internal.k.a(objK, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f1400e;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objG2 = g(i13);
                Object objK2 = k(i13);
                Object obj3 = ((Map) obj).get(objG2);
                if (objK2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objG2)) {
                        return false;
                    }
                } else if (!kotlin.jvm.internal.k.a(objK2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object g(int i10) {
        if (i10 >= 0 && i10 < this.f1400e) {
            return this.f1399c[i10 << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f1399c[(iD << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f1399c[(iD << 1) + 1] : obj2;
    }

    public void h(t map) {
        kotlin.jvm.internal.k.f(map, "map");
        int i10 = map.f1400e;
        b(this.f1400e + i10);
        if (this.f1400e != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.g(i11), map.k(i11));
            }
        } else if (i10 > 0) {
            kotlin.collections.e.h(map.f1398a, this.f1398a, 0, 0, i10);
            kotlin.collections.e.j(map.f1399c, this.f1399c, 0, 0, i10 << 1);
            this.f1400e = i10;
        }
    }

    public int hashCode() {
        int[] iArr = this.f1398a;
        Object[] objArr = this.f1399c;
        int i10 = this.f1400e;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public Object i(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f1400e)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        Object[] objArr = this.f1399c;
        int i12 = i10 << 1;
        Object obj = objArr[i12 + 1];
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i13 = i11 - 1;
        int[] iArr = this.f1398a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                kotlin.collections.e.h(iArr, iArr, i10, i14, i11);
                Object[] objArr2 = this.f1399c;
                kotlin.collections.e.j(objArr2, objArr2, i12, i14 << 1, i11 << 1);
            }
            Object[] objArr3 = this.f1399c;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i11 > 8 ? i11 + (i11 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            kotlin.jvm.internal.k.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f1398a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1399c, i16 << 1);
            kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1399c = objArrCopyOf;
            if (i11 != this.f1400e) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                kotlin.collections.e.h(iArr, this.f1398a, 0, 0, i10);
                kotlin.collections.e.j(objArr, this.f1399c, 0, 0, i12);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                kotlin.collections.e.h(iArr, this.f1398a, i10, i17, i11);
                kotlin.collections.e.j(objArr, this.f1399c, i12, i17 << 1, i11 << 1);
            }
        }
        if (i11 != this.f1400e) {
            throw new ConcurrentModificationException();
        }
        this.f1400e = i13;
        return obj;
    }

    public boolean isEmpty() {
        return this.f1400e <= 0;
    }

    public Object j(int i10, Object obj) {
        if (i10 < 0 || i10 >= this.f1400e) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f1399c;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public Object k(int i10) {
        if (i10 >= 0 && i10 < this.f1400e) {
            return this.f1399c[(i10 << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.f1400e;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(obj, iHashCode) : f();
        if (iC >= 0) {
            int i11 = (iC << 1) + 1;
            Object[] objArr = this.f1399c;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iC;
        int[] iArr = this.f1398a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            kotlin.jvm.internal.k.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f1398a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1399c, i13 << 1);
            kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f1399c = objArrCopyOf;
            if (i10 != this.f1400e) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f1398a;
            int i14 = i12 + 1;
            kotlin.collections.e.h(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f1399c;
            kotlin.collections.e.j(objArr2, objArr2, i14 << 1, i12 << 1, this.f1400e << 1);
        }
        int i15 = this.f1400e;
        if (i10 == i15) {
            int[] iArr3 = this.f1398a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f1399c;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f1400e = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return j(iD, obj2);
        }
        return null;
    }

    public int size() {
        return this.f1400e;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1400e * 28);
        sb.append('{');
        int i10 = this.f1400e;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            Object objG = g(i11);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objK = k(i11);
            if (objK != sb) {
                sb.append(objK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public t(int i10) {
        this.f1398a = i10 == 0 ? u.a.f17578a : new int[i10];
        this.f1399c = i10 == 0 ? u.a.f17580c : new Object[i10 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !kotlin.jvm.internal.k.a(obj2, k(iD))) {
            return false;
        }
        i(iD);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !kotlin.jvm.internal.k.a(obj2, k(iD))) {
            return false;
        }
        j(iD, obj3);
        return true;
    }

    public /* synthetic */ t(int i10, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public t(t tVar) {
        this(0, 1, null);
        if (tVar != null) {
            h(tVar);
        }
    }
}
