package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f11273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f11274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11276e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f11277a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f11278b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f11279c;

            private a() {
            }
        }

        private a a() {
            a aVar = new a();
            this.f11274c.f11279c = aVar;
            this.f11274c = aVar;
            return aVar;
        }

        private b b(Object obj) {
            a().f11278b = obj;
            return this;
        }

        private static boolean d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Optional) {
                return !((Optional) obj).c();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b c(Object obj) {
            return b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        public String toString() {
            String str;
            boolean z10 = this.f11275d;
            boolean z11 = this.f11276e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f11272a);
            sb.append('{');
            String str2 = "";
            for (a aVar = this.f11273b.f11279c; aVar != null; aVar = aVar.f11279c) {
                Object obj = aVar.f11278b;
                if (obj == null) {
                    if (!z10) {
                        sb.append(str2);
                        str = aVar.f11277a;
                        if (str != null) {
                            sb.append(str);
                            sb.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !d(obj)) {
                    sb.append(str2);
                    str = aVar.f11277a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f11273b = aVar;
            this.f11274c = aVar;
            this.f11275d = false;
            this.f11276e = false;
            this.f11272a = (String) j.j(str);
        }
    }

    public static b a(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
