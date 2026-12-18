package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    Optional() {
    }

    public static Optional a() {
        return Absent.g();
    }

    public static Optional d(Object obj) {
        return new Present(j.j(obj));
    }

    public abstract Object b();

    public abstract boolean c();

    public abstract Object e(n nVar);

    public abstract boolean equals(Object obj);

    public abstract Object f();

    public abstract int hashCode();
}
