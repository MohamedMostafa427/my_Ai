package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class Absent<T> extends Optional<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Absent f11254a = new Absent();
    private static final long serialVersionUID = 0;

    private Absent() {
    }

    static Optional g() {
        return f11254a;
    }

    private Object readResolve() {
        return f11254a;
    }

    @Override // com.google.common.base.Optional
    public Object b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    public boolean c() {
        return false;
    }

    @Override // com.google.common.base.Optional
    public Object e(n nVar) {
        return j.k(nVar.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override // com.google.common.base.Optional
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.Optional
    public Object f() {
        return null;
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
