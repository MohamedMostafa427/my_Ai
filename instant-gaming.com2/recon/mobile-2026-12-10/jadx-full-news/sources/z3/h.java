package z3;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.c0;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f18788a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f18789b = c0.i("fb_content_ids", "fb_content_id");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f18790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile b f18791d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pattern f18793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Pattern f18794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Pattern f18795d;

        public a(int i10, Pattern pattern, Pattern pattern2, Pattern pattern3) {
            this.f18792a = i10;
            this.f18793b = pattern;
            this.f18794c = pattern2;
            this.f18795d = pattern3;
        }

        public final Pattern a() {
            return this.f18794c;
        }

        public final Pattern b() {
            return this.f18793b;
        }

        public final int c() {
            return this.f18792a;
        }

        public final Pattern d() {
            return this.f18795d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18792a == aVar.f18792a && k.a(this.f18793b, aVar.f18793b) && k.a(this.f18794c, aVar.f18794c) && k.a(this.f18795d, aVar.f18795d);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f18792a) * 31;
            Pattern pattern = this.f18793b;
            int iHashCode2 = (iHashCode + (pattern == null ? 0 : pattern.hashCode())) * 31;
            Pattern pattern2 = this.f18794c;
            int iHashCode3 = (iHashCode2 + (pattern2 == null ? 0 : pattern2.hashCode())) * 31;
            Pattern pattern3 = this.f18795d;
            return iHashCode3 + (pattern3 != null ? pattern3.hashCode() : 0);
        }

        public String toString() {
            return "CompiledRule(place=" + this.f18792a + ", keyRegex=" + this.f18793b + ", keyNegativeRegex=" + this.f18794c + ", valueRegex=" + this.f18795d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f18796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f18797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f18798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f18799d;

        public b(List rules, Set standardParams, Set set, boolean z10) {
            k.f(rules, "rules");
            k.f(standardParams, "standardParams");
            this.f18796a = rules;
            this.f18797b = standardParams;
            this.f18798c = set;
            this.f18799d = z10;
        }

        public final Set a() {
            return this.f18798c;
        }

        public final List b() {
            return this.f18796a;
        }

        public final Set c() {
            return this.f18797b;
        }

        public final boolean d() {
            return this.f18799d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return k.a(this.f18796a, bVar.f18796a) && k.a(this.f18797b, bVar.f18797b) && k.a(this.f18798c, bVar.f18798c) && this.f18799d == bVar.f18799d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int iHashCode = ((this.f18796a.hashCode() * 31) + this.f18797b.hashCode()) * 31;
            Set set = this.f18798c;
            int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
            boolean z10 = this.f18799d;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return iHashCode2 + r10;
        }

        public String toString() {
            return "VVPConfig(rules=" + this.f18796a + ", standardParams=" + this.f18797b + ", inScopeEventNames=" + this.f18798c + ", isShadowEnabled=" + this.f18799d + ')';
        }
    }

    private h() {
    }

    public static final void b() {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            f18790c = true;
            f18788a.c();
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final Pattern d(JSONObject jSONObject, String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                String raw = jSONObject.optString(str, "");
                k.e(raw, "raw");
                if (raw.length() == 0) {
                    return null;
                }
                try {
                    return Pattern.compile(raw, 2);
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Set f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (!jSONObject.has("inScopeEventNames") || jSONObject.isNull("inScopeEventNames") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("inScopeEventNames")) == null) {
                return null;
            }
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String s10 = jSONArrayOptJSONArray.optString(i10, "");
                k.e(s10, "s");
                if (s10.length() > 0) {
                    hashSet.add(s10);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final List g(JSONObject jSONObject) {
        a aVarA;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
            if (jSONArrayOptJSONArray == null) {
                return kotlin.collections.k.l();
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (aVarA = a(jSONObjectOptJSONObject)) != null) {
                    arrayList.add(aVarA);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Set h(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standardParams");
            if (jSONObjectOptJSONObject == null) {
                return c0.e();
            }
            HashSet hashSet = new HashSet();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optBoolean(next, false)) {
                    hashSet.add(next);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final void i(String eventName, Bundle bundle) {
        b bVar;
        Matcher matcher;
        String string;
        Matcher matcher2;
        Matcher matcher3;
        Matcher matcher4;
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            k.f(eventName, "eventName");
            if (f18790c && bundle != null && !bundle.isEmpty() && (bVar = f18791d) != null) {
                Set setA = bVar.a();
                if (setA == null || setA.isEmpty() || setA.contains(eventName)) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    boolean z10 = false;
                    for (a aVar : bVar.b()) {
                        int iC = aVar.c();
                        if (iC == 1) {
                            Set<String> setKeySet = bundle.keySet();
                            k.e(setKeySet, "parameters.keySet()");
                            for (String str : kotlin.collections.k.k0(setKeySet)) {
                                Object obj = bundle.get(str);
                                if (obj != null && (string = obj.toString()) != null) {
                                    Pattern patternB = aVar.b();
                                    boolean zFind = (patternB == null || (matcher4 = patternB.matcher(str)) == null) ? true : matcher4.find();
                                    Pattern patternA = aVar.a();
                                    boolean z11 = zFind && !((patternA == null || (matcher3 = patternA.matcher(str)) == null) ? false : matcher3.find());
                                    Pattern patternD = aVar.d();
                                    boolean zFind2 = (patternD == null || (matcher2 = patternD.matcher(string)) == null) ? true : matcher2.find();
                                    if (z11 && zFind2) {
                                        linkedHashSet.add(str);
                                        z10 = true;
                                    }
                                }
                            }
                        } else if (iC == 3 && aVar.b() != null && aVar.b().matcher(eventName).find()) {
                            Pattern patternA2 = aVar.a();
                            if (!((patternA2 == null || (matcher = patternA2.matcher(eventName)) == null) ? false : matcher.find())) {
                                linkedHashSet2.add("1");
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        if (!bVar.d() && !bVar.c().isEmpty()) {
                            Set<String> setKeySet2 = bundle.keySet();
                            k.e(setKeySet2, "parameters.keySet()");
                            for (String str2 : kotlin.collections.k.k0(setKeySet2)) {
                                if (!bVar.c().contains(str2)) {
                                    if (f18789b.contains(str2)) {
                                        bundle.putString(str2, "_removed_");
                                    } else {
                                        bundle.remove(str2);
                                    }
                                }
                            }
                            f18788a.j(bundle);
                        }
                        bundle.putString("vvp", "1");
                        if (linkedHashSet.isEmpty() && linkedHashSet2.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (!linkedHashSet.isEmpty()) {
                            jSONObject.put("vp_rp", new JSONArray((Collection) kotlin.collections.k.k0(linkedHashSet)));
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            jSONObject.put("vp_rp_ev", new JSONArray((Collection) kotlin.collections.k.k0(linkedHashSet2)));
                        }
                        bundle.putString("vvp_md", jSONObject.toString());
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public final a a(JSONObject ruleObj) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            k.f(ruleObj, "ruleObj");
            int iOptInt = ruleObj.optInt("place", -1);
            if (iOptInt != 1 && iOptInt != 3) {
                return null;
            }
            Pattern patternD = d(ruleObj, "keyRegex");
            Pattern patternD2 = d(ruleObj, "keyNegativeRegex");
            Pattern patternD3 = d(ruleObj, "valueRegex");
            if (patternD == null && patternD3 == null) {
                return null;
            }
            return new a(iOptInt, patternD, patternD2, patternD3);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void c() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            b bVarE = null;
            String strA = sVarV != null ? sVarV.A() : null;
            if (strA != null && strA.length() != 0) {
                bVarE = e(strA);
            }
            f18791d = bVarE;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final b e(String jsonStr) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            k.f(jsonStr, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(jsonStr);
                if (!jSONObject.optBoolean("enabled", false)) {
                    return null;
                }
                List listG = g(jSONObject);
                if (listG.isEmpty()) {
                    return null;
                }
                return new b(listG, h(jSONObject), f(jSONObject), jSONObject.optBoolean("isShadowEnabled", true));
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void j(Bundle parameters) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            k.f(parameters, "parameters");
            String string = parameters.getString("fb_content");
            if (string == null) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("id")) {
                        jSONObjectOptJSONObject.put("id", "_removed_");
                        z10 = true;
                    }
                }
                if (z10) {
                    parameters.putString("fb_content", jSONArray.toString());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
