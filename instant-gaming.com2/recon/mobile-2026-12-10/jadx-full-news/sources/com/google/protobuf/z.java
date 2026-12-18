package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class z extends c implements a0, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z f12799e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f12800h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f12801c;

    static {
        z zVar = new z(false);
        f12799e = zVar;
        f12800h = zVar;
    }

    private z(boolean z10) {
        super(z10);
        this.f12801c = Collections.EMPTY_LIST;
    }

    private static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).G() : v.j((byte[]) obj);
    }

    @Override // com.google.protobuf.a0
    public void E(ByteString byteString) {
        c();
        this.f12801c.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        c();
        this.f12801c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, com.google.protobuf.v.j
    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        c();
        this.f12801c.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f12801c.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strG = byteString.G();
            if (byteString.s()) {
                this.f12801c.set(i10, strG);
            }
            return strG;
        }
        byte[] bArr = (byte[]) obj;
        String strJ = v.j(bArr);
        if (v.g(bArr)) {
            this.f12801c.set(i10, strJ);
        }
        return strJ;
    }

    @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public z a(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f12801c);
        return new z(arrayList);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        c();
        Object objRemove = this.f12801c.remove(i10);
        ((AbstractList) this).modCount++;
        return f(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        c();
        return f(this.f12801c.set(i10, str));
    }

    @Override // com.google.protobuf.a0
    public List k() {
        return Collections.unmodifiableList(this.f12801c);
    }

    @Override // com.google.protobuf.a0
    public a0 n() {
        return d() ? new h1(this) : this;
    }

    @Override // com.google.protobuf.a0
    public Object o(int i10) {
        return this.f12801c.get(i10);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12801c.size();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        c();
        if (collection instanceof a0) {
            collection = ((a0) collection).k();
        }
        boolean zAddAll = this.f12801c.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public z(int i10) {
        this(new ArrayList(i10));
    }

    private z(ArrayList arrayList) {
        this.f12801c = arrayList;
    }
}
