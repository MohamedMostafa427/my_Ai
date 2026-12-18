package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f11259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f11260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11262e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f11263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f11264b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f11265c;

            private a() {
            }
        }

        private a a() {
            a aVar = new a();
            this.f11260c.f11265c = aVar;
            this.f11260c = aVar;
            return aVar;
        }

        private b b(Object obj) {
            a().f11264b = obj;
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
            boolean z10 = this.f11261d;
            boolean z11 = this.f11262e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f11258a);
            sb.append('{');
            String str2 = "";
            for (a aVar = this.f11259b.f11265c; aVar != null; aVar = aVar.f11265c) {
                Object obj = aVar.f11264b;
                if (obj == null) {
                    if (!z10) {
                        sb.append(str2);
                        str = aVar.f11263a;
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
                    str = aVar.f11263a;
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
            this.f11259b = aVar;
            this.f11260c = aVar;
            this.f11261d = false;
            this.f11262e = false;
            this.f11258a = (String) j.j(str);
        }
    }

    public static b a(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
