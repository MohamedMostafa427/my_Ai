package com.facebook.internal;

import android.util.Log;
import com.facebook.LoggingBehavior;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8195e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f8196f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggingBehavior f8197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f8199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8200d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final synchronized String f(String str) {
            String strH;
            strH = str;
            for (Map.Entry entry : n0.f8196f.entrySet()) {
                strH = kotlin.text.f.H(strH, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strH;
        }

        public final void a(LoggingBehavior behavior, int i10, String tag, String string) {
            kotlin.jvm.internal.j.f(behavior, "behavior");
            kotlin.jvm.internal.j.f(tag, "tag");
            kotlin.jvm.internal.j.f(string, "string");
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
            kotlin.jvm.internal.j.f(behavior, "behavior");
            kotlin.jvm.internal.j.f(tag, "tag");
            kotlin.jvm.internal.j.f(string, "string");
            a(behavior, 3, tag, string);
        }

        public final void c(LoggingBehavior behavior, String tag, String format, Object... args) {
            kotlin.jvm.internal.j.f(behavior, "behavior");
            kotlin.jvm.internal.j.f(tag, "tag");
            kotlin.jvm.internal.j.f(format, "format");
            kotlin.jvm.internal.j.f(args, "args");
            if (com.facebook.z.N(behavior)) {
                kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                kotlin.jvm.internal.j.e(str, "format(format, *args)");
                a(behavior, 3, tag, str);
            }
        }

        public final synchronized void d(String accessToken) {
            kotlin.jvm.internal.j.f(accessToken, "accessToken");
            if (!com.facebook.z.N(LoggingBehavior.INCLUDE_ACCESS_TOKENS)) {
                e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(String original, String replace) {
            kotlin.jvm.internal.j.f(original, "original");
            kotlin.jvm.internal.j.f(replace, "replace");
            n0.f8196f.put(original, replace);
        }

        private a() {
        }
    }

    public n0(LoggingBehavior behavior, String tag) {
        kotlin.jvm.internal.j.f(behavior, "behavior");
        kotlin.jvm.internal.j.f(tag, "tag");
        this.f8200d = 3;
        this.f8197a = behavior;
        this.f8198b = "FacebookSDK." + z0.n(tag, "tag");
        this.f8199c = new StringBuilder();
    }

    private final boolean g() {
        return com.facebook.z.N(this.f8197a);
    }

    public final void b(String string) {
        kotlin.jvm.internal.j.f(string, "string");
        if (g()) {
            this.f8199c.append(string);
        }
    }

    public final void c(String format, Object... args) {
        kotlin.jvm.internal.j.f(format, "format");
        kotlin.jvm.internal.j.f(args, "args");
        if (g()) {
            StringBuilder sb = this.f8199c;
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            kotlin.jvm.internal.j.e(str, "format(format, *args)");
            sb.append(str);
        }
    }

    public final void d(String key, Object value) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(value, "value");
        c("  %s:\t%s\n", key, value);
    }

    public final void e() {
        String string = this.f8199c.toString();
        kotlin.jvm.internal.j.e(string, "contents.toString()");
        f(string);
        this.f8199c = new StringBuilder();
    }

    public final void f(String string) {
        kotlin.jvm.internal.j.f(string, "string");
        f8195e.a(this.f8197a, this.f8200d, this.f8198b, string);
    }
}
