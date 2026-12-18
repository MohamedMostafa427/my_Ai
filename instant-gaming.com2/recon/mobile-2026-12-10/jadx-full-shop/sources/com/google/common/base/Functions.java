package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Functions {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class ConstantFunction<E> implements c, Serializable {
        private static final long serialVersionUID = 0;
        private final E value;

        /* JADX WARN: Multi-variable type inference failed */
        public ConstantFunction(Object obj) {
            this.value = obj;
        }

        @Override // com.google.common.base.c
        public Object apply(Object obj) {
            return this.value;
        }

        @Override // com.google.common.base.c
        public boolean equals(Object obj) {
            if (obj instanceof ConstantFunction) {
                return g.a(this.value, ((ConstantFunction) obj).value);
            }
            return false;
        }

        public int hashCode() {
            E e10 = this.value;
            if (e10 == null) {
                return 0;
            }
            return e10.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.value);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("Functions.constant(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static c a(Object obj) {
        return new ConstantFunction(obj);
    }
}
