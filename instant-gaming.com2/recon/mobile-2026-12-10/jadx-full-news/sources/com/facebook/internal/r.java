package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.GraphRequest;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f8227a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f8228b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f8229c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f8230d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile Long f8231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile i4.b f8232f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a();
    }

    private r() {
    }

    private final JSONObject c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", com.facebook.z.G());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.c cVar = GraphRequest.f7247n;
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        GraphRequest graphRequestX = cVar.x(null, str2, null);
        graphRequestX.G(bundle);
        JSONObject jSONObjectD = graphRequestX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public static final boolean d(String name, String str, boolean z10) {
        Boolean bool;
        kotlin.jvm.internal.k.f(name, "name");
        Map mapF = f8227a.f(str);
        return (mapF.containsKey(name) && (bool = (Boolean) mapF.get(name)) != null) ? bool.booleanValue() : z10;
    }

    private final synchronized JSONObject e(String str) {
        return (JSONObject) f8230d.get(str);
    }

    private final boolean g(Long l10) {
        return l10 != null && System.currentTimeMillis() - l10.longValue() < 3600000;
    }

    public static final synchronized void i(a aVar) {
        if (aVar != null) {
            try {
                f8229c.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        final String strN = com.facebook.z.n();
        r rVar = f8227a;
        if (rVar.g(f8231e) && rVar.e(strN) != null) {
            rVar.l();
            return;
        }
        final Context contextM = com.facebook.z.m();
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        if (contextM == null) {
            return;
        }
        JSONObject jSONObject = null;
        String string = contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!w0.e0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                w0.k0("FacebookSDK", e10);
            }
            if (jSONObject != null) {
                k(strN, jSONObject);
            }
        }
        Executor executorW = com.facebook.z.w();
        if (executorW == null) {
            return;
        }
        if (f8228b.compareAndSet(false, true)) {
            executorW.execute(new Runnable() { // from class: com.facebook.internal.p
                @Override // java.lang.Runnable
                public final void run() {
                    r.j(strN, contextM, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String applicationId, Context context, String gateKeepersKey) {
        kotlin.jvm.internal.k.f(applicationId, "$applicationId");
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(gateKeepersKey, "$gateKeepersKey");
        r rVar = f8227a;
        JSONObject jSONObjectC = rVar.c(applicationId);
        if (jSONObjectC.length() != 0) {
            k(applicationId, jSONObjectC);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectC.toString()).apply();
            f8231e = Long.valueOf(System.currentTimeMillis());
        }
        rVar.l();
        f8228b.set(false);
    }

    public static final synchronized JSONObject k(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        try {
            kotlin.jvm.internal.k.f(applicationId, "applicationId");
            JSONObject jSONObjectE = f8227a.e(applicationId);
            jSONObject2 = jSONObjectE != null ? new JSONObject(jSONObjectE.toString()) : new JSONObject();
            JSONObject jSONObjectOptJSONObject = (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                    jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                } catch (JSONException e10) {
                    w0.k0("FacebookSDK", e10);
                }
            }
            f8227a.o(applicationId, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    private final void l() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f8229c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVar = (a) concurrentLinkedQueue.poll();
            if (aVar != null) {
                handler.post(new Runnable() { // from class: com.facebook.internal.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.m(aVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(a aVar) {
        aVar.a();
    }

    public static final JSONObject n(String applicationId, boolean z10) {
        JSONObject jSONObjectE;
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        if (!z10 && (jSONObjectE = f8227a.e(applicationId)) != null) {
            return jSONObjectE;
        }
        JSONObject jSONObjectC = f8227a.c(applicationId);
        Context contextM = com.facebook.z.m();
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectC.toString()).apply();
        return k(applicationId, jSONObjectC);
    }

    private final synchronized void o(String str, JSONObject jSONObject) {
        f8230d.put(str, jSONObject);
    }

    public final Map f(String str) {
        h();
        if (str == null || e(str) == null) {
            return new HashMap();
        }
        i4.b bVar = f8232f;
        List<i4.a> listA = bVar != null ? bVar.a(str) : null;
        if (listA != null) {
            HashMap map = new HashMap();
            for (i4.a aVar : listA) {
                map.put(aVar.a(), Boolean.valueOf(aVar.b()));
            }
            return map;
        }
        HashMap map2 = new HashMap();
        JSONObject jSONObjectE = e(str);
        if (jSONObjectE == null) {
            jSONObjectE = new JSONObject();
        }
        Iterator<String> itKeys = jSONObjectE.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            kotlin.jvm.internal.k.e(key, "key");
            map2.put(key, Boolean.valueOf(jSONObjectE.optBoolean(key)));
        }
        i4.b bVar2 = f8232f;
        if (bVar2 == null) {
            bVar2 = new i4.b();
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(new i4.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
        }
        bVar2.b(str, arrayList);
        f8232f = bVar2;
        return map2;
    }

    public final void h() {
        i(null);
    }
}
