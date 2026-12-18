package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Suppliers {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class MemoizingSupplier<T> implements n, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile transient boolean f11263a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Object f11264c;
        final n delegate;

        MemoizingSupplier(n nVar) {
            this.delegate = (n) j.j(nVar);
        }

        @Override // com.google.common.base.n
        public Object get() {
            if (!this.f11263a) {
                synchronized (this) {
                    try {
                        if (!this.f11263a) {
                            Object obj = this.delegate.get();
                            this.f11264c = obj;
                            this.f11263a = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f.a(this.f11264c);
        }

        public String toString() {
            Object string;
            if (this.f11263a) {
                String strValueOf = String.valueOf(this.f11264c);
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile n f11265a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f11266c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f11267e;

        a(n nVar) {
            this.f11265a = (n) j.j(nVar);
        }

        @Override // com.google.common.base.n
        public Object get() {
            if (!this.f11266c) {
                synchronized (this) {
                    try {
                        if (!this.f11266c) {
                            n nVar = this.f11265a;
                            Objects.requireNonNull(nVar);
                            Object obj = nVar.get();
                            this.f11267e = obj;
                            this.f11266c = true;
                            this.f11265a = null;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f.a(this.f11267e);
        }

        public String toString() {
            Object string = this.f11265a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f11267e);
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
