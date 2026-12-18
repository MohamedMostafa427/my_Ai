package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class w extends c implements x, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w f11834e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f11835h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f11836c;

    static {
        w wVar = new w();
        f11834e = wVar;
        wVar.b();
        f11835h = wVar;
    }

    public w() {
        this(10);
    }

    private static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).B() : v.i((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        c();
        this.f11836c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, com.google.crypto.tink.shaded.protobuf.v.d
    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        c();
        this.f11836c.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f11836c.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strB = byteString.B();
            if (byteString.p()) {
                this.f11836c.set(i10, strB);
            }
            return strB;
        }
        byte[] bArr = (byte[]) obj;
        String strI = v.i(bArr);
        if (v.g(bArr)) {
            this.f11836c.set(i10, strI);
        }
        return strI;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public w a(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f11836c);
        return new w(arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        c();
        Object objRemove = this.f11836c.remove(i10);
        ((AbstractList) this).modCount++;
        return f(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        c();
        return f(this.f11836c.set(i10, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x
    public List k() {
        return Collections.unmodifiableList(this.f11836c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x
    public x n() {
        return d() ? new d1(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x
    public Object o(int i10) {
        return this.f11836c.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x
    public void q0(ByteString byteString) {
        c();
        this.f11836c.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11836c.size();
    }

    public w(int i10) {
        this(new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        c();
        if (collection instanceof x) {
            collection = ((x) collection).k();
        }
        boolean zAddAll = this.f11836c.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    private w(ArrayList arrayList) {
        this.f11836c = arrayList;
    }
}
