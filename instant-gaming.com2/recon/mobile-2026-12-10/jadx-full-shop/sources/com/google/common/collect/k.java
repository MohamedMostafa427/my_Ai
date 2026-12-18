package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements Comparator {
    protected k() {
    }

    public static k a(Comparator comparator) {
        return comparator instanceof k ? (k) comparator : new ComparatorOrdering(comparator);
    }

    public static k b() {
        return NaturalOrdering.f11335a;
    }

    public k c(com.google.common.base.c cVar) {
        return new ByFunctionOrdering(cVar, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
