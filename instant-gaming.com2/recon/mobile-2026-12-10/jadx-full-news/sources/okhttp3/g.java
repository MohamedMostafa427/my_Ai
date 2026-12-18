package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16031b;

    public g(String scheme, Map authParams) {
        String lowerCase;
        kotlin.jvm.internal.k.f(scheme, "scheme");
        kotlin.jvm.internal.k.f(authParams, "authParams");
        this.f16030a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : authParams.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                Locale US = Locale.US;
                kotlin.jvm.internal.k.e(US, "US");
                lowerCase = str.toLowerCase(US);
                kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str2);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.k.e(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f16031b = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f16031b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                kotlin.jvm.internal.k.e(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.k.e(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public final String b() {
        return (String) this.f16031b.get("realm");
    }

    public final String c() {
        return this.f16030a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.k.a(gVar.f16030a, this.f16030a) && kotlin.jvm.internal.k.a(gVar.f16031b, this.f16031b);
    }

    public int hashCode() {
        return ((899 + this.f16030a.hashCode()) * 31) + this.f16031b.hashCode();
    }

    public String toString() {
        return this.f16030a + " authParams=" + this.f16031b;
    }
}
