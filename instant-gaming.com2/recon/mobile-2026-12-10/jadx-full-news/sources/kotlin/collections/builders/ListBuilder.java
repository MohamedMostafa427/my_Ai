package kotlin.collections.builders;

import a8.d;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.e;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class ListBuilder<E> extends d implements List<E>, RandomAccess, Serializable, n8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f14941a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ListBuilder f14942c;
    private E[] backing;
    private boolean isReadOnly;
    private int length;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class BuilderSubList<E> extends d implements List<E>, RandomAccess, Serializable, n8.b {
        private E[] backing;
        private int length;
        private final int offset;
        private final BuilderSubList<E> parent;
        private final ListBuilder<E> root;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static final class a implements ListIterator, n8.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final BuilderSubList f14943a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f14944c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f14945e;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f14946h;

            public a(BuilderSubList list, int i10) {
                k.f(list, "list");
                this.f14943a = list;
                this.f14944c = i10;
                this.f14945e = -1;
                this.f14946h = ((AbstractList) list).modCount;
            }

            private final void b() {
                if (((AbstractList) this.f14943a.root).modCount != this.f14946h) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                b();
                BuilderSubList builderSubList = this.f14943a;
                int i10 = this.f14944c;
                this.f14944c = i10 + 1;
                builderSubList.add(i10, obj);
                this.f14945e = -1;
                this.f14946h = ((AbstractList) this.f14943a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f14944c < this.f14943a.length;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f14944c > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                b();
                if (this.f14944c >= this.f14943a.length) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f14944c;
                this.f14944c = i10 + 1;
                this.f14945e = i10;
                return this.f14943a.backing[this.f14943a.offset + this.f14945e];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f14944c;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                b();
                int i10 = this.f14944c;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f14944c = i11;
                this.f14945e = i11;
                return this.f14943a.backing[this.f14943a.offset + this.f14945e];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f14944c - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                b();
                int i10 = this.f14945e;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f14943a.f(i10);
                this.f14944c = this.f14945e;
                this.f14945e = -1;
                this.f14946h = ((AbstractList) this.f14943a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                b();
                int i10 = this.f14945e;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f14943a.set(i10, obj);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BuilderSubList(Object[] backing, int i10, int i11, BuilderSubList builderSubList, ListBuilder root) {
            k.f(backing, "backing");
            k.f(root, "root");
            this.backing = backing;
            this.offset = i10;
            this.length = i11;
            this.parent = builderSubList;
            this.root = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void m(int i10, Collection collection, int i11) {
            u();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.m(i10, collection, i11);
            } else {
                this.root.s(i10, collection, i11);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length += i11;
        }

        private final void p(int i10, Object obj) {
            u();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.p(i10, obj);
            } else {
                this.root.t(i10, obj);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length++;
        }

        private final void q() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void r() {
            if (t()) {
                throw new UnsupportedOperationException();
            }
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final boolean s(List list) {
            return b8.b.h(this.backing, this.offset, this.length, list);
        }

        private final boolean t() {
            return ((ListBuilder) this.root).isReadOnly;
        }

        private final void u() {
            ((AbstractList) this).modCount++;
        }

        private final Object v(int i10) {
            u();
            BuilderSubList<E> builderSubList = this.parent;
            Object objV = builderSubList != null ? builderSubList.v(i10) : this.root.C(i10);
            this.length--;
            return objV;
        }

        private final void w(int i10, int i11) {
            if (i11 > 0) {
                u();
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.w(i10, i11);
            } else {
                this.root.D(i10, i11);
            }
            this.length -= i11;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (t()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        private final int x(int i10, int i11, Collection collection, boolean z10) {
            BuilderSubList<E> builderSubList = this.parent;
            int iX = builderSubList != null ? builderSubList.x(i10, i11, collection, z10) : this.root.G(i10, i11, collection, z10);
            if (iX > 0) {
                u();
            }
            this.length -= iX;
            return iX;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            r();
            q();
            p(this.offset + this.length, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            k.f(elements, "elements");
            r();
            q();
            int size = elements.size();
            m(this.offset + this.length, elements, size);
            return size > 0;
        }

        @Override // a8.d
        public int c() {
            q();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            r();
            q();
            w(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            q();
            if (obj != this) {
                return (obj instanceof List) && s((List) obj);
            }
            return true;
        }

        @Override // a8.d
        public Object f(int i10) {
            r();
            q();
            kotlin.collections.b.f14934a.b(i10, this.length);
            return v(this.offset + i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            q();
            kotlin.collections.b.f14934a.b(i10, this.length);
            return this.backing[this.offset + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            q();
            return b8.b.i(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            q();
            for (int i10 = 0; i10 < this.length; i10++) {
                if (k.a(this.backing[this.offset + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            q();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            q();
            for (int i10 = this.length - 1; i10 >= 0; i10--) {
                if (k.a(this.backing[this.offset + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            r();
            q();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                f(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection elements) {
            k.f(elements, "elements");
            r();
            q();
            return x(this.offset, this.length, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection elements) {
            k.f(elements, "elements");
            r();
            q();
            return x(this.offset, this.length, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            r();
            q();
            kotlin.collections.b.f14934a.b(i10, this.length);
            Object[] objArr = this.backing;
            int i11 = this.offset;
            Object obj2 = objArr[i11 + i10];
            objArr[i11 + i10] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            kotlin.collections.b.f14934a.d(i10, i11, this.length);
            return new BuilderSubList(this.backing, this.offset + i10, i11 - i10, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] array) {
            k.f(array, "array");
            q();
            int length = array.length;
            int i10 = this.length;
            if (length >= i10) {
                E[] eArr = this.backing;
                int i11 = this.offset;
                e.j(eArr, array, 0, i11, i10 + i11);
                return kotlin.collections.k.f(this.length, array);
            }
            E[] eArr2 = this.backing;
            int i12 = this.offset;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(eArr2, i12, i10 + i12, array.getClass());
            k.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            q();
            return b8.b.j(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            q();
            kotlin.collections.b.f14934a.c(i10, this.length);
            return new a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            r();
            q();
            kotlin.collections.b.f14934a.c(i10, this.length);
            p(this.offset + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection elements) {
            k.f(elements, "elements");
            r();
            q();
            kotlin.collections.b.f14934a.c(i10, this.length);
            int size = elements.size();
            m(this.offset + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            q();
            E[] eArr = this.backing;
            int i10 = this.offset;
            return e.p(eArr, i10, this.length + i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements ListIterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListBuilder f14947a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14948c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14949e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14950h;

        public b(ListBuilder list, int i10) {
            k.f(list, "list");
            this.f14947a = list;
            this.f14948c = i10;
            this.f14949e = -1;
            this.f14950h = ((AbstractList) list).modCount;
        }

        private final void b() {
            if (((AbstractList) this.f14947a).modCount != this.f14950h) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            b();
            ListBuilder listBuilder = this.f14947a;
            int i10 = this.f14948c;
            this.f14948c = i10 + 1;
            listBuilder.add(i10, obj);
            this.f14949e = -1;
            this.f14950h = ((AbstractList) this.f14947a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f14948c < this.f14947a.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f14948c > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            b();
            if (this.f14948c >= this.f14947a.length) {
                throw new NoSuchElementException();
            }
            int i10 = this.f14948c;
            this.f14948c = i10 + 1;
            this.f14949e = i10;
            return this.f14947a.backing[this.f14949e];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f14948c;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            b();
            int i10 = this.f14948c;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f14948c = i11;
            this.f14949e = i11;
            return this.f14947a.backing[this.f14949e];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f14948c - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            int i10 = this.f14949e;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f14947a.f(i10);
            this.f14948c = this.f14949e;
            this.f14949e = -1;
            this.f14950h = ((AbstractList) this.f14947a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            b();
            int i10 = this.f14949e;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f14947a.set(i10, obj);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        f14942c = listBuilder;
    }

    public ListBuilder(int i10) {
        this.backing = (E[]) b8.b.d(i10);
    }

    private final void A(int i10, int i11) {
        y(i11);
        E[] eArr = this.backing;
        e.j(eArr, eArr, i10 + i11, i10, this.length);
        this.length += i11;
    }

    private final void B() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(int i10) {
        B();
        E[] eArr = this.backing;
        E e10 = eArr[i10];
        e.j(eArr, eArr, i10, i10 + 1, this.length);
        b8.b.f(this.backing, this.length - 1);
        this.length--;
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(int i10, int i11) {
        if (i11 > 0) {
            B();
        }
        E[] eArr = this.backing;
        e.j(eArr, eArr, i10, i10 + i11, this.length);
        E[] eArr2 = this.backing;
        int i12 = this.length;
        b8.b.g(eArr2, i12 - i11, i12);
        this.length -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int G(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.backing[i14]) == z10) {
                E[] eArr = this.backing;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.backing;
        e.j(eArr2, eArr2, i10 + i13, i11 + i10, this.length);
        E[] eArr3 = this.backing;
        int i16 = this.length;
        b8.b.g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            B();
        }
        this.length -= i15;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int i10, Collection collection, int i11) {
        B();
        A(i10, i11);
        Iterator<E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.backing[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int i10, Object obj) {
        B();
        A(i10, 1);
        ((E[]) this.backing)[i10] = obj;
    }

    private final void v() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean w(List list) {
        return b8.b.h(this.backing, 0, this.length, list);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    private final void x(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i10 > eArr.length) {
            this.backing = (E[]) b8.b.e(this.backing, kotlin.collections.b.f14934a.e(eArr.length, i10));
        }
    }

    private final void y(int i10) {
        x(this.length + i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        v();
        t(this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        k.f(elements, "elements");
        v();
        int size = elements.size();
        s(this.length, elements, size);
        return size > 0;
    }

    @Override // a8.d
    public int c() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        v();
        D(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && w((List) obj);
        }
        return true;
    }

    @Override // a8.d
    public Object f(int i10) {
        v();
        kotlin.collections.b.f14934a.b(i10, this.length);
        return C(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        kotlin.collections.b.f14934a.b(i10, this.length);
        return this.backing[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return b8.b.i(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.length; i10++) {
            if (k.a(this.backing[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.length - 1; i10 >= 0; i10--) {
            if (k.a(this.backing[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        v();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            f(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        k.f(elements, "elements");
        v();
        return G(0, this.length, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        k.f(elements, "elements");
        v();
        return G(0, this.length, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        v();
        kotlin.collections.b.f14934a.b(i10, this.length);
        Object[] objArr = this.backing;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        kotlin.collections.b.f14934a.d(i10, i11, this.length);
        return new BuilderSubList(this.backing, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        k.f(array, "array");
        int length = array.length;
        int i10 = this.length;
        if (length >= i10) {
            e.j(this.backing, array, 0, 0, i10);
            return kotlin.collections.k.f(this.length, array);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.backing, 0, i10, array.getClass());
        k.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return b8.b.j(this.backing, 0, this.length, this);
    }

    public final List u() {
        v();
        this.isReadOnly = true;
        return this.length > 0 ? this : f14942c;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        kotlin.collections.b.f14934a.c(i10, this.length);
        return new b(this, i10);
    }

    public /* synthetic */ ListBuilder(int i10, int i11, f fVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        v();
        kotlin.collections.b.f14934a.c(i10, this.length);
        t(i10, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        k.f(elements, "elements");
        v();
        kotlin.collections.b.f14934a.c(i10, this.length);
        int size = elements.size();
        s(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return e.p(this.backing, 0, this.length);
    }
}
