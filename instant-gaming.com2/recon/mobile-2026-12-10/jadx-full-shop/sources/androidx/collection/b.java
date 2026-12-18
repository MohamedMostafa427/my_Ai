package androidx.collection;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, Set, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f1358a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f1359c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1360e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a extends k {
        public a() {
            super(b.this.i());
        }

        @Override // androidx.collection.k
        protected Object b(int i10) {
            return b.this.q(i10);
        }

        @Override // androidx.collection.k
        protected void c(int i10) {
            b.this.j(i10);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iC;
        int i11 = i();
        if (obj == null) {
            iC = d.d(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iC = d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i12 = ~iC;
        if (i11 >= g().length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            int[] iArrG = g();
            Object[] objArrF = f();
            d.a(this, i13);
            if (i11 != i()) {
                throw new ConcurrentModificationException();
            }
            if (!(g().length == 0)) {
                kotlin.collections.e.m(iArrG, g(), 0, 0, iArrG.length, 6, null);
                kotlin.collections.e.n(objArrF, f(), 0, 0, objArrF.length, 6, null);
            }
        }
        if (i12 < i11) {
            int i14 = i12 + 1;
            kotlin.collections.e.h(g(), g(), i14, i12, i11);
            kotlin.collections.e.j(f(), f(), i14, i12, i11);
        }
        if (i11 != i() || i12 >= g().length) {
            throw new ConcurrentModificationException();
        }
        g()[i12] = i10;
        f()[i12] = obj;
        p(i() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        c(i() + elements.size());
        Iterator it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void c(int i10) {
        int i11 = i();
        if (g().length < i10) {
            int[] iArrG = g();
            Object[] objArrF = f();
            d.a(this, i10);
            if (i() > 0) {
                kotlin.collections.e.m(iArrG, g(), 0, 0, i(), 6, null);
                kotlin.collections.e.n(objArrF, f(), 0, 0, i(), 6, null);
            }
        }
        if (i() != i11) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (i() != 0) {
            m(u.a.f17593a);
            l(u.a.f17595c);
            p(0);
        }
        if (i() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = i();
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(q(i11))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Object[] f() {
        return this.f1359c;
    }

    public final int[] g() {
        return this.f1358a;
    }

    public int h() {
        return this.f1360e;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrG = g();
        int i10 = i();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArrG[i12];
        }
        return i11;
    }

    public final int i() {
        return this.f1360e;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return i() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final Object j(int i10) {
        int i11;
        Object[] objArr;
        int i12 = i();
        Object obj = f()[i10];
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        if (g().length <= 8 || i() >= g().length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                kotlin.collections.e.h(g(), g(), i10, i14, i12);
                kotlin.collections.e.j(f(), f(), i10, i14, i12);
            }
            f()[i13] = null;
        } else {
            int i15 = i() > 8 ? i() + (i() >> 1) : 8;
            int[] iArrG = g();
            Object[] objArrF = f();
            d.a(this, i15);
            if (i10 > 0) {
                kotlin.collections.e.m(iArrG, g(), 0, 0, i10, 6, null);
                objArr = objArrF;
                kotlin.collections.e.n(objArr, f(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrF;
            }
            if (i11 < i13) {
                int i16 = i11 + 1;
                kotlin.collections.e.h(iArrG, g(), i11, i16, i12);
                kotlin.collections.e.j(objArr, f(), i11, i16, i12);
            }
        }
        if (i12 != i()) {
            throw new ConcurrentModificationException();
        }
        p(i13);
        return obj;
    }

    public final void l(Object[] objArr) {
        kotlin.jvm.internal.j.f(objArr, "<set-?>");
        this.f1359c = objArr;
    }

    public final void m(int[] iArr) {
        kotlin.jvm.internal.j.f(iArr, "<set-?>");
        this.f1358a = iArr;
    }

    public final void p(int i10) {
        this.f1360e = i10;
    }

    public final Object q(int i10) {
        return f()[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        j(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        boolean z10 = false;
        for (int i10 = i() - 1; -1 < i10; i10--) {
            if (!kotlin.collections.k.F(elements, f()[i10])) {
                j(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return h();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.e.p(this.f1359c, 0, this.f1360e);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i() * 14);
        sb.append('{');
        int i10 = i();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            Object objQ = q(i11);
            if (objQ != this) {
                sb.append(objQ);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public b(int i10) {
        this.f1358a = u.a.f17593a;
        this.f1359c = u.a.f17595c;
        if (i10 > 0) {
            d.a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.j.f(array, "array");
        Object[] result = c.a(array, this.f1360e);
        kotlin.collections.e.j(this.f1359c, result, 0, 0, this.f1360e);
        kotlin.jvm.internal.j.e(result, "result");
        return result;
    }

    public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
