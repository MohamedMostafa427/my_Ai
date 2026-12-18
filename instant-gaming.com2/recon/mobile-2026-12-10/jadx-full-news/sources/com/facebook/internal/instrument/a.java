package com.facebook.internal.instrument;

import com.facebook.GraphRequest;
import com.facebook.e0;
import com.facebook.f0;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.w0;
import com.facebook.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import j4.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8166a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f8167b;

    private a() {
    }

    public static final void b() {
        f8167b = true;
        if (z.q()) {
            f8166a.e();
        }
    }

    public static final void c(Throwable th) {
        if (!f8167b || d() || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        k.e(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            k.e(className, "it.className");
            FeatureManager.Feature featureD = FeatureManager.d(className);
            if (featureD != FeatureManager.Feature.Unknown) {
                FeatureManager.c(featureD);
                hashSet.add(featureD.toString());
            }
        }
        if (!z.q() || hashSet.isEmpty()) {
            return;
        }
        InstrumentData.a.c(new JSONArray((Collection) hashSet)).g();
    }

    public static final boolean d() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(InstrumentData instrumentData, f0 response) {
        JSONObject jSONObjectD;
        k.f(instrumentData, "$instrumentData");
        k.f(response, "response");
        try {
            if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                instrumentData.a();
            }
        } catch (JSONException unused) {
        }
    }

    public final void e() {
        if (w0.b0()) {
            return;
        }
        File[] fileArrN = i.n();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrN) {
            final InstrumentData instrumentDataD = InstrumentData.a.d(file);
            if (instrumentDataD.f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", instrumentDataD.toString());
                    GraphRequest.c cVar = GraphRequest.f7247n;
                    o oVar = o.f15013a;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{z.n()}, 1));
                    k.e(str, "format(format, *args)");
                    arrayList.add(cVar.A(null, str, jSONObject, new GraphRequest.b() { // from class: j4.a
                        @Override // com.facebook.GraphRequest.b
                        public final void a(f0 f0Var) {
                            com.facebook.internal.instrument.a.f(instrumentDataD, f0Var);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new e0(arrayList).j();
    }
}
