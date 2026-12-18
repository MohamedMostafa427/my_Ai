package com.facebook.internal.instrument;

import android.os.Build;
import com.facebook.internal.w0;
import j4.i;
import java.io.File;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class InstrumentData {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f8148h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Type f8150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONArray f8151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f8154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f8155g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Type {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f8163a;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.Analysis.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.AnrReport.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.CrashReport.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Type.CrashShield.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Type.ThreadCheck.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f8163a = iArr;
            }
        }

        public final String b() {
            int i10 = a.f8163a[ordinal()];
            if (i10 == 1) {
                return "analysis_log_";
            }
            if (i10 == 2) {
                return "anr_log_";
            }
            if (i10 == 3) {
                return "crash_log_";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i10 = a.f8163a[ordinal()];
            if (i10 == 1) {
                return "Analysis";
            }
            if (i10 == 2) {
                return "AnrReport";
            }
            if (i10 == 3) {
                return "CrashReport";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8164a = new a();

        private a() {
        }

        public static final InstrumentData a(String str, String str2) {
            return new InstrumentData(str, str2, (f) null);
        }

        public static final InstrumentData b(Throwable th, Type t10) {
            k.f(t10, "t");
            return new InstrumentData(th, t10, (f) null);
        }

        public static final InstrumentData c(JSONArray features) {
            k.f(features, "features");
            return new InstrumentData(features, (f) null);
        }

        public static final InstrumentData d(File file) {
            k.f(file, "file");
            return new InstrumentData(file, (f) null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Type b(String str) {
            if (kotlin.text.f.L(str, "crash_log_", false, 2, null)) {
                return Type.CrashReport;
            }
            if (kotlin.text.f.L(str, "shield_log_", false, 2, null)) {
                return Type.CrashShield;
            }
            if (kotlin.text.f.L(str, "thread_check_log_", false, 2, null)) {
                return Type.ThreadCheck;
            }
            if (kotlin.text.f.L(str, "analysis_log_", false, 2, null)) {
                return Type.Analysis;
            }
            return kotlin.text.f.L(str, "anr_log_", false, 2, null) ? Type.AnrReport : Type.Unknown;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8165a;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.Analysis.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.AnrReport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.CrashReport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.CrashShield.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.ThreadCheck.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f8165a = iArr;
        }
    }

    public /* synthetic */ InstrumentData(File file, f fVar) {
        this(file);
    }

    private final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.f8151c;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l10 = this.f8155g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.f8152d;
            if (str != null) {
                jSONObject.put("app_version", str);
            }
            Long l10 = this.f8155g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            String str2 = this.f8153e;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.f8154f;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            Type type = this.f8150b;
            if (type != null) {
                jSONObject.put("type", type);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject e() {
        Type type = this.f8150b;
        int i10 = type == null ? -1 : c.f8165a[type.ordinal()];
        if (i10 == 1) {
            return c();
        }
        if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            return d();
        }
        return null;
    }

    public final void a() {
        i.d(this.f8149a);
    }

    public final int b(InstrumentData data) {
        k.f(data, "data");
        Long l10 = this.f8155g;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f8155g;
        if (l11 != null) {
            return k.h(l11.longValue(), jLongValue);
        }
        return 1;
    }

    public final boolean f() {
        Type type = this.f8150b;
        int i10 = type == null ? -1 : c.f8165a[type.ordinal()];
        if (i10 == 1) {
            return (this.f8151c == null || this.f8155g == null) ? false : true;
        }
        if (i10 != 2) {
            return ((i10 != 3 && i10 != 4 && i10 != 5) || this.f8154f == null || this.f8155g == null) ? false : true;
        }
        return (this.f8154f == null || this.f8153e == null || this.f8155g == null) ? false : true;
    }

    public final void g() {
        if (f()) {
            i.t(this.f8149a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectE = e();
        if (jSONObjectE == null) {
            String string = new JSONObject().toString();
            k.e(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObjectE.toString();
        k.e(string2, "params.toString()");
        return string2;
    }

    public /* synthetic */ InstrumentData(String str, String str2, f fVar) {
        this(str, str2);
    }

    public /* synthetic */ InstrumentData(Throwable th, Type type, f fVar) {
        this(th, type);
    }

    public /* synthetic */ InstrumentData(JSONArray jSONArray, f fVar) {
        this(jSONArray);
    }

    private InstrumentData(JSONArray jSONArray) {
        this.f8150b = Type.Analysis;
        this.f8155g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f8151c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.f8155g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        k.e(string, "StringBuffer()\n         …)\n            .toString()");
        this.f8149a = string;
    }

    private InstrumentData(Throwable th, Type type) {
        this.f8150b = type;
        this.f8152d = w0.w();
        this.f8153e = i.e(th);
        this.f8154f = i.h(th);
        this.f8155g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(type.b());
        stringBuffer.append(String.valueOf(this.f8155g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        k.e(string, "StringBuffer().append(t.…ppend(\".json\").toString()");
        this.f8149a = string;
    }

    private InstrumentData(String str, String str2) {
        this.f8150b = Type.AnrReport;
        this.f8152d = w0.w();
        this.f8153e = str;
        this.f8154f = str2;
        this.f8155g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.f8155g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        k.e(string, "StringBuffer()\n         …)\n            .toString()");
        this.f8149a = string;
    }

    private InstrumentData(File file) {
        String name = file.getName();
        k.e(name, "file.name");
        this.f8149a = name;
        this.f8150b = f8148h.b(name);
        JSONObject jSONObjectR = i.r(this.f8149a, true);
        if (jSONObjectR != null) {
            this.f8155g = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.f8152d = jSONObjectR.optString("app_version", null);
            this.f8153e = jSONObjectR.optString("reason", null);
            this.f8154f = jSONObjectR.optString("callstack", null);
            this.f8151c = jSONObjectR.optJSONArray("feature_names");
        }
    }
}
