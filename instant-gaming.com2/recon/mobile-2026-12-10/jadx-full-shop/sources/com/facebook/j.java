package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f8308f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static j f8309g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1.a f8310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.a f8311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessToken f8312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f8313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f8314e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GraphRequest c(AccessToken accessToken, GraphRequest.b bVar) {
            e eVarF = f(accessToken);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", eVarF.a());
            bundle.putString("client_id", accessToken.c());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest graphRequestX = GraphRequest.f7260n.x(accessToken, eVarF.b(), bVar);
            graphRequestX.G(bundle);
            graphRequestX.F(HttpMethod.GET);
            return graphRequestX;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GraphRequest d(AccessToken accessToken, GraphRequest.b bVar) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            GraphRequest graphRequestX = GraphRequest.f7260n.x(accessToken, "me/permissions", bVar);
            graphRequestX.G(bundle);
            graphRequestX.F(HttpMethod.GET);
            return graphRequestX;
        }

        private final e f(AccessToken accessToken) {
            String strH = accessToken.h();
            if (strH == null) {
                strH = "facebook";
            }
            return kotlin.jvm.internal.j.a(strH, "instagram") ? new c() : new b();
        }

        public final j e() {
            j jVar;
            j jVar2 = j.f8309g;
            if (jVar2 != null) {
                return jVar2;
            }
            synchronized (this) {
                jVar = j.f8309g;
                if (jVar == null) {
                    q1.a aVarB = q1.a.b(z.m());
                    kotlin.jvm.internal.j.e(aVarB, "getInstance(applicationContext)");
                    j jVar3 = new j(aVarB, new com.facebook.a());
                    j.f8309g = jVar3;
                    jVar = jVar3;
                }
            }
            return jVar;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8315a = "oauth/access_token";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8316b = "fb_extend_sso_token";

        @Override // com.facebook.j.e
        public String a() {
            return this.f8316b;
        }

        @Override // com.facebook.j.e
        public String b() {
            return this.f8315a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8317a = "refresh_access_token";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8318b = "ig_refresh_token";

        @Override // com.facebook.j.e
        public String a() {
            return this.f8318b;
        }

        @Override // com.facebook.j.e
        public String b() {
            return this.f8317a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f8322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8323e;

        public final String a() {
            return this.f8319a;
        }

        public final Long b() {
            return this.f8322d;
        }

        public final int c() {
            return this.f8320b;
        }

        public final int d() {
            return this.f8321c;
        }

        public final String e() {
            return this.f8323e;
        }

        public final void f(String str) {
            this.f8319a = str;
        }

        public final void g(Long l10) {
            this.f8322d = l10;
        }

        public final void h(int i10) {
            this.f8320b = i10;
        }

        public final void i(int i10) {
            this.f8321c = i10;
        }

        public final void j(String str) {
            this.f8323e = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface e {
        String a();

        String b();
    }

    public j(q1.a localBroadcastManager, com.facebook.a accessTokenCache) {
        kotlin.jvm.internal.j.f(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.j.f(accessTokenCache, "accessTokenCache");
        this.f8310a = localBroadcastManager;
        this.f8311b = accessTokenCache;
        this.f8313d = new AtomicBoolean(false);
        this.f8314e = new Date(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A() {
        com.facebook.appevents.d.n(FlushReason.EAGER_FLUSHING_EVENT);
    }

    private final void B() {
        Context contextM = z.m();
        AccessToken.c cVar = AccessToken.f7143p;
        AccessToken accessTokenE = cVar.e();
        AlarmManager alarmManager = (AlarmManager) contextM.getSystemService("alarm");
        if (cVar.g()) {
            if ((accessTokenE != null ? accessTokenE.g() : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextM, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenE.g().getTime(), PendingIntent.getBroadcast(contextM, 0, intent, 67108864));
            } catch (Exception unused) {
            }
        }
    }

    private final boolean C() {
        AccessToken accessTokenM = m();
        if (accessTokenM == null) {
            return false;
        }
        long time = new Date().getTime();
        return accessTokenM.k().b() && time - this.f8314e.getTime() > 3600000 && time - accessTokenM.i().getTime() > 86400000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(j this$0, AccessToken.a aVar) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.q(aVar);
    }

    private final void q(final AccessToken.a aVar) {
        final AccessToken accessTokenM = m();
        if (accessTokenM == null) {
            if (aVar != null) {
                aVar.a(new FacebookException("No current access token to refresh"));
                return;
            }
            return;
        }
        if (!this.f8313d.compareAndSet(false, true)) {
            if (aVar != null) {
                aVar.a(new FacebookException("Refresh already in progress"));
                return;
            }
            return;
        }
        this.f8314e = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final d dVar = new d();
        final GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.d
            @Override // com.facebook.GraphRequest.b
            public final void a(f0 f0Var) {
                j.r(atomicBoolean, hashSet, hashSet2, hashSet3, f0Var);
            }
        };
        final GraphRequest.b bVar2 = new GraphRequest.b() { // from class: com.facebook.e
            @Override // com.facebook.GraphRequest.b
            public final void a(f0 f0Var) {
                j.s(dVar, f0Var);
            }
        };
        final Runnable runnable = new Runnable(accessTokenM, aVar, atomicBoolean, hashSet, hashSet2, hashSet3, this) { // from class: com.facebook.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AccessToken f7854c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ AtomicBoolean f7855e;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ Set f7856h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ Set f7857i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ Set f7858j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ j f7859k;

            {
                this.f7855e = atomicBoolean;
                this.f7856h = hashSet;
                this.f7857i = hashSet2;
                this.f7858j = hashSet3;
                this.f7859k = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                j.t(this.f7853a, this.f7854c, null, this.f7855e, this.f7856h, this.f7857i, this.f7858j, this.f7859k);
            }
        };
        a aVar2 = f8308f;
        GraphRequest graphRequestD = aVar2.d(accessTokenM, bVar);
        GraphRequest graphRequestC = aVar2.c(accessTokenM, bVar2);
        if (!kotlin.jvm.internal.j.a(accessTokenM.h(), "gaming")) {
            e0 e0Var = new e0(graphRequestD, graphRequestC);
            e0Var.f(new e0.a() { // from class: com.facebook.i
                @Override // com.facebook.e0.a
                public final void a(e0 e0Var2) {
                    j.w(runnable, e0Var2);
                }
            });
            e0Var.j();
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        GraphRequest.b bVar3 = new GraphRequest.b() { // from class: com.facebook.g
            @Override // com.facebook.GraphRequest.b
            public final void a(f0 f0Var) {
                j.u(bVar, atomicInteger, runnable, f0Var);
            }
        };
        GraphRequest.b bVar4 = new GraphRequest.b() { // from class: com.facebook.h
            @Override // com.facebook.GraphRequest.b
            public final void a(f0 f0Var) {
                j.v(bVar2, atomicInteger, runnable, f0Var);
            }
        };
        graphRequestD.C(bVar3);
        graphRequestC.C(bVar4);
        graphRequestD.l();
        graphRequestC.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, f0 response) {
        JSONArray jSONArrayOptJSONArray;
        kotlin.jvm.internal.j.f(permissionsCallSucceeded, "$permissionsCallSucceeded");
        kotlin.jvm.internal.j.f(permissions, "$permissions");
        kotlin.jvm.internal.j.f(declinedPermissions, "$declinedPermissions");
        kotlin.jvm.internal.j.f(expiredPermissions, "$expiredPermissions");
        kotlin.jvm.internal.j.f(response, "response");
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null || (jSONArrayOptJSONArray = jSONObjectD.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) {
            return;
        }
        permissionsCallSucceeded.set(true);
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("permission");
                String status = jSONObjectOptJSONObject.optString("status");
                if (!y0.e0(strOptString) && !y0.e0(status)) {
                    kotlin.jvm.internal.j.e(status, "status");
                    Locale US = Locale.US;
                    kotlin.jvm.internal.j.e(US, "US");
                    String status2 = status.toLowerCase(US);
                    kotlin.jvm.internal.j.e(status2, "this as java.lang.String).toLowerCase(locale)");
                    kotlin.jvm.internal.j.e(status2, "status");
                    int iHashCode = status2.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && status2.equals("declined")) {
                                declinedPermissions.add(strOptString);
                            }
                        } else if (status2.equals("granted")) {
                            permissions.add(strOptString);
                        }
                    } else if (status2.equals("expired")) {
                        expiredPermissions.add(strOptString);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(d refreshResult, f0 response) {
        kotlin.jvm.internal.j.f(refreshResult, "$refreshResult");
        kotlin.jvm.internal.j.f(response, "response");
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null) {
            return;
        }
        refreshResult.f(jSONObjectD.optString("access_token"));
        refreshResult.h(jSONObjectD.optInt("expires_at"));
        refreshResult.i(jSONObjectD.optInt("expires_in"));
        refreshResult.g(Long.valueOf(jSONObjectD.optLong("data_access_expiration_time")));
        refreshResult.j(com.facebook.internal.k0.a(jSONObjectD, "graph_domain"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(d refreshResult, AccessToken accessToken, AccessToken.a aVar, AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, j this$0) throws Throwable {
        boolean z10;
        AccessToken accessToken2;
        a aVar2;
        kotlin.jvm.internal.j.f(refreshResult, "$refreshResult");
        kotlin.jvm.internal.j.f(permissionsCallSucceeded, "$permissionsCallSucceeded");
        kotlin.jvm.internal.j.f(permissions, "$permissions");
        kotlin.jvm.internal.j.f(declinedPermissions, "$declinedPermissions");
        kotlin.jvm.internal.j.f(expiredPermissions, "$expiredPermissions");
        kotlin.jvm.internal.j.f(this$0, "this$0");
        String strA = refreshResult.a();
        int iC = refreshResult.c();
        Long lB = refreshResult.b();
        String strE = refreshResult.e();
        try {
            a aVar3 = f8308f;
            if (aVar3.e().m() != null) {
                try {
                    AccessToken accessTokenM = aVar3.e().m();
                    if ((accessTokenM != null ? accessTokenM.m() : null) == accessToken.m()) {
                        if (!permissionsCallSucceeded.get() && strA == null && iC == 0) {
                            if (aVar != null) {
                                aVar.a(new FacebookException("Failed to refresh access token"));
                            }
                            this$0.f8313d.set(false);
                            return;
                        }
                        Date dateG = accessToken.g();
                        if (refreshResult.c() != 0) {
                            aVar2 = aVar3;
                            dateG = new Date(((long) refreshResult.c()) * 1000);
                        } else {
                            aVar2 = aVar3;
                            if (refreshResult.d() != 0) {
                                dateG = new Date((((long) refreshResult.d()) * 1000) + new Date().getTime());
                            }
                        }
                        Date date = dateG;
                        if (strA == null) {
                            strA = accessToken.l();
                        }
                        String str = strA;
                        String strC = accessToken.c();
                        String strM = accessToken.m();
                        Set setJ = permissionsCallSucceeded.get() ? permissions : accessToken.j();
                        Set setE = permissionsCallSucceeded.get() ? declinedPermissions : accessToken.e();
                        Set setF = permissionsCallSucceeded.get() ? expiredPermissions : accessToken.f();
                        AccessTokenSource accessTokenSourceK = accessToken.k();
                        Date date2 = new Date();
                        Date date3 = lB != null ? new Date(lB.longValue() * 1000) : accessToken.d();
                        if (strE == null) {
                            strE = accessToken.h();
                        }
                        accessToken2 = new AccessToken(str, strC, strM, setJ, setE, setF, accessTokenSourceK, date, date2, date3, strE);
                        try {
                            aVar2.e().y(accessToken2);
                            this$0.f8313d.set(false);
                            if (aVar != null) {
                                aVar.b(accessToken2);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z10 = false;
                            this$0.f8313d.set(z10);
                            if (aVar != null && accessToken2 != null) {
                                aVar.b(accessToken2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z10 = false;
                    accessToken2 = null;
                    this$0.f8313d.set(z10);
                    if (aVar != null) {
                        aVar.b(accessToken2);
                    }
                    throw th;
                }
            }
            if (aVar != null) {
                aVar.a(new FacebookException("No current access token to refresh"));
            }
            this$0.f8313d.set(false);
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(GraphRequest.b permissionsCallback, AtomicInteger completedCount, Runnable onAllCompleted, f0 response) {
        kotlin.jvm.internal.j.f(permissionsCallback, "$permissionsCallback");
        kotlin.jvm.internal.j.f(completedCount, "$completedCount");
        kotlin.jvm.internal.j.f(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.j.f(response, "response");
        permissionsCallback.a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(GraphRequest.b extendCallback, AtomicInteger completedCount, Runnable onAllCompleted, f0 response) {
        kotlin.jvm.internal.j.f(extendCallback, "$extendCallback");
        kotlin.jvm.internal.j.f(completedCount, "$completedCount");
        kotlin.jvm.internal.j.f(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.j.f(response, "response");
        extendCallback.a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(Runnable onAllCompleted, e0 it) {
        kotlin.jvm.internal.j.f(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.j.f(it, "it");
        onAllCompleted.run();
    }

    private final void x(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(z.m(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.f8310a.d(intent);
    }

    private final void z(AccessToken accessToken, boolean z10) {
        AccessToken accessToken2 = this.f8312c;
        String strM = accessToken2 != null ? accessToken2.m() : null;
        String strM2 = accessToken != null ? accessToken.m() : null;
        if (strM != null && !kotlin.jvm.internal.j.a(strM, strM2)) {
            z.w().execute(new Runnable() { // from class: com.facebook.b
                @Override // java.lang.Runnable
                public final void run() {
                    j.A();
                }
            });
        }
        this.f8312c = accessToken;
        this.f8313d.set(false);
        this.f8314e = new Date(0L);
        if (z10) {
            if (accessToken != null) {
                this.f8311b.g(accessToken);
            } else {
                this.f8311b.a();
                y0.i(z.m());
            }
        }
        if (y0.e(accessToken2, accessToken)) {
            return;
        }
        x(accessToken2, accessToken);
        B();
    }

    public final void k() {
        x(m(), m());
    }

    public final void l() {
        if (C()) {
            o(null);
        }
    }

    public final AccessToken m() {
        return this.f8312c;
    }

    public final boolean n() {
        AccessToken accessTokenF = this.f8311b.f();
        if (accessTokenF == null) {
            return false;
        }
        z(accessTokenF, false);
        return true;
    }

    public final void o(final AccessToken.a aVar) {
        if (kotlin.jvm.internal.j.a(Looper.getMainLooper(), Looper.myLooper())) {
            q(aVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable(aVar) { // from class: com.facebook.c
                @Override // java.lang.Runnable
                public final void run() {
                    j.p(this.f7832a, null);
                }
            });
        }
    }

    public final void y(AccessToken accessToken) {
        z(accessToken, true);
    }
}
