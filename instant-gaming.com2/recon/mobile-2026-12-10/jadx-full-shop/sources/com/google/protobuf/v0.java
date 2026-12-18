package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class v0 extends c implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final v0 f12805h = new v0(new Object[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f12806c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12807e;

    private v0(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f12806c = objArr;
        this.f12807e = i10;
    }

    private static Object[] e(int i10) {
        return new Object[i10];
    }

    public static v0 f() {
        return f12805h;
    }

    private void g(int i10) {
        if (i10 < 0 || i10 >= this.f12807e) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12807e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        c();
        int i10 = this.f12807e;
        Object[] objArr = this.f12806c;
        if (i10 == objArr.length) {
            this.f12806c = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f12806c;
        int i11 = this.f12807e;
        this.f12807e = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        g(i10);
        return this.f12806c[i10];
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public v0 a(int i10) {
        if (i10 >= this.f12807e) {
            return new v0(Arrays.copyOf(this.f12806c, i10), this.f12807e, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        c();
        g(i10);
        Object[] objArr = this.f12806c;
        Object obj = objArr[i10];
        int i11 = this.f12807e;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f12807e--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        c();
        g(i10);
        Object[] objArr = this.f12806c;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12807e;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        c();
        if (i10 >= 0 && i10 <= (i11 = this.f12807e)) {
            Object[] objArr = this.f12806c;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrE = e(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f12806c, 0, objArrE, 0, i10);
                System.arraycopy(this.f12806c, i10, objArrE, i10 + 1, this.f12807e - i10);
                this.f12806c = objArrE;
            }
            this.f12806c[i10] = obj;
            this.f12807e++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(h(i10));
    }
}
