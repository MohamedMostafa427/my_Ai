package com.facebook.internal;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f8280a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8281b = t0.class.getName();

    private t0() {
    }

    public static final String a() {
        return "v16.0";
    }

    public static final String b() {
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.z.x()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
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
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.z.x()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }

    public static final String g() {
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{com.facebook.z.y()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }

    public static final String h() {
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.z.A()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }

    public static final String i(String subdomain) {
        kotlin.jvm.internal.j.f(subdomain, "subdomain");
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }

    public static final String j() {
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{com.facebook.z.A()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }

    public static final String k() {
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.z.B()}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        return str;
    }
}
