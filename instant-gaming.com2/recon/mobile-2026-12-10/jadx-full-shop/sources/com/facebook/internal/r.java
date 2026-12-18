package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f8229a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f8230b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f8231c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f8232d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile Long f8233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile i4.b f8234f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a();
    }

    private r() {
    }

    private final JSONObject c() {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", com.facebook.z.G());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.c cVar = GraphRequest.f7260n;
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        GraphRequest graphRequestX = cVar.x(null, str, null);
        graphRequestX.G(bundle);
        JSONObject jSONObjectD = graphRequestX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public static final boolean d(String name, String str, boolean z10) {
        Boolean bool;
        kotlin.jvm.internal.j.f(name, "name");
        Map mapF = f8229a.f(str);
        return (mapF.containsKey(name) && (bool = (Boolean) mapF.get(name)) != null) ? bool.booleanValue() : z10;
    }

    private final synchronized JSONObject e(String str) {
        return (JSONObject) f8232d.get(str);
    }

    private final boolean g(Long l10) {
        return l10 != null && System.currentTimeMillis() - l10.longValue() < 3600000;
    }

    public static final synchronized void i(a aVar) {
        if (aVar != null) {
            try {
                f8231c.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        final String strN = com.facebook.z.n();
        r rVar = f8229a;
        if (rVar.g(f8233e) && rVar.e(strN) != null) {
            rVar.l();
            return;
        }
        Context contextM = com.facebook.z.m();
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        if (contextM == null) {
            return;
        }
        final SharedPreferences sharedPreferences = contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0);
        JSONObject jSONObject = null;
        String string = sharedPreferences.getString(str, null);
        if (string != null && string.length() != 0) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                y0.k0("FacebookSDK", e10);
            }
            if (jSONObject != null) {
                k(strN, jSONObject);
            }
        }
        Executor executorW = com.facebook.z.w();
        if (executorW == null) {
            return;
        }
        if (f8230b.compareAndSet(false, true)) {
            executorW.execute(new Runnable() { // from class: com.facebook.internal.p
                @Override // java.lang.Runnable
                public final void run() {
                    r.j(strN, sharedPreferences, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String applicationId, SharedPreferences sharedPreferences, String gateKeepersKey) {
        kotlin.jvm.internal.j.f(applicationId, "$applicationId");
        kotlin.jvm.internal.j.f(gateKeepersKey, "$gateKeepersKey");
        r rVar = f8229a;
        JSONObject jSONObjectC = rVar.c();
        if (jSONObjectC.length() != 0) {
            k(applicationId, jSONObjectC);
            sharedPreferences.edit().putString(gateKeepersKey, jSONObjectC.toString()).apply();
            f8233e = Long.valueOf(System.currentTimeMillis());
        }
        rVar.l();
        f8230b.set(false);
    }

    public static final synchronized JSONObject k(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        try {
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            JSONObject jSONObjectE = f8229a.e(applicationId);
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
                    y0.k0("FacebookSDK", e10);
                }
            }
            f8229a.o(applicationId, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    private final void l() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f8231c;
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
        kotlin.jvm.internal.j.f(applicationId, "applicationId");
        if (!z10 && (jSONObjectE = f8229a.e(applicationId)) != null) {
            return jSONObjectE;
        }
        JSONObject jSONObjectC = f8229a.c();
        Context contextM = com.facebook.z.m();
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        kotlin.jvm.internal.j.e(str, "format(format, *args)");
        contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectC.toString()).apply();
        return k(applicationId, jSONObjectC);
    }

    private final synchronized void o(String str, JSONObject jSONObject) {
        f8232d.put(str, jSONObject);
    }

    public final Map f(String str) {
        h();
        if (str == null || e(str) == null) {
            return new HashMap();
        }
        i4.b bVar = f8234f;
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
            kotlin.jvm.internal.j.e(key, "key");
            map2.put(key, Boolean.valueOf(jSONObjectE.optBoolean(key)));
        }
        i4.b bVar2 = f8234f;
        if (bVar2 == null) {
            bVar2 = new i4.b();
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(new i4.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
        }
        bVar2.b(str, arrayList);
        f8234f = bVar2;
        return map2;
    }

    public final void h() {
        i(null);
    }
}
