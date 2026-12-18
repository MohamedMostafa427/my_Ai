package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16047b;

    public g(String scheme, Map authParams) {
        String lowerCase;
        kotlin.jvm.internal.j.f(scheme, "scheme");
        kotlin.jvm.internal.j.f(authParams, "authParams");
        this.f16046a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : authParams.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                Locale US = Locale.US;
                kotlin.jvm.internal.j.e(US, "US");
                lowerCase = str.toLowerCase(US);
                kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str2);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.j.e(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f16047b = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f16047b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                kotlin.jvm.internal.j.e(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.j.e(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public final String b() {
        return (String) this.f16047b.get("realm");
    }

    public final String c() {
        return this.f16046a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.j.a(gVar.f16046a, this.f16046a) && kotlin.jvm.internal.j.a(gVar.f16047b, this.f16047b);
    }

    public int hashCode() {
        return ((899 + this.f16046a.hashCode()) * 31) + this.f16047b.hashCode();
    }

    public String toString() {
        return this.f16046a + " authParams=" + this.f16047b;
    }
}
