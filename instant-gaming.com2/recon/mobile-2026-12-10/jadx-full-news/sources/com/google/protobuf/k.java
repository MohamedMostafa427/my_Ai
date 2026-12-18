package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class k extends c implements v.b, RandomAccess, t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final k f12727h = new k(new double[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f12728c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12729e;

    private k(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f12728c = dArr;
        this.f12729e = i10;
    }

    private void h(int i10, double d10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f12729e)) {
            throw new IndexOutOfBoundsException(p(i10));
        }
        double[] dArr = this.f12728c;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f12728c, i10, dArr2, i10 + 1, this.f12729e - i10);
            this.f12728c = dArr2;
        }
        this.f12728c[i10] = d10;
        this.f12729e++;
        ((AbstractList) this).modCount++;
    }

    public static k i() {
        return f12727h;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f12729e) {
            throw new IndexOutOfBoundsException(p(i10));
        }
    }

    private String p(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12729e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        c();
        v.a(collection);
        if (!(collection instanceof k)) {
            return super.addAll(collection);
        }
        k kVar = (k) collection;
        int i10 = kVar.f12729e;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f12729e;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f12728c;
        if (i12 > dArr.length) {
            this.f12728c = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(kVar.f12728c, 0, this.f12728c, this.f12729e, kVar.f12729e);
        this.f12729e = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Double d10) {
        h(i10, d10.doubleValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return super.equals(obj);
        }
        k kVar = (k) obj;
        if (this.f12729e != kVar.f12729e) {
            return false;
        }
        double[] dArr = kVar.f12728c;
        for (int i10 = 0; i10 < this.f12729e; i10++) {
            if (Double.doubleToLongBits(this.f12728c[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d10) {
        g(d10.doubleValue());
        return true;
    }

    public void g(double d10) {
        c();
        int i10 = this.f12729e;
        double[] dArr = this.f12728c;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f12728c = dArr2;
        }
        double[] dArr3 = this.f12728c;
        int i11 = this.f12729e;
        this.f12729e = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i10 = 0; i10 < this.f12729e; i10++) {
            iF = (iF * 31) + v.f(Double.doubleToLongBits(this.f12728c[i10]));
        }
        return iF;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f12728c[i10] == dDoubleValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double get(int i10) {
        return Double.valueOf(m(i10));
    }

    public double m(int i10) {
        j(i10);
        return this.f12728c[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Double remove(int i10) {
        c();
        j(i10);
        double[] dArr = this.f12728c;
        double d10 = dArr[i10];
        int i11 = this.f12729e;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f12729e--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double set(int i10, Double d10) {
        return Double.valueOf(s(i10, d10.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f12728c;
        System.arraycopy(dArr, i11, dArr, i10, this.f12729e - i11);
        this.f12729e -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public double s(int i10, double d10) {
        c();
        j(i10);
        double[] dArr = this.f12728c;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12729e;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    public v.b a(int i10) {
        if (i10 >= this.f12729e) {
            return new k(Arrays.copyOf(this.f12728c, i10), this.f12729e, true);
        }
        throw new IllegalArgumentException();
    }
}
