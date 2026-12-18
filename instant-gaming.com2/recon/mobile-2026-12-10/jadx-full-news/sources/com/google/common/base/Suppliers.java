package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class Suppliers {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class MemoizingSupplier<T> implements n, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile transient boolean f11249a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Object f11250c;
        final n delegate;

        MemoizingSupplier(n nVar) {
            this.delegate = (n) j.j(nVar);
        }

        @Override // com.google.common.base.n
        public Object get() {
            if (!this.f11249a) {
                synchronized (this) {
                    try {
                        if (!this.f11249a) {
                            Object obj = this.delegate.get();
                            this.f11250c = obj;
                            this.f11249a = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f.a(this.f11250c);
        }

        public String toString() {
            Object string;
            if (this.f11249a) {
                String strValueOf = String.valueOf(this.f11250c);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            } else {
                string = this.delegate;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class SupplierOfInstance<T> implements n, Serializable {
        private static final long serialVersionUID = 0;
        final T instance;

        /* JADX WARN: Multi-variable type inference failed */
        SupplierOfInstance(Object obj) {
            this.instance = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return g.a(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.n
        public Object get() {
            return this.instance;
        }

        public int hashCode() {
            return g.b(this.instance);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.instance);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile n f11251a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f11252c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f11253e;

        a(n nVar) {
            this.f11251a = (n) j.j(nVar);
        }

        @Override // com.google.common.base.n
        public Object get() {
            if (!this.f11252c) {
                synchronized (this) {
                    try {
                        if (!this.f11252c) {
                            n nVar = this.f11251a;
                            Objects.requireNonNull(nVar);
                            Object obj = nVar.get();
                            this.f11253e = obj;
                            this.f11252c = true;
                            this.f11251a = null;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f.a(this.f11253e);
        }

        public String toString() {
            Object string = this.f11251a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f11253e);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static n a(n nVar) {
        if ((nVar instanceof a) || (nVar instanceof MemoizingSupplier)) {
            return nVar;
        }
        return nVar instanceof Serializable ? new MemoizingSupplier(nVar) : new a(nVar);
    }

    public static n b(Object obj) {
        return new SupplierOfInstance(obj);
    }
}
