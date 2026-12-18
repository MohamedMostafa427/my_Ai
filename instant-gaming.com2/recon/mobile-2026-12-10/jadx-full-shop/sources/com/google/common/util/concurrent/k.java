package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static Callable b(final Object obj) {
        return new Callable() { // from class: com.google.common.util.concurrent.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.a(obj);
            }
        };
    }

    public static /* synthetic */ Object a(Object obj) {
        return obj;
    }
}
