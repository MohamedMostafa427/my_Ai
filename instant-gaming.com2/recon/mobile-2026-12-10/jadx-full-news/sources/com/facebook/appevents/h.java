package com.facebook.appevents;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Patterns;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.c0;
import kotlin.jvm.internal.k;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f7601c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f7599a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7600b = h.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f7602d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f7603e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap f7604f = new ConcurrentHashMap();

    private h() {
    }

    public static final String b() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            if (!f7602d.get()) {
                f7599a.d();
            }
            HashMap map = new HashMap();
            map.putAll(f7603e);
            map.putAll(f7599a.c());
            return w0.n0(map);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    private final Map c() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set setB = s3.d.f17282d.b();
            for (String str : f7604f.keySet()) {
                if (setB.contains(str)) {
                    map.put(str, f7604f.get(str));
                }
            }
            return map;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final synchronized void d() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f7602d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(z.m());
            k.e(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
            f7601c = defaultSharedPreferences;
            SharedPreferences sharedPreferences = null;
            if (defaultSharedPreferences == null) {
                k.u("sharedPreferences");
                defaultSharedPreferences = null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences2 = f7601c;
            if (sharedPreferences2 == null) {
                k.u("sharedPreferences");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            f7603e.putAll(w0.j0(string));
            f7604f.putAll(w0.j0(string2));
            atomicBoolean.set(true);
            return;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return;
        }
        throw th;
    }

    public static final void e() {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            if (f7602d.get()) {
                return;
            }
            f7599a.d();
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final String f(String str, String str2) {
        String strSubstring;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = k.g(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String lowerCase = str2.subSequence(i10, length + 1).toString().toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if (k.a("em", str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    return "";
                }
            } else {
                if (k.a("ph", str)) {
                    return new Regex("[^0-9]").d(lowerCase, "");
                }
                if (k.a("ge", str)) {
                    if (lowerCase.length() > 0) {
                        strSubstring = lowerCase.substring(0, 1);
                        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = "";
                    }
                    return (k.a("f", strSubstring) || k.a("m", strSubstring)) ? strSubstring : "";
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final void g(Map ud) {
        String[] strArr;
        List listE;
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            k.f(ud, "ud");
            if (!f7602d.get()) {
                f7599a.d();
            }
            for (Map.Entry entry : ud.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                h hVar = f7599a;
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = k.g(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String strI0 = w0.I0(hVar.f(str, str2.subSequence(i10, length + 1).toString()));
                ConcurrentHashMap concurrentHashMap = f7604f;
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 == null || (listE = new Regex(",").e(str3, 0)) == null || (strArr = (String[]) listE.toArray(new String[0])) == null) {
                        strArr = new String[0];
                    }
                    Set setG = c0.g(Arrays.copyOf(strArr, strArr.length));
                    if (setG.contains(strI0)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (strArr.length == 0) {
                        sb.append(strI0);
                    } else if (strArr.length < 5) {
                        sb.append(str3);
                        sb.append(",");
                        sb.append(strI0);
                    } else {
                        for (int i11 = 1; i11 < 5; i11++) {
                            sb.append(strArr[i11]);
                            sb.append(",");
                        }
                        sb.append(strI0);
                        setG.remove(strArr[0]);
                    }
                    f7604f.put(str, sb.toString());
                } else {
                    concurrentHashMap.put(str, strI0);
                }
            }
            f7599a.h("com.facebook.appevents.UserDataStore.internalUserData", w0.n0(f7604f));
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final void h(final String str, final String str2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            z.w().execute(new Runnable() { // from class: r3.f0
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.h.i(str, str2);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(String key, String value) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            k.f(key, "$key");
            k.f(value, "$value");
            if (!f7602d.get()) {
                f7599a.d();
            }
            SharedPreferences sharedPreferences = f7601c;
            if (sharedPreferences == null) {
                k.u("sharedPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString(key, value).apply();
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }
}
