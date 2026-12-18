package com.facebook.appevents;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import com.facebook.f0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.n0;
import com.facebook.internal.s;
import com.facebook.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import org.json.JSONArray;
import org.json.JSONException;
import r3.d0;
import r3.e0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ScheduledFuture f7579f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f7574a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7575b = d.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7576c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile b f7577d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ScheduledExecutorService f7578e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Runnable f7580g = new Runnable() { // from class: r3.b
        @Override // java.lang.Runnable
        public final void run() {
            com.facebook.appevents.d.o();
        }
    };

    private d() {
    }

    public static final void g(final AccessTokenAppIdPair accessTokenAppId, final AppEvent appEvent) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(accessTokenAppId, "accessTokenAppId");
            j.f(appEvent, "appEvent");
            f7578e.execute(new Runnable() { // from class: r3.c
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.d.h(accessTokenAppId, appEvent);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AccessTokenAppIdPair accessTokenAppId, AppEvent appEvent) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(accessTokenAppId, "$accessTokenAppId");
            j.f(appEvent, "$appEvent");
            f7577d.a(accessTokenAppId, appEvent);
            if (AppEventsLogger.f7321b.c() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY && f7577d.d() > f7576c) {
                n(FlushReason.EVENT_THRESHOLD);
            } else if (f7579f == null) {
                f7579f = f7578e.schedule(f7580g, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final GraphRequest i(final AccessTokenAppIdPair accessTokenAppId, final e0 appEvents, boolean z10, final d0 flushState) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            j.f(accessTokenAppId, "accessTokenAppId");
            j.f(appEvents, "appEvents");
            j.f(flushState, "flushState");
            String strB = accessTokenAppId.b();
            s sVarV = FetchedAppSettingsManager.v(strB, false);
            GraphRequest.c cVar = GraphRequest.f7260n;
            n nVar = n.f15029a;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{strB}, 1));
            j.e(str, "format(format, *args)");
            final GraphRequest graphRequestA = cVar.A(null, str, null, null);
            graphRequestA.D(true);
            Bundle bundleU = graphRequestA.u();
            String strA = accessTokenAppId.a();
            if (strA == null) {
                AccessToken accessTokenE = AccessToken.f7143p.e();
                strA = accessTokenE != null ? accessTokenE.l() : null;
            }
            if (strA != null) {
                bundleU.putString("access_token", strA);
            }
            String strE = f.f7592b.e();
            if (strE != null) {
                bundleU.putString("device_token", strE);
            }
            String strL = e.f7581c.l();
            if (strL != null) {
                bundleU.putString("install_referrer", strL);
            }
            graphRequestA.G(bundleU);
            int iF = appEvents.f(graphRequestA, z.m(), sVarV != null ? sVarV.B() : false, z10);
            if (iF == 0) {
                return null;
            }
            flushState.c(flushState.a() + iF);
            graphRequestA.C(new GraphRequest.b() { // from class: r3.e
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.f0 f0Var) {
                    com.facebook.appevents.d.j(accessTokenAppId, graphRequestA, appEvents, flushState, f0Var);
                }
            });
            return graphRequestA;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(AccessTokenAppIdPair accessTokenAppId, GraphRequest postRequest, e0 appEvents, d0 flushState, f0 response) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(accessTokenAppId, "$accessTokenAppId");
            j.f(postRequest, "$postRequest");
            j.f(appEvents, "$appEvents");
            j.f(flushState, "$flushState");
            j.f(response, "response");
            q(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final List k(b appEventCollection, d0 flushResults) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            j.f(appEventCollection, "appEventCollection");
            j.f(flushResults, "flushResults");
            boolean zD = z.D(z.m());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : appEventCollection.f()) {
                e0 e0VarC = appEventCollection.c(accessTokenAppIdPair);
                if (e0VarC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                GraphRequest graphRequestI = i(accessTokenAppIdPair, e0VarC, zD, flushResults);
                if (graphRequestI != null) {
                    arrayList.add(graphRequestI);
                    if (com.facebook.appevents.cloudbridge.b.f7498a.f()) {
                        AppEventsConversionsAPITransformerWebRequests.l(graphRequestI);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final void l(final FlushReason reason) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(reason, "reason");
            f7578e.execute(new Runnable() { // from class: r3.d
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.d.m(reason);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(FlushReason reason) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(reason, "$reason");
            n(reason);
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final void n(FlushReason reason) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(reason, "reason");
            f7577d.b(c.a());
            try {
                d0 d0VarU = u(reason, f7577d);
                if (d0VarU != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", d0VarU.a());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", d0VarU.b());
                    q1.a.b(z.m()).d(intent);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o() {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            f7579f = null;
            if (AppEventsLogger.f7321b.c() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                n(FlushReason.TIMER);
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final Set p() {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            return f7577d.f();
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final void q(final AccessTokenAppIdPair accessTokenAppId, GraphRequest request, f0 response, final e0 appEvents, d0 flushState) {
        String string;
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(accessTokenAppId, "accessTokenAppId");
            j.f(request, "request");
            j.f(response, "response");
            j.f(appEvents, "appEvents");
            j.f(flushState, "flushState");
            FacebookRequestError facebookRequestErrorB = response.b();
            String str = "Success";
            FlushResult flushResult = FlushResult.SUCCESS;
            if (facebookRequestErrorB != null) {
                if (facebookRequestErrorB.b() == -1) {
                    str = "Failed: No Connectivity";
                    flushResult = FlushResult.NO_CONNECTIVITY;
                } else {
                    n nVar = n.f15029a;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), facebookRequestErrorB.toString()}, 2));
                    j.e(str, "format(format, *args)");
                    flushResult = FlushResult.SERVER_ERROR;
                }
            }
            if (z.N(LoggingBehavior.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) request.w()).toString(2);
                    j.e(string, "{\n            val jsonAr…y.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                n0.a aVar = n0.f8195e;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                String TAG = f7575b;
                j.e(TAG, "TAG");
                aVar.c(loggingBehavior, TAG, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", String.valueOf(request.q()), str, string);
            }
            appEvents.b(facebookRequestErrorB != null);
            FlushResult flushResult2 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult2) {
                z.w().execute(new Runnable() { // from class: r3.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.d.r(accessTokenAppId, appEvents);
                    }
                });
            }
            if (flushResult == FlushResult.SUCCESS || flushState.b() == flushResult2) {
                return;
            }
            flushState.d(flushResult);
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(AccessTokenAppIdPair accessTokenAppId, e0 appEvents) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(accessTokenAppId, "$accessTokenAppId");
            j.f(appEvents, "$appEvents");
            r3.h.a(accessTokenAppId, appEvents);
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final void s() {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            f7578e.execute(new Runnable() { // from class: r3.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.d.t();
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t() {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            r3.h.b(f7577d);
            f7577d = new b();
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final d0 u(FlushReason reason, b appEventCollection) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            j.f(reason, "reason");
            j.f(appEventCollection, "appEventCollection");
            d0 d0Var = new d0();
            List listK = k(appEventCollection, d0Var);
            if (listK.isEmpty()) {
                return null;
            }
            n0.a aVar = n0.f8195e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String TAG = f7575b;
            j.e(TAG, "TAG");
            aVar.c(loggingBehavior, TAG, "Flushing %d events due to %s.", Integer.valueOf(d0Var.a()), reason.toString());
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                ((GraphRequest) it.next()).k();
            }
            return d0Var;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }
}
