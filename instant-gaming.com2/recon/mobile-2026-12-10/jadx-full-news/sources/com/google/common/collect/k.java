package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements Comparator {
    protected k() {
    }

    public static k a(Comparator comparator) {
        return comparator instanceof k ? (k) comparator : new ComparatorOrdering(comparator);
    }

    public static k b() {
        return NaturalOrdering.f11321a;
    }

    public k c(com.google.common.base.c cVar) {
        return new ByFunctionOrdering(cVar, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
