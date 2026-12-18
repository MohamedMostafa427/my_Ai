package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class c0 extends c implements v.i, RandomAccess, t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c0 f12635h = new c0(new long[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f12636c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12637e;

    private c0(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f12636c = jArr;
        this.f12637e = i10;
    }

    private void g(int i10, long j10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f12637e)) {
            throw new IndexOutOfBoundsException(p(i10));
        }
        long[] jArr = this.f12636c;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f12636c, i10, jArr2, i10 + 1, this.f12637e - i10);
            this.f12636c = jArr2;
        }
        this.f12636c[i10] = j10;
        this.f12637e++;
        ((AbstractList) this).modCount++;
    }

    public static c0 i() {
        return f12635h;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f12637e) {
            throw new IndexOutOfBoundsException(p(i10));
        }
    }

    private String p(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12637e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        c();
        v.a(collection);
        if (!(collection instanceof c0)) {
            return super.addAll(collection);
        }
        c0 c0Var = (c0) collection;
        int i10 = c0Var.f12637e;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f12637e;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f12636c;
        if (i12 > jArr.length) {
            this.f12636c = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c0Var.f12636c, 0, this.f12636c, this.f12637e, c0Var.f12637e);
        this.f12637e = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        g(i10, l10.longValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return super.equals(obj);
        }
        c0 c0Var = (c0) obj;
        if (this.f12637e != c0Var.f12637e) {
            return false;
        }
        long[] jArr = c0Var.f12636c;
        for (int i10 = 0; i10 < this.f12637e; i10++) {
            if (this.f12636c[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l10) {
        h(l10.longValue());
        return true;
    }

    public void h(long j10) {
        c();
        int i10 = this.f12637e;
        long[] jArr = this.f12636c;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f12636c = jArr2;
        }
        long[] jArr3 = this.f12636c;
        int i11 = this.f12637e;
        this.f12637e = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i10 = 0; i10 < this.f12637e; i10++) {
            iF = (iF * 31) + v.f(this.f12636c[i10]);
        }
        return iF;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f12636c[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(m(i10));
    }

    public long m(int i10) {
        j(i10);
        return this.f12636c[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        c();
        j(i10);
        long[] jArr = this.f12636c;
        long j10 = jArr[i10];
        int i11 = this.f12637e;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f12637e--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(s(i10, l10.longValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f12636c;
        System.arraycopy(jArr, i11, jArr, i10, this.f12637e - i11);
        this.f12637e -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public long s(int i10, long j10) {
        c();
        j(i10);
        long[] jArr = this.f12636c;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12637e;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    public v.i a(int i10) {
        if (i10 >= this.f12637e) {
            return new c0(Arrays.copyOf(this.f12636c, i10), this.f12637e, true);
        }
        throw new IllegalArgumentException();
    }
}
