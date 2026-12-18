package com.facebook.appevents.ml;

import a4.l;
import a8.i;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import b4.h;
import com.facebook.GraphRequest;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.w0;
import com.facebook.z;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.messaging.Constants;
import e4.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.k;
import kotlin.jvm.internal.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g;
import z3.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ModelManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ModelManager f7770a = new ModelManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f7771b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f7772c = k.o("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f7773d = k.o(DevicePublicKeyStringDef.NONE, "address", "health");

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Task {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7777a;

            static {
                int[] iArr = new int[Task.values().length];
                try {
                    iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f7777a = iArr;
            }
        }

        public final String b() {
            int i10 = a.f7777a[ordinal()];
            if (i10 == 1) {
                return "integrity_detect";
            }
            if (i10 == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final String c() {
            int i10 = a.f7777a[ordinal()];
            if (i10 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i10 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0112a f7778i = new C0112a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7782d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float[] f7783e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private File f7784f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.facebook.appevents.ml.a f7785g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Runnable f7786h;

        /* JADX INFO: renamed from: com.facebook.appevents.ml.ModelManager$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0112a {
            public /* synthetic */ C0112a(f fVar) {
                this();
            }

            private final void d(String str, int i10) {
                File[] fileArrListFiles;
                File fileA = h.a();
                if (fileA == null || (fileArrListFiles = fileA.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                String str2 = str + '_' + i10;
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    kotlin.jvm.internal.k.e(name, "name");
                    if (kotlin.text.f.L(name, str, false, 2, null) && !kotlin.text.f.L(name, str2, false, 2, null)) {
                        file.delete();
                    }
                }
            }

            private final void e(String str, String str2, l.a aVar) {
                File file = new File(h.a(), str2);
                if (str == null || file.exists()) {
                    aVar.a(file);
                } else {
                    new l(str, file, aVar).execute(new String[0]);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g(List slaves, File file) {
                kotlin.jvm.internal.k.f(slaves, "$slaves");
                kotlin.jvm.internal.k.f(file, "file");
                final com.facebook.appevents.ml.a aVarA = com.facebook.appevents.ml.a.f7788m.a(file);
                if (aVarA != null) {
                    Iterator it = slaves.iterator();
                    while (it.hasNext()) {
                        final a aVar = (a) it.next();
                        a.f7778i.e(aVar.e(), aVar.g() + '_' + aVar.h() + "_rule", new l.a() { // from class: b4.f
                            @Override // a4.l.a
                            public final void a(File file2) {
                                ModelManager.a.C0112a.h(aVar, aVarA, file2);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void h(a slave, com.facebook.appevents.ml.a aVar, File file) {
                kotlin.jvm.internal.k.f(slave, "$slave");
                kotlin.jvm.internal.k.f(file, "file");
                slave.i(aVar);
                slave.k(file);
                Runnable runnable = slave.f7786h;
                if (runnable != null) {
                    runnable.run();
                }
            }

            public final a c(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String useCase = jSONObject.getString("use_case");
                    String assetUri = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i10 = jSONObject.getInt("version_id");
                    float[] fArrD = ModelManager.d(ModelManager.f7770a, jSONObject.getJSONArray("thresholds"));
                    kotlin.jvm.internal.k.e(useCase, "useCase");
                    kotlin.jvm.internal.k.e(assetUri, "assetUri");
                    return new a(useCase, assetUri, strOptString, i10, fArrD);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void f(a master, final List slaves) {
                kotlin.jvm.internal.k.f(master, "master");
                kotlin.jvm.internal.k.f(slaves, "slaves");
                d(master.g(), master.h());
                e(master.b(), master.g() + '_' + master.h(), new l.a() { // from class: b4.e
                    @Override // a4.l.a
                    public final void a(File file) {
                        ModelManager.a.C0112a.g(slaves, file);
                    }
                });
            }

            private C0112a() {
            }
        }

        public a(String useCase, String assetUri, String str, int i10, float[] fArr) {
            kotlin.jvm.internal.k.f(useCase, "useCase");
            kotlin.jvm.internal.k.f(assetUri, "assetUri");
            this.f7779a = useCase;
            this.f7780b = assetUri;
            this.f7781c = str;
            this.f7782d = i10;
            this.f7783e = fArr;
        }

        public final String b() {
            return this.f7780b;
        }

        public final com.facebook.appevents.ml.a c() {
            return this.f7785g;
        }

        public final File d() {
            return this.f7784f;
        }

        public final String e() {
            return this.f7781c;
        }

        public final float[] f() {
            return this.f7783e;
        }

        public final String g() {
            return this.f7779a;
        }

        public final int h() {
            return this.f7782d;
        }

        public final void i(com.facebook.appevents.ml.a aVar) {
            this.f7785g = aVar;
        }

        public final a j(Runnable runnable) {
            this.f7786h = runnable;
            return this;
        }

        public final void k(File file) {
            this.f7784f = file;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7787a;

        static {
            int[] iArr = new int[Task.values().length];
            try {
                iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7787a = iArr;
        }
    }

    private ModelManager() {
    }

    public static final /* synthetic */ float[] d(ModelManager modelManager, JSONArray jSONArray) {
        if (m4.a.c(ModelManager.class)) {
            return null;
        }
        try {
            return modelManager.o(jSONArray);
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
            return null;
        }
    }

    private final void e(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    a aVarC = a.f7778i.c(jSONObject.getJSONObject(itKeys.next()));
                    if (aVarC != null) {
                        f7771b.put(aVarC.g(), aVarC);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void f() {
        if (m4.a.c(ModelManager.class)) {
            return;
        }
        try {
            w0.E0(new Runnable() { // from class: b4.b
                @Override // java.lang.Runnable
                public final void run() {
                    ModelManager.g();
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
        if (m4.a.c(ModelManager.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j10 = sharedPreferences.getLong("model_request_timestamp", 0L);
            if (!FeatureManager.g(FeatureManager.Feature.ModelRequest) || jSONObject.length() == 0 || !f7770a.n(j10)) {
                jSONObject = f7770a.k();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            ModelManager modelManager = f7770a;
            modelManager.e(jSONObject);
            modelManager.h();
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
        }
    }

    private final void h() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strB = null;
            int iMax = 0;
            for (Map.Entry entry : f7771b.entrySet()) {
                String str = (String) entry.getKey();
                a aVar = (a) entry.getValue();
                if (kotlin.jvm.internal.k.a(str, Task.MTML_APP_EVENT_PREDICTION.c())) {
                    String strB2 = aVar.b();
                    int iMax2 = Math.max(iMax, aVar.h());
                    if (FeatureManager.g(FeatureManager.Feature.SuggestedEvents) && m()) {
                        arrayList.add(aVar.j(new Runnable() { // from class: b4.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                ModelManager.i();
                            }
                        }));
                    }
                    strB = strB2;
                    iMax = iMax2;
                }
                if (kotlin.jvm.internal.k.a(str, Task.MTML_INTEGRITY_DETECT.c())) {
                    strB = aVar.b();
                    iMax = Math.max(iMax, aVar.h());
                    if (FeatureManager.g(FeatureManager.Feature.IntelligentIntegrity)) {
                        arrayList.add(aVar.j(new Runnable() { // from class: b4.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                ModelManager.j();
                            }
                        }));
                    }
                }
            }
            if (strB == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            a.f7778i.f(new a("MTML", strB, null, iMax, null), arrayList);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i() {
        if (m4.a.c(ModelManager.class)) {
            return;
        }
        try {
            e.b();
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j() {
        if (m4.a.c(ModelManager.class)) {
            return;
        }
        try {
            c.a();
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
        }
    }

    private final JSONObject k() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            GraphRequest graphRequestX = GraphRequest.f7247n.x(null, "app/model_asset", null);
            graphRequestX.G(bundle);
            JSONObject jSONObjectC = graphRequestX.k().c();
            if (jSONObjectC == null) {
                return null;
            }
            return p(jSONObjectC);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final File l(Task task) {
        if (m4.a.c(ModelManager.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(task, "task");
            a aVar = (a) f7771b.get(task.c());
            if (aVar == null) {
                return null;
            }
            return aVar.d();
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
            return null;
        }
    }

    private final boolean m() {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            Locale localeO = w0.O();
            if (localeO == null) {
                return true;
            }
            String language = localeO.getLanguage();
            kotlin.jvm.internal.k.e(language, "locale.language");
            return kotlin.text.f.R(language, "en", false, 2, null);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean n(long j10) {
        if (m4.a.c(this) || j10 == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - j10 < 259200000;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final float[] o(JSONArray jSONArray) {
        if (m4.a.c(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    kotlin.jvm.internal.k.e(string, "jsonArray.getString(i)");
                    fArr[i10] = Float.parseFloat(string);
                } catch (JSONException unused) {
                }
            }
            return fArr;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final JSONObject p(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final String[] q(Task task, float[][] denses, String[] texts) {
        com.facebook.appevents.ml.a aVarC;
        if (m4.a.c(ModelManager.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(task, "task");
            kotlin.jvm.internal.k.f(denses, "denses");
            kotlin.jvm.internal.k.f(texts, "texts");
            a aVar = (a) f7771b.get(task.c());
            if (aVar != null && (aVarC = aVar.c()) != null) {
                float[] fArrF = aVar.f();
                int length = texts.length;
                int length2 = denses[0].length;
                b4.a aVar2 = new b4.a(new int[]{length, length2});
                for (int i10 = 0; i10 < length; i10++) {
                    System.arraycopy(denses[i10], 0, aVar2.a(), i10 * length2, length2);
                }
                b4.a aVarB = aVarC.b(aVar2, texts, task.b());
                if (aVarB != null && fArrF != null && aVarB.a().length != 0 && fArrF.length != 0) {
                    int i11 = b.f7787a[task.ordinal()];
                    if (i11 == 1) {
                        return f7770a.s(aVarB, fArrF);
                    }
                    if (i11 == 2) {
                        return f7770a.r(aVarB, fArrF);
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, ModelManager.class);
            return null;
        }
    }

    private final String[] r(b4.a aVar, float[] fArr) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            r8.f fVarK = g.k(0, iB);
            ArrayList arrayList = new ArrayList(k.w(fVarK, 10));
            Iterator it = fVarK.iterator();
            while (it.hasNext()) {
                int iNextInt = ((i) it).nextInt();
                Object obj = DevicePublicKeyStringDef.NONE;
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrA[(iNextInt * iB2) + i11] >= fArr[i10]) {
                        obj = f7773d.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final String[] s(b4.a aVar, float[] fArr) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            r8.f fVarK = g.k(0, iB);
            ArrayList arrayList = new ArrayList(k.w(fVarK, 10));
            Iterator it = fVarK.iterator();
            while (it.hasNext()) {
                int iNextInt = ((i) it).nextInt();
                Object obj = "other";
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrA[(iNextInt * iB2) + i11] >= fArr[i10]) {
                        obj = f7772c.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
