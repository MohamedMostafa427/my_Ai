package com.google.common.collect;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static Object a(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return g.b(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return b(list);
    }

    private static Object b(List list) {
        return list.get(list.size() - 1);
    }
}
