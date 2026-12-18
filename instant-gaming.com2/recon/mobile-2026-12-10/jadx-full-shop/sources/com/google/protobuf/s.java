package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class s extends c implements v.f, RandomAccess, t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s f12787h = new s(new float[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f12788c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12789e;

    private s(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f12788c = fArr;
        this.f12789e = i10;
    }

    private void h(int i10, float f10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f12789e)) {
            throw new IndexOutOfBoundsException(p(i10));
        }
        float[] fArr = this.f12788c;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f12788c, i10, fArr2, i10 + 1, this.f12789e - i10);
            this.f12788c = fArr2;
        }
        this.f12788c[i10] = f10;
        this.f12789e++;
        ((AbstractList) this).modCount++;
    }

    public static s i() {
        return f12787h;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f12789e) {
            throw new IndexOutOfBoundsException(p(i10));
        }
    }

    private String p(int i10) {
        return "Index:" + i10 + ", Size:" + this.f12789e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        c();
        v.a(collection);
        if (!(collection instanceof s)) {
            return super.addAll(collection);
        }
        s sVar = (s) collection;
        int i10 = sVar.f12789e;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f12789e;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f12788c;
        if (i12 > fArr.length) {
            this.f12788c = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(sVar.f12788c, 0, this.f12788c, this.f12789e, sVar.f12789e);
        this.f12789e = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Float f10) {
        h(i10, f10.floatValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return super.equals(obj);
        }
        s sVar = (s) obj;
        if (this.f12789e != sVar.f12789e) {
            return false;
        }
        float[] fArr = sVar.f12788c;
        for (int i10 = 0; i10 < this.f12789e; i10++) {
            if (Float.floatToIntBits(this.f12788c[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f10) {
        g(f10.floatValue());
        return true;
    }

    public void g(float f10) {
        c();
        int i10 = this.f12789e;
        float[] fArr = this.f12788c;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f12788c = fArr2;
        }
        float[] fArr3 = this.f12788c;
        int i11 = this.f12789e;
        this.f12789e = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f12789e; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f12788c[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f12788c[i10] == fFloatValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        return Float.valueOf(m(i10));
    }

    public float m(int i10) {
        j(i10);
        return this.f12788c[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Float remove(int i10) {
        c();
        j(i10);
        float[] fArr = this.f12788c;
        float f10 = fArr[i10];
        int i11 = this.f12789e;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f12789e--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float set(int i10, Float f10) {
        return Float.valueOf(s(i10, f10.floatValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f12788c;
        System.arraycopy(fArr, i11, fArr, i10, this.f12789e - i11);
        this.f12789e -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public float s(int i10, float f10) {
        c();
        j(i10);
        float[] fArr = this.f12788c;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12789e;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    public v.f a(int i10) {
        if (i10 >= this.f12789e) {
            return new s(Arrays.copyOf(this.f12788c, i10), this.f12789e, true);
        }
        throw new IllegalArgumentException();
    }
}
