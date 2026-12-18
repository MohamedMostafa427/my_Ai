package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.z;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7579b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f7580a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final f a(Context context, String str) {
            return new f(context, str);
        }

        public final f b(String activityName, String str, AccessToken accessToken) {
            k.f(activityName, "activityName");
            return new f(activityName, str, accessToken);
        }

        public final Executor c() {
            return e.f7568c.i();
        }

        public final AppEventsLogger.FlushBehavior d() {
            return e.f7568c.k();
        }

        public final String e() {
            return e.f7568c.m();
        }

        public final void f(Map ud) {
            k.f(ud, "ud");
            h.g(ud);
        }

        private a() {
        }
    }

    public f(e loggerImpl) {
        k.f(loggerImpl, "loggerImpl");
        this.f7580a = loggerImpl;
    }

    public final void a() {
        this.f7580a.l();
    }

    public final void b(Bundle parameters) {
        k.f(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || z.q()) {
            this.f7580a.s("fb_sdk_settings_changed", null, parameters);
        }
    }

    public final void c(String str, double d10, Bundle bundle) {
        if (z.q()) {
            this.f7580a.n(str, d10, bundle);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (z.q()) {
            this.f7580a.o(str, bundle);
        }
    }

    public final void e(String str, String str2) {
        this.f7580a.r(str, str2);
    }

    public final void f(String str) {
        if (z.q()) {
            this.f7580a.s(str, null, null);
        }
    }

    public final void g(String str, Bundle bundle) {
        if (z.q()) {
            this.f7580a.s(str, null, bundle);
        }
    }

    public final void h(String str, Double d10, Bundle bundle) {
        if (z.q()) {
            this.f7580a.s(str, d10, bundle);
        }
    }

    public final void i(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, g gVar) {
        if (z.q()) {
            this.f7580a.t(str, bigDecimal, currency, bundle, gVar);
        }
    }

    public final void j(BigDecimal bigDecimal, Currency currency, Bundle bundle, g gVar) {
        if (z.q()) {
            this.f7580a.v(bigDecimal, currency, bundle, gVar);
        }
    }

    public f(Context context) {
        this(new e(context, (String) null, (AccessToken) null));
    }

    public f(Context context, String str) {
        this(new e(context, str, (AccessToken) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String activityName, String str, AccessToken accessToken) {
        this(new e(activityName, str, accessToken));
        k.f(activityName, "activityName");
    }
}
