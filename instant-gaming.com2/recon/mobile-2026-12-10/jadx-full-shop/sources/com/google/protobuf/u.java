package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class u extends c implements v.g, RandomAccess, t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final u f12791h = new u(new int[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f12792c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12793e;

    private u(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f12792c = iArr;
        this.f12793e = i10;
    }

    private void g(int i10, int i11) {
        int i12;
        c();
        if (i10 < 0 || i10 > (i12 = this.f12793e)) {
            throw new IndexOutOfBoundsException(l(i10));
        }
        int[] iArr = this.f12792c;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f12792c, i10, iArr2, i10 + 1, this.f12793e - i10);
            this.f12792c = iArr2;
        }
        this.f12792c[i10] = i11;
        this.f12793e++;
        ((AbstractList) this).modCount++;
    }

    public static u h() {
        return f12791h;
    }

    private void i(int i10) {
        if (i10 < 0 || i10 >= this.f12793e) {
            throw new IndexOutOfBoundsException(l(i10));
        }
    }

    private String l(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12793e;
    }

    @Override // com.google.protobuf.v.g
    public void F(int i10) {
        c();
        int i11 = this.f12793e;
        int[] iArr = this.f12792c;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f12792c = iArr2;
        }
        int[] iArr3 = this.f12792c;
        int i12 = this.f12793e;
        this.f12793e = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        c();
        v.a(collection);
        if (!(collection instanceof u)) {
            return super.addAll(collection);
        }
        u uVar = (u) collection;
        int i10 = uVar.f12793e;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f12793e;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f12792c;
        if (i12 > iArr.length) {
            this.f12792c = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(uVar.f12792c, 0, this.f12792c, this.f12793e, uVar.f12793e);
        this.f12793e = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        g(i10, num.intValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return super.equals(obj);
        }
        u uVar = (u) obj;
        if (this.f12793e != uVar.f12793e) {
            return false;
        }
        int[] iArr = uVar.f12792c;
        for (int i10 = 0; i10 < this.f12793e; i10++) {
            if (this.f12792c[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        F(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.v.g
    public int getInt(int i10) {
        i(i10);
        return this.f12792c[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f12793e; i11++) {
            i10 = (i10 * 31) + this.f12792c[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f12792c[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        c();
        i(i10);
        int[] iArr = this.f12792c;
        int i11 = iArr[i10];
        int i12 = this.f12793e;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f12793e--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(z(i10, num.intValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f12792c;
        System.arraycopy(iArr, i11, iArr, i10, this.f12793e - i11);
        this.f12793e -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12793e;
    }

    @Override // com.google.protobuf.v.g
    public int z(int i10, int i11) {
        c();
        i(i10);
        int[] iArr = this.f12792c;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    public v.g a(int i10) {
        if (i10 >= this.f12793e) {
            return new u(Arrays.copyOf(this.f12792c, i10), this.f12793e, true);
        }
        throw new IllegalArgumentException();
    }
}
