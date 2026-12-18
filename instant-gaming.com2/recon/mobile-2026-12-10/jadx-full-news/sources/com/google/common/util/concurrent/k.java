package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
