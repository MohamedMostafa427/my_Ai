package kotlin.collections;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends a8.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f14986h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object[] f14987i = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14988a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f14989c = f14987i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14990e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    private final void g(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f14989c.length;
        while (i10 < length && it.hasNext()) {
            this.f14989c[i10] = it.next();
            i10++;
        }
        int i11 = this.f14988a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f14989c[i12] = it.next();
        }
        this.f14990e = size() + collection.size();
    }

    private final void h(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f14989c;
        h.j(objArr2, objArr, 0, this.f14988a, objArr2.length);
        Object[] objArr3 = this.f14989c;
        int length = objArr3.length;
        int i11 = this.f14988a;
        h.j(objArr3, objArr, length - i11, 0, i11);
        this.f14988a = 0;
        this.f14989c = objArr;
    }

    private final int i(int i10) {
        return i10 == 0 ? i.G(this.f14989c) : i10 - 1;
    }

    private final void j(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f14989c;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f14987i) {
            this.f14989c = new Object[r8.g.b(i10, 10)];
        } else {
            h(b.f14951a.e(objArr.length, i10));
        }
    }

    private final int l(int i10) {
        if (i10 == i.G(this.f14989c)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int m(int i10) {
        return i10 < 0 ? i10 + this.f14989c.length : i10;
    }

    private final void p(int i10, int i11) {
        if (i10 < i11) {
            h.r(this.f14989c, null, i10, i11);
            return;
        }
        Object[] objArr = this.f14989c;
        h.r(objArr, null, i10, objArr.length);
        h.r(this.f14989c, null, 0, i11);
    }

    private final int q(int i10) {
        Object[] objArr = this.f14989c;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    private final void r() {
        ((AbstractList) this).modCount++;
    }

    private final void u(int i10, int i11) {
        int iQ = q(this.f14988a + (i10 - 1));
        int iQ2 = q(this.f14988a + (i11 - 1));
        while (i10 > 0) {
            int i12 = iQ + 1;
            int iMin = Math.min(i10, Math.min(i12, iQ2 + 1));
            Object[] objArr = this.f14989c;
            int i13 = iQ2 - iMin;
            int i14 = iQ - iMin;
            h.j(objArr, objArr, i13 + 1, i14 + 1, i12);
            iQ = m(i14);
            iQ2 = m(i13);
            i10 -= iMin;
        }
    }

    private final void v(int i10, int i11) {
        int iQ = q(this.f14988a + i11);
        int iQ2 = q(this.f14988a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f14989c;
            i11 = Math.min(size, Math.min(objArr.length - iQ, objArr.length - iQ2));
            Object[] objArr2 = this.f14989c;
            int i12 = iQ + i11;
            h.j(objArr2, objArr2, iQ2, iQ, i12);
            iQ = q(i12);
            iQ2 = q(iQ2 + i11);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        r();
        j(size() + elements.size());
        g(q(this.f14988a + size()), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        r();
        j(size() + 1);
        int i10 = i(this.f14988a);
        this.f14988a = i10;
        this.f14989c[i10] = obj;
        this.f14990e = size() + 1;
    }

    public final void addLast(Object obj) {
        r();
        j(size() + 1);
        this.f14989c[q(this.f14988a + size())] = obj;
        this.f14990e = size() + 1;
    }

    @Override // a8.d
    public int c() {
        return this.f14990e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            r();
            p(this.f14988a, q(this.f14988a + size()));
        }
        this.f14988a = 0;
        this.f14990e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // a8.d
    public Object f(int i10) {
        b.f14951a.b(i10, size());
        if (i10 == m.n(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        r();
        int iQ = q(this.f14988a + i10);
        Object obj = this.f14989c[iQ];
        if (i10 < (size() >> 1)) {
            int i11 = this.f14988a;
            if (iQ >= i11) {
                Object[] objArr = this.f14989c;
                h.j(objArr, objArr, i11 + 1, i11, iQ);
            } else {
                Object[] objArr2 = this.f14989c;
                h.j(objArr2, objArr2, 1, 0, iQ);
                Object[] objArr3 = this.f14989c;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f14988a;
                h.j(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f14989c;
            int i13 = this.f14988a;
            objArr4[i13] = null;
            this.f14988a = l(i13);
        } else {
            int iQ2 = q(this.f14988a + m.n(this));
            if (iQ <= iQ2) {
                Object[] objArr5 = this.f14989c;
                h.j(objArr5, objArr5, iQ, iQ + 1, iQ2 + 1);
            } else {
                Object[] objArr6 = this.f14989c;
                h.j(objArr6, objArr6, iQ, iQ + 1, objArr6.length);
                Object[] objArr7 = this.f14989c;
                objArr7[objArr7.length - 1] = objArr7[0];
                h.j(objArr7, objArr7, 0, 1, iQ2 + 1);
            }
            this.f14989c[iQ2] = null;
        }
        this.f14990e = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        b.f14951a.b(i10, size());
        return this.f14989c[q(this.f14988a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iQ = q(this.f14988a + size());
        int length = this.f14988a;
        if (length < iQ) {
            while (length < iQ) {
                if (kotlin.jvm.internal.j.a(obj, this.f14989c[length])) {
                    i10 = this.f14988a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iQ) {
            return -1;
        }
        int length2 = this.f14989c.length;
        while (length < length2) {
            if (kotlin.jvm.internal.j.a(obj, this.f14989c[length])) {
                i10 = this.f14988a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iQ; i11++) {
            if (kotlin.jvm.internal.j.a(obj, this.f14989c[i11])) {
                length = i11 + this.f14989c.length;
                i10 = this.f14988a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iG;
        int i10;
        int iQ = q(this.f14988a + size());
        int i11 = this.f14988a;
        if (i11 < iQ) {
            iG = iQ - 1;
            if (i11 <= iG) {
                while (!kotlin.jvm.internal.j.a(obj, this.f14989c[iG])) {
                    if (iG != i11) {
                        iG--;
                    }
                }
                i10 = this.f14988a;
                return iG - i10;
            }
            return -1;
        }
        if (i11 > iQ) {
            for (int i12 = iQ - 1; -1 < i12; i12--) {
                if (kotlin.jvm.internal.j.a(obj, this.f14989c[i12])) {
                    iG = i12 + this.f14989c.length;
                    i10 = this.f14988a;
                    return iG - i10;
                }
            }
            iG = i.G(this.f14989c);
            int i13 = this.f14988a;
            if (i13 <= iG) {
                while (!kotlin.jvm.internal.j.a(obj, this.f14989c[iG])) {
                    if (iG != i13) {
                        iG--;
                    }
                }
                i10 = this.f14988a;
                return iG - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        f(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iQ;
        kotlin.jvm.internal.j.f(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f14989c.length != 0) {
            int iQ2 = q(this.f14988a + size());
            int i10 = this.f14988a;
            if (i10 < iQ2) {
                iQ = i10;
                while (i10 < iQ2) {
                    Object obj = this.f14989c[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f14989c[iQ] = obj;
                        iQ++;
                    }
                    i10++;
                }
                h.r(this.f14989c, null, iQ, iQ2);
            } else {
                int length = this.f14989c.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f14989c;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f14989c[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iQ = q(i11);
                for (int i12 = 0; i12 < iQ2; i12++) {
                    Object[] objArr2 = this.f14989c;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f14989c[iQ] = obj3;
                        iQ = l(iQ);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                r();
                this.f14990e = m(iQ - this.f14988a);
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        r();
        Object[] objArr = this.f14989c;
        int i10 = this.f14988a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f14988a = l(i10);
        this.f14990e = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        r();
        int iQ = q(this.f14988a + m.n(this));
        Object[] objArr = this.f14989c;
        Object obj = objArr[iQ];
        objArr[iQ] = null;
        this.f14990e = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b.f14951a.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            f(i10);
            return;
        }
        r();
        if (i10 < size() - i11) {
            u(i10, i11);
            int iQ = q(this.f14988a + i12);
            p(this.f14988a, iQ);
            this.f14988a = iQ;
        } else {
            v(i10, i11);
            int iQ2 = q(this.f14988a + size());
            p(m(iQ2 - i12), iQ2);
        }
        this.f14990e = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iQ;
        kotlin.jvm.internal.j.f(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f14989c.length != 0) {
            int iQ2 = q(this.f14988a + size());
            int i10 = this.f14988a;
            if (i10 < iQ2) {
                iQ = i10;
                while (i10 < iQ2) {
                    Object obj = this.f14989c[i10];
                    if (elements.contains(obj)) {
                        this.f14989c[iQ] = obj;
                        iQ++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                h.r(this.f14989c, null, iQ, iQ2);
            } else {
                int length = this.f14989c.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f14989c;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f14989c[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iQ = q(i11);
                for (int i12 = 0; i12 < iQ2; i12++) {
                    Object[] objArr2 = this.f14989c;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f14989c[iQ] = obj3;
                        iQ = l(iQ);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                r();
                this.f14990e = m(iQ - this.f14988a);
            }
        }
        return z10;
    }

    public final Object s() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        b.f14951a.b(i10, size());
        int iQ = q(this.f14988a + i10);
        Object[] objArr = this.f14989c;
        Object obj2 = objArr[iQ];
        objArr[iQ] = obj;
        return obj2;
    }

    public final Object t() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.j.f(array, "array");
        if (array.length < size()) {
            array = f.a(array, size());
        }
        Object[] objArr = array;
        int iQ = q(this.f14988a + size());
        int i10 = this.f14988a;
        if (i10 < iQ) {
            h.n(this.f14989c, objArr, 0, i10, iQ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f14989c;
            h.j(objArr2, objArr, 0, this.f14988a, objArr2.length);
            Object[] objArr3 = this.f14989c;
            h.j(objArr3, objArr, objArr3.length - this.f14988a, 0, iQ);
        }
        return l.f(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        b.f14951a.c(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        r();
        j(size() + 1);
        int iQ = q(this.f14988a + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = i(iQ);
            int i12 = i(this.f14988a);
            int i13 = this.f14988a;
            if (i11 >= i13) {
                Object[] objArr = this.f14989c;
                objArr[i12] = objArr[i13];
                h.j(objArr, objArr, i13, i13 + 1, i11 + 1);
            } else {
                Object[] objArr2 = this.f14989c;
                h.j(objArr2, objArr2, i13 - 1, i13, objArr2.length);
                Object[] objArr3 = this.f14989c;
                objArr3[objArr3.length - 1] = objArr3[0];
                h.j(objArr3, objArr3, 0, 1, i11 + 1);
            }
            this.f14989c[i11] = obj;
            this.f14988a = i12;
        } else {
            int iQ2 = q(this.f14988a + size());
            if (iQ < iQ2) {
                Object[] objArr4 = this.f14989c;
                h.j(objArr4, objArr4, iQ + 1, iQ, iQ2);
            } else {
                Object[] objArr5 = this.f14989c;
                h.j(objArr5, objArr5, 1, 0, iQ2);
                Object[] objArr6 = this.f14989c;
                objArr6[0] = objArr6[objArr6.length - 1];
                h.j(objArr6, objArr6, iQ + 1, iQ, objArr6.length - 1);
            }
            this.f14989c[iQ] = obj;
        }
        this.f14990e = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        b.f14951a.c(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        r();
        j(size() + elements.size());
        int iQ = q(this.f14988a + size());
        int iQ2 = q(this.f14988a + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f14988a;
            int length = i11 - size;
            if (iQ2 < i11) {
                Object[] objArr = this.f14989c;
                h.j(objArr, objArr, length, i11, objArr.length);
                if (size >= iQ2) {
                    Object[] objArr2 = this.f14989c;
                    h.j(objArr2, objArr2, objArr2.length - size, 0, iQ2);
                } else {
                    Object[] objArr3 = this.f14989c;
                    h.j(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f14989c;
                    h.j(objArr4, objArr4, 0, size, iQ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f14989c;
                h.j(objArr5, objArr5, length, i11, iQ2);
            } else {
                Object[] objArr6 = this.f14989c;
                length += objArr6.length;
                int i12 = iQ2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    h.j(objArr6, objArr6, length, i11, iQ2);
                } else {
                    h.j(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f14989c;
                    h.j(objArr7, objArr7, 0, this.f14988a + length2, iQ2);
                }
            }
            this.f14988a = length;
            g(m(iQ2 - size), elements);
        } else {
            int i13 = iQ2 + size;
            if (iQ2 < iQ) {
                int i14 = size + iQ;
                Object[] objArr8 = this.f14989c;
                if (i14 <= objArr8.length) {
                    h.j(objArr8, objArr8, i13, iQ2, iQ);
                } else if (i13 >= objArr8.length) {
                    h.j(objArr8, objArr8, i13 - objArr8.length, iQ2, iQ);
                } else {
                    int length3 = iQ - (i14 - objArr8.length);
                    h.j(objArr8, objArr8, 0, length3, iQ);
                    Object[] objArr9 = this.f14989c;
                    h.j(objArr9, objArr9, i13, iQ2, length3);
                }
            } else {
                Object[] objArr10 = this.f14989c;
                h.j(objArr10, objArr10, size, 0, iQ);
                Object[] objArr11 = this.f14989c;
                if (i13 >= objArr11.length) {
                    h.j(objArr11, objArr11, i13 - objArr11.length, iQ2, objArr11.length);
                } else {
                    h.j(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f14989c;
                    h.j(objArr12, objArr12, i13, iQ2, objArr12.length - size);
                }
            }
            g(iQ2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
