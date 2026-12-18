package com.facebook.internal;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f8266a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8267b = s0.class.getName();

    private s0() {
    }

    public static final String a() {
        return "v16.0";
    }

    public static final String b() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.z.x()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String c() {
        return "CONNECTION_FAILURE";
    }

    public static final Collection d() {
        return kotlin.collections.k.o("service_disabled", "AndroidAuthKillSwitchException");
    }

    public static final Collection e() {
        return kotlin.collections.k.o("access_denied", "OAuthAccessDeniedException");
    }

    public static final String f() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.z.x()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String g() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{com.facebook.z.y()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String h() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.z.A()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String i(String subdomain) {
        kotlin.jvm.internal.k.f(subdomain, "subdomain");
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String j() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{com.facebook.z.A()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public static final String k() {
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.z.B()}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }
}
