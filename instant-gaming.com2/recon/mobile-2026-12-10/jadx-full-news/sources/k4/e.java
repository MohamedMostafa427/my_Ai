package k4;

import com.facebook.GraphRequest;
import com.facebook.f0;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.w0;
import com.facebook.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import j4.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14332a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f14333b = new AtomicBoolean(false);

    private e() {
    }

    public static final synchronized void c() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            if (f14333b.getAndSet(true)) {
                return;
            }
            if (z.q()) {
                d();
            }
            b.d();
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public static final void d() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            if (w0.b0()) {
                return;
            }
            File[] fileArrL = i.l();
            ArrayList arrayList = new ArrayList(fileArrL.length);
            for (File file : fileArrL) {
                arrayList.add(InstrumentData.a.d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                if (((InstrumentData) obj).f()) {
                    arrayList2.add(obj);
                }
            }
            final List listG0 = k.g0(arrayList2, new Comparator() { // from class: k4.c
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return e.e((InstrumentData) obj2, (InstrumentData) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = g.k(0, Math.min(listG0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listG0.get(((a8.i) it).nextInt()));
            }
            i.s("anr_reports", jSONArray, new GraphRequest.b() { // from class: k4.d
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    e.f(listG0, f0Var);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(InstrumentData instrumentData, InstrumentData o10) {
        if (m4.a.c(e.class)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.k.e(o10, "o2");
            return instrumentData.b(o10);
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(List validReports, f0 response) {
        JSONObject jSONObjectD;
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(validReports, "$validReports");
            kotlin.jvm.internal.k.f(response, "response");
            try {
                if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                    Iterator it = validReports.iterator();
                    while (it.hasNext()) {
                        ((InstrumentData) it.next()).a();
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }
}
