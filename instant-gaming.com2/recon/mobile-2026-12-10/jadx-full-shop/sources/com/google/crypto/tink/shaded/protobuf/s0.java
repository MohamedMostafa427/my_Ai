package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class s0 extends c implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s0 f11820h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11821c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11822e;

    static {
        s0 s0Var = new s0(new Object[0], 0);
        f11820h = s0Var;
        s0Var.b();
    }

    private s0(Object[] objArr, int i10) {
        this.f11821c = objArr;
        this.f11822e = i10;
    }

    private static Object[] e(int i10) {
        return new Object[i10];
    }

    public static s0 f() {
        return f11820h;
    }

    private void g(int i10) {
        if (i10 < 0 || i10 >= this.f11822e) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f11822e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        c();
        int i10 = this.f11822e;
        Object[] objArr = this.f11821c;
        if (i10 == objArr.length) {
            this.f11821c = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f11821c;
        int i11 = this.f11822e;
        this.f11822e = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        g(i10);
        return this.f11821c[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s0 a(int i10) {
        if (i10 >= this.f11822e) {
            return new s0(Arrays.copyOf(this.f11821c, i10), this.f11822e);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        c();
        g(i10);
        Object[] objArr = this.f11821c;
        Object obj = objArr[i10];
        int i11 = this.f11822e;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f11822e--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        c();
        g(i10);
        Object[] objArr = this.f11821c;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11822e;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        c();
        if (i10 >= 0 && i10 <= (i11 = this.f11822e)) {
            Object[] objArr = this.f11821c;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrE = e(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f11821c, 0, objArrE, 0, i10);
                System.arraycopy(this.f11821c, i10, objArrE, i10 + 1, this.f11822e - i10);
                this.f11821c = objArrE;
            }
            this.f11821c[i10] = obj;
            this.f11822e++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(h(i10));
    }
}
