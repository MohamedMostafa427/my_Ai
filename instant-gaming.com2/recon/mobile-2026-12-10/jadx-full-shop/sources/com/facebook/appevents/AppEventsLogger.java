package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsLogger {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7321b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7322c = AppEventsLogger.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f7323a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum FlushBehavior {
        AUTO,
        EXPLICIT_ONLY
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Application application, String str) {
            j.f(application, "application");
            e.f7581c.f(application, str);
        }

        public final String b(Context context) {
            j.f(context, "context");
            return e.f7581c.j(context);
        }

        public final FlushBehavior c() {
            return e.f7581c.k();
        }

        public final String d() {
            return com.facebook.appevents.a.b();
        }

        public final void e(Context context, String str) {
            j.f(context, "context");
            e.f7581c.n(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final AppEventsLogger f(Context context) {
            j.f(context, "context");
            return new AppEventsLogger(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        public final void g() {
            e.f7581c.t();
        }

        private a() {
        }
    }

    public /* synthetic */ AppEventsLogger(Context context, String str, AccessToken accessToken, kotlin.jvm.internal.f fVar) {
        this(context, str, accessToken);
    }

    public final void a() {
        this.f7323a.l();
    }

    public final void b(String str, Bundle bundle) {
        this.f7323a.o(str, bundle);
    }

    private AppEventsLogger(Context context, String str, AccessToken accessToken) {
        this.f7323a = new e(context, str, accessToken);
    }
}
