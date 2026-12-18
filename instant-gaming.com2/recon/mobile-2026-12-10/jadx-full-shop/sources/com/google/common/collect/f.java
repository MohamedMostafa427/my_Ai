package com.google.common.collect;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
