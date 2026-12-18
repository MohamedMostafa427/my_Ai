package n4;

import j4.i;
import java.io.File;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0202a f15829d = new C0202a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f15832c;

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0202a {
        public /* synthetic */ C0202a(f fVar) {
            this();
        }

        private C0202a() {
        }
    }

    public a(String str) {
        this.f15832c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f15831b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l10 = this.f15832c;
        k.d(l10, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l10.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        k.e(string, "StringBuffer()\n         …)\n            .toString()");
        this.f15830a = string;
    }

    public final void a() {
        i.d(this.f15830a);
    }

    public final int b(a data) {
        k.f(data, "data");
        Long l10 = this.f15832c;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f15832c;
        if (l11 != null) {
            return k.h(l11.longValue(), jLongValue);
        }
        return 1;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l10 = this.f15832c;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            jSONObject.put("error_message", this.f15831b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.f15831b == null || this.f15832c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            i.t(this.f15830a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return super.toString();
        }
        String string = jSONObjectC.toString();
        k.e(string, "params.toString()");
        return string;
    }

    public a(File file) {
        k.f(file, "file");
        String name = file.getName();
        k.e(name, "file.name");
        this.f15830a = name;
        JSONObject jSONObjectR = i.r(name, true);
        if (jSONObjectR != null) {
            this.f15832c = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.f15831b = jSONObjectR.optString("error_message", null);
        }
    }
}
