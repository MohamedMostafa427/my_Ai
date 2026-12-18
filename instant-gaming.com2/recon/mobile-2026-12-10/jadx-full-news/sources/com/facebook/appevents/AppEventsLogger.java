package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsLogger {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7308b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7309c = AppEventsLogger.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f7310a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum FlushBehavior {
        AUTO,
        EXPLICIT_ONLY
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Application application, String str) {
            k.f(application, "application");
            e.f7568c.f(application, str);
        }

        public final String b(Context context) {
            k.f(context, "context");
            return e.f7568c.j(context);
        }

        public final FlushBehavior c() {
            return e.f7568c.k();
        }

        public final String d() {
            return com.facebook.appevents.a.b();
        }

        public final void e(Context context, String str) {
            k.f(context, "context");
            e.f7568c.n(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final AppEventsLogger f(Context context) {
            k.f(context, "context");
            return new AppEventsLogger(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        public final void g() {
            e.f7568c.t();
        }

        private a() {
        }
    }

    public /* synthetic */ AppEventsLogger(Context context, String str, AccessToken accessToken, kotlin.jvm.internal.f fVar) {
        this(context, str, accessToken);
    }

    public final void a() {
        this.f7310a.l();
    }

    public final void b(String str, Bundle bundle) {
        this.f7310a.o(str, bundle);
    }

    private AppEventsLogger(Context context, String str, AccessToken accessToken) {
        this.f7310a = new e(context, str, accessToken);
    }
}
