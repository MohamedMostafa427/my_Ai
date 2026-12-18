package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends c implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final m0 f3251h = new m0(new Object[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f3252c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3253e;

    private m0(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f3252c = objArr;
        this.f3253e = i10;
    }

    private static Object[] e(int i10) {
        return new Object[i10];
    }

    public static m0 f() {
        return f3251h;
    }

    private void g(int i10) {
        if (i10 < 0 || i10 >= this.f3253e) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f3253e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        c();
        int i10 = this.f3253e;
        Object[] objArr = this.f3252c;
        if (i10 == objArr.length) {
            this.f3252c = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f3252c;
        int i11 = this.f3253e;
        this.f3253e = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        g(i10);
        return this.f3252c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.q.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public m0 a(int i10) {
        if (i10 >= this.f3253e) {
            return new m0(Arrays.copyOf(this.f3252c, i10), this.f3253e, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        c();
        g(i10);
        Object[] objArr = this.f3252c;
        Object obj = objArr[i10];
        int i11 = this.f3253e;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f3253e--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        c();
        g(i10);
        Object[] objArr = this.f3252c;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3253e;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        c();
        if (i10 >= 0 && i10 <= (i11 = this.f3253e)) {
            Object[] objArr = this.f3252c;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrE = e(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f3252c, 0, objArrE, 0, i10);
                System.arraycopy(this.f3252c, i10, objArrE, i10 + 1, this.f3253e - i10);
                this.f3252c = objArrE;
            }
            this.f3252c[i10] = obj;
            this.f3253e++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(h(i10));
    }
}
