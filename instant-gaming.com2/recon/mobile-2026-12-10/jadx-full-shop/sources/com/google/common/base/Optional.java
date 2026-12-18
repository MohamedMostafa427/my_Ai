package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
