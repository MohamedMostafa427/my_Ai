package e4;

import android.util.Patterns;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.collections.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13096a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map f13097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f13098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f13099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static JSONObject f13100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f13101f;

    private a() {
    }

    public static final float[] a(JSONObject viewHierarchy, String appName) {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(viewHierarchy, "viewHierarchy");
            kotlin.jvm.internal.j.f(appName, "appName");
            if (!f13101f) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            try {
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.j.e(locale, "getDefault()");
                String lowerCase = appName.toLowerCase(locale);
                kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                JSONObject jSONObjectOptJSONObject = viewHierarchy.optJSONObject("view");
                kotlin.jvm.internal.j.c(jSONObjectOptJSONObject);
                JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.toString());
                String screenName = viewHierarchy.optString("screenname");
                JSONArray jSONArray = new JSONArray();
                a aVar = f13096a;
                aVar.j(jSONObject, jSONArray);
                aVar.m(fArr, aVar.i(jSONObject));
                JSONObject jSONObjectB = aVar.b(jSONObject);
                if (jSONObjectB == null) {
                    return null;
                }
                kotlin.jvm.internal.j.e(screenName, "screenName");
                String string = jSONObject.toString();
                kotlin.jvm.internal.j.e(string, "viewTree.toString()");
                aVar.m(fArr, aVar.h(jSONObjectB, jSONArray, screenName, string, lowerCase));
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    private final JSONObject b(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                kotlin.jvm.internal.j.e(jSONObject2, "children.getJSONObject(i)");
                JSONObject jSONObjectB = b(jSONObject2);
                if (jSONObjectB != null) {
                    return jSONObjectB;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
        return null;
    }

    public static final String c(String buttonText, String activityName, String appName) {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(buttonText, "buttonText");
            kotlin.jvm.internal.j.f(activityName, "activityName");
            kotlin.jvm.internal.j.f(appName, "appName");
            String str = appName + " | " + activityName + ", " + buttonText;
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale, "getDefault()");
            String lowerCase = str.toLowerCase(locale);
            kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public static final void d(File file) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            try {
                f13100e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f13100e = new JSONObject(new String(bArr, u8.a.f17677b));
                f13097b = w.k(z7.g.a("ENGLISH", "1"), z7.g.a("GERMAN", "2"), z7.g.a("SPANISH", "3"), z7.g.a("JAPANESE", "4"));
                f13098c = w.k(z7.g.a("VIEW_CONTENT", "0"), z7.g.a("SEARCH", "1"), z7.g.a("ADD_TO_CART", "2"), z7.g.a("ADD_TO_WISHLIST", "3"), z7.g.a("INITIATE_CHECKOUT", "4"), z7.g.a("ADD_PAYMENT_INFO", "5"), z7.g.a("PURCHASE", "6"), z7.g.a("LEAD", "7"), z7.g.a("COMPLETE_REGISTRATION", "8"));
                f13099d = w.k(z7.g.a("BUTTON_TEXT", "1"), z7.g.a("PAGE_TITLE", "2"), z7.g.a("RESOLVED_DOCUMENT_LINK", "3"), z7.g.a("BUTTON_ID", "4"));
                f13101f = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final boolean e(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return ((jSONObject.optInt("classtypebitmask") & 1) << 5) > 0;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final boolean f() {
        if (m4.a.c(a.class)) {
            return false;
        }
        try {
            return f13101f;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return false;
        }
    }

    private final boolean g(String[] strArr, String[] strArr2) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (kotlin.text.f.R(str2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float f10;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            int length = jSONArray.length();
            float f11 = 1.0f;
            fArr[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                int i11 = 0;
                while (i11 < length2) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    f10 = f11;
                    try {
                        kotlin.jvm.internal.j.e(jSONObject2, "siblings.getJSONObject(i)");
                        if (e(jSONObject2)) {
                            fArr[9] = fArr[9] + f10;
                        }
                        i11++;
                        f11 = f10;
                    } catch (JSONException unused) {
                    }
                }
            } catch (JSONException unused2) {
            }
            f10 = f11;
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            n(jSONObject, sb2, sb);
            String string = sb.toString();
            kotlin.jvm.internal.j.e(string, "hintSB.toString()");
            String string2 = sb2.toString();
            kotlin.jvm.internal.j.e(string2, "textSB.toString()");
            fArr[15] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[16] = l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[17] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? f10 : 0.0f;
            fArr[18] = kotlin.text.f.R(str2, "password", false, 2, null) ? f10 : 0.0f;
            fArr[19] = k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? f10 : 0.0f;
            fArr[20] = k("(?i)(sign in)|login|signIn", str2) ? f10 : 0.0f;
            fArr[21] = k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? f10 : 0.0f;
            fArr[22] = l("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[24] = l("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[25] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? f10 : 0.0f;
            fArr[27] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? f10 : 0.0f;
            fArr[28] = l("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[29] = l("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? f10 : 0.0f;
            return fArr;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final float[] i(JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            kotlin.jvm.internal.j.e(strOptString, "node.optString(TEXT_KEY)");
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale, "getDefault()");
            String lowerCase = strOptString.toLowerCase(locale);
            kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strOptString2 = jSONObject.optString("hint");
            kotlin.jvm.internal.j.e(strOptString2, "node.optString(HINT_KEY)");
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale2, "getDefault()");
            String lowerCase2 = strOptString2.toLowerCase(locale2);
            kotlin.jvm.internal.j.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            String strOptString3 = jSONObject.optString("classname");
            kotlin.jvm.internal.j.e(strOptString3, "node.optString(CLASS_NAME_KEY)");
            Locale locale3 = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale3, "getDefault()");
            String lowerCase3 = strOptString3.toLowerCase(locale3);
            kotlin.jvm.internal.j.e(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (g(new String[]{"$", "amount", FirebaseAnalytics.Param.PRICE, "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (g(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (g(new String[]{FirebaseAnalytics.Event.SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 2 || iOptInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (kotlin.text.f.R(lowerCase3, "checkbox", false, 2, null)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (kotlin.text.f.R(lowerCase3, "radio", false, 2, null) && kotlin.text.f.R(lowerCase3, "button", false, 2, null)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                kotlin.jvm.internal.j.c(jSONArrayOptJSONArray);
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    kotlin.jvm.internal.j.e(jSONObject2, "childViews.getJSONObject(i)");
                    m(fArr, i(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final boolean j(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z10;
        if (m4.a.c(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            kotlin.jvm.internal.j.c(jSONArrayOptJSONArray);
            int length = jSONArrayOptJSONArray.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                }
                if (jSONArrayOptJSONArray.getJSONObject(i10).optBoolean("is_interacted")) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            boolean z11 = z10;
            JSONArray jSONArray2 = new JSONArray();
            if (z10) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i11));
                }
                return z11;
            }
            int length3 = jSONArrayOptJSONArray.length();
            for (int i12 = 0; i12 < length3; i12++) {
                JSONObject child = jSONArrayOptJSONArray.getJSONObject(i12);
                kotlin.jvm.internal.j.e(child, "child");
                if (j(child, jSONArray)) {
                    jSONArray2.put(child);
                    z11 = true;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z11;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean k(String str, String str2) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean l(String str, String str2, String str3, String str4) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (m4.a.c(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = f13100e;
            String strOptString = null;
            Map map = null;
            strOptString = null;
            strOptString = null;
            strOptString = null;
            strOptString = null;
            if (jSONObject == null) {
                kotlin.jvm.internal.j.u("rules");
                jSONObject = null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
            if (jSONObjectOptJSONObject3 != null) {
                Map map2 = f13097b;
                if (map2 == null) {
                    kotlin.jvm.internal.j.u("languageInfo");
                    map2 = null;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject((String) map2.get(str));
                if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("rulesForEvent")) != null) {
                    Map map3 = f13098c;
                    if (map3 == null) {
                        kotlin.jvm.internal.j.u("eventInfo");
                        map3 = null;
                    }
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject((String) map3.get(str2));
                    if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("positiveRules")) != null) {
                        Map map4 = f13099d;
                        if (map4 == null) {
                            kotlin.jvm.internal.j.u("textTypeInfo");
                        } else {
                            map = map4;
                        }
                        strOptString = jSONObjectOptJSONObject2.optString((String) map.get(str3));
                    }
                }
            }
            if (strOptString == null) {
                return false;
            }
            return k(strOptString, str4);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final void m(float[] fArr, float[] fArr2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                fArr[i10] = fArr[i10] + fArr2[i10];
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void n(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            kotlin.jvm.internal.j.e(strOptString, "view.optString(TEXT_KEY, \"\")");
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale, "getDefault()");
            String lowerCase = strOptString.toLowerCase(locale);
            kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strOptString2 = jSONObject.optString("hint", "");
            kotlin.jvm.internal.j.e(strOptString2, "view.optString(HINT_KEY, \"\")");
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.j.e(locale2, "getDefault()");
            String lowerCase2 = strOptString2.toLowerCase(locale2);
            kotlin.jvm.internal.j.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject currentChildView = jSONArrayOptJSONArray.getJSONObject(i10);
                    kotlin.jvm.internal.j.e(currentChildView, "currentChildView");
                    n(currentChildView, sb, sb2);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
