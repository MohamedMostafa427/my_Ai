package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class f extends c implements v.a, RandomAccess, t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f f12660h = new f(new boolean[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f12661c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12662e;

    private f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f12661c = zArr;
        this.f12662e = i10;
    }

    private void g(int i10, boolean z10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f12662e)) {
            throw new IndexOutOfBoundsException(p(i10));
        }
        boolean[] zArr = this.f12661c;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f12661c, i10, zArr2, i10 + 1, this.f12662e - i10);
            this.f12661c = zArr2;
        }
        this.f12661c[i10] = z10;
        this.f12662e++;
        ((AbstractList) this).modCount++;
    }

    public static f i() {
        return f12660h;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f12662e) {
            throw new IndexOutOfBoundsException(p(i10));
        }
    }

    private String p(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12662e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        c();
        v.a(collection);
        if (!(collection instanceof f)) {
            return super.addAll(collection);
        }
        f fVar = (f) collection;
        int i10 = fVar.f12662e;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f12662e;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f12661c;
        if (i12 > zArr.length) {
            this.f12661c = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(fVar.f12661c, 0, this.f12661c, this.f12662e, fVar.f12662e);
        this.f12662e = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Boolean bool) {
        g(i10, bool.booleanValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (this.f12662e != fVar.f12662e) {
            return false;
        }
        boolean[] zArr = fVar.f12661c;
        for (int i10 = 0; i10 < this.f12662e; i10++) {
            if (this.f12661c[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        h(bool.booleanValue());
        return true;
    }

    public void h(boolean z10) {
        c();
        int i10 = this.f12662e;
        boolean[] zArr = this.f12661c;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f12661c = zArr2;
        }
        boolean[] zArr3 = this.f12661c;
        int i11 = this.f12662e;
        this.f12662e = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f12662e; i10++) {
            iC = (iC * 31) + v.c(this.f12661c[i10]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f12661c[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i10) {
        return Boolean.valueOf(m(i10));
    }

    public boolean m(int i10) {
        j(i10);
        return this.f12661c[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i10) {
        c();
        j(i10);
        boolean[] zArr = this.f12661c;
        boolean z10 = zArr[i10];
        int i11 = this.f12662e;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f12662e--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(s(i10, bool.booleanValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f12661c;
        System.arraycopy(zArr, i11, zArr, i10, this.f12662e - i11);
        this.f12662e -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public boolean s(int i10, boolean z10) {
        c();
        j(i10);
        boolean[] zArr = this.f12661c;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12662e;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    public v.a a(int i10) {
        if (i10 >= this.f12662e) {
            return new f(Arrays.copyOf(this.f12661c, i10), this.f12662e, true);
        }
        throw new IllegalArgumentException();
    }
}
