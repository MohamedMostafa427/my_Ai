package n4;

import com.facebook.internal.k0;
import j4.i;
import java.io.File;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0203a f15845d = new C0203a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f15848c;

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0203a {
        public /* synthetic */ C0203a(f fVar) {
            this();
        }

        private C0203a() {
        }
    }

    public a(String str) {
        this.f15848c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f15847b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l10 = this.f15848c;
        j.d(l10, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l10.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        j.e(string, "StringBuffer()\n         …)\n            .toString()");
        this.f15846a = string;
    }

    public final void a() {
        i.d(this.f15846a);
    }

    public final int b(a data) {
        j.f(data, "data");
        Long l10 = this.f15848c;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f15848c;
        if (l11 != null) {
            return j.h(l11.longValue(), jLongValue);
        }
        return 1;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l10 = this.f15848c;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            jSONObject.put("error_message", this.f15847b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.f15847b == null || this.f15848c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            i.t(this.f15846a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return super.toString();
        }
        String string = jSONObjectC.toString();
        j.e(string, "params.toString()");
        return string;
    }

    public a(File file) {
        j.f(file, "file");
        String name = file.getName();
        j.e(name, "file.name");
        this.f15846a = name;
        JSONObject jSONObjectR = i.r(name, true);
        if (jSONObjectR != null) {
            this.f15848c = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.f15847b = k0.a(jSONObjectR, "error_message");
        }
    }
}
