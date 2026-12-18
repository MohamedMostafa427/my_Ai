package l4;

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
import kotlin.collections.k;
import kotlin.jvm.internal.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15470b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f15471c = c.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f15472d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f15473a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private final void d() {
            if (w0.b0()) {
                return;
            }
            File[] fileArrP = i.p();
            ArrayList arrayList = new ArrayList(fileArrP.length);
            for (File file : fileArrP) {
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
            final List listG0 = k.g0(arrayList2, new Comparator() { // from class: l4.a
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return c.a.e((InstrumentData) obj2, (InstrumentData) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = g.k(0, Math.min(listG0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listG0.get(((a8.i) it).nextInt()));
            }
            i.s("crash_reports", jSONArray, new GraphRequest.b() { // from class: l4.b
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    c.a.f(listG0, f0Var);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int e(InstrumentData instrumentData, InstrumentData o10) {
            kotlin.jvm.internal.k.e(o10, "o2");
            return instrumentData.b(o10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(List validReports, f0 response) {
            JSONObject jSONObjectD;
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
        }

        public final synchronized void c() {
            try {
                if (z.q()) {
                    d();
                }
                if (c.f15472d != null) {
                    String unused = c.f15471c;
                } else {
                    c.f15472d = new c(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(c.f15472d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, f fVar) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t10, Throwable e10) {
        kotlin.jvm.internal.k.f(t10, "t");
        kotlin.jvm.internal.k.f(e10, "e");
        if (i.j(e10)) {
            com.facebook.internal.instrument.a.c(e10);
            InstrumentData.a.b(e10, InstrumentData.Type.CrashReport).g();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f15473a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t10, e10);
        }
    }

    private c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f15473a = uncaughtExceptionHandler;
    }
}
