package com.facebook.internal;

import android.util.Log;
import com.facebook.LoggingBehavior;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8180e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f8181f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggingBehavior f8182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f8184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8185d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final synchronized String f(String str) {
            String strH;
            strH = str;
            for (Map.Entry entry : m0.f8181f.entrySet()) {
                strH = kotlin.text.f.H(strH, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strH;
        }

        public final void a(LoggingBehavior behavior, int i10, String tag, String string) {
            kotlin.jvm.internal.k.f(behavior, "behavior");
            kotlin.jvm.internal.k.f(tag, "tag");
            kotlin.jvm.internal.k.f(string, "string");
            if (com.facebook.z.N(behavior)) {
                String strF = f(string);
                if (!kotlin.text.f.L(tag, "FacebookSDK.", false, 2, null)) {
                    tag = "FacebookSDK." + tag;
                }
                Log.println(i10, tag, strF);
                if (behavior == LoggingBehavior.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        public final void b(LoggingBehavior behavior, String tag, String string) {
            kotlin.jvm.internal.k.f(behavior, "behavior");
            kotlin.jvm.internal.k.f(tag, "tag");
            kotlin.jvm.internal.k.f(string, "string");
            a(behavior, 3, tag, string);
        }

        public final void c(LoggingBehavior behavior, String tag, String format, Object... args) {
            kotlin.jvm.internal.k.f(behavior, "behavior");
            kotlin.jvm.internal.k.f(tag, "tag");
            kotlin.jvm.internal.k.f(format, "format");
            kotlin.jvm.internal.k.f(args, "args");
            if (com.facebook.z.N(behavior)) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                a(behavior, 3, tag, str);
            }
        }

        public final synchronized void d(String accessToken) {
            kotlin.jvm.internal.k.f(accessToken, "accessToken");
            if (!com.facebook.z.N(LoggingBehavior.INCLUDE_ACCESS_TOKENS)) {
                e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(String original, String replace) {
            kotlin.jvm.internal.k.f(original, "original");
            kotlin.jvm.internal.k.f(replace, "replace");
            m0.f8181f.put(original, replace);
        }

        private a() {
        }
    }

    public m0(LoggingBehavior behavior, String tag) {
        kotlin.jvm.internal.k.f(behavior, "behavior");
        kotlin.jvm.internal.k.f(tag, "tag");
        this.f8185d = 3;
        this.f8182a = behavior;
        this.f8183b = "FacebookSDK." + x0.n(tag, "tag");
        this.f8184c = new StringBuilder();
    }

    private final boolean g() {
        return com.facebook.z.N(this.f8182a);
    }

    public final void b(String string) {
        kotlin.jvm.internal.k.f(string, "string");
        if (g()) {
            this.f8184c.append(string);
        }
    }

    public final void c(String format, Object... args) {
        kotlin.jvm.internal.k.f(format, "format");
        kotlin.jvm.internal.k.f(args, "args");
        if (g()) {
            StringBuilder sb = this.f8184c;
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            sb.append(str);
        }
    }

    public final void d(String key, Object value) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        c("  %s:\t%s\n", key, value);
    }

    public final void e() {
        String string = this.f8184c.toString();
        kotlin.jvm.internal.k.e(string, "contents.toString()");
        f(string);
        this.f8184c = new StringBuilder();
    }

    public final void f(String string) {
        kotlin.jvm.internal.k.f(string, "string");
        f8180e.a(this.f8182a, this.f8185d, this.f8183b, string);
    }
}
