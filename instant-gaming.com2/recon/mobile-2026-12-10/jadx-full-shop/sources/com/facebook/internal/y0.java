package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.appevents.internal.AppLinkManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.messaging.Constants;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f8297b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Locale f8305j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f8296a = new y0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile long f8298c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile long f8299d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile long f8300e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f8301f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile String f8302g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f8303h = "NoCarrier";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f8304i = "";

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(JSONObject jSONObject);

        void b(FacebookException facebookException);
    }

    private y0() {
    }

    public static final long A(Uri contentUri) {
        kotlin.jvm.internal.j.f(contentUri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = com.facebook.z.m().getContentResolver().query(contentUri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j10 = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j10;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    private final void A0(Context context) {
        if (kotlin.jvm.internal.j.a(f8303h, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService("phone");
                kotlin.jvm.internal.j.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                kotlin.jvm.internal.j.e(networkOperatorName, "telephonyManager.networkOperatorName");
                f8303h = networkOperatorName;
            } catch (Exception e10) {
                m0("FacebookSDK", "Failed to refresh carrier name", e10);
            }
        }
    }

    public static final Locale B() {
        Locale localeO = O();
        if (localeO != null) {
            return localeO;
        }
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.e(locale, "getDefault()");
        return locale;
    }

    private final void B0(Context context) {
        if (f8298c == -1 || System.currentTimeMillis() - f8298c >= 1800000) {
            f8298c = System.currentTimeMillis();
            C0();
            A0(context);
            D0();
            x0();
        }
    }

    private final String C() {
        AccessToken accessTokenE = AccessToken.f7143p.e();
        return (accessTokenE == null || accessTokenE.h() == null) ? "facebook" : accessTokenE.h();
    }

    private final void C0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            kotlin.jvm.internal.j.e(displayName, "tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)");
            f8301f = displayName;
            String id = timeZone.getID();
            kotlin.jvm.internal.j.e(id, "tz.id");
            f8302g = id;
        } catch (AssertionError unused) {
        } catch (Exception e10) {
            m0("FacebookSDK", "Failed to refresh timezone", e10);
        }
    }

    public static final JSONObject D() {
        if (m4.a.c(y0.class)) {
            return null;
        }
        try {
            String string = com.facebook.z.m().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e10) {
                    m0("FacebookSDK", "Failed to parse data processing options", e10);
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, y0.class);
            return null;
        }
    }

    private final void D0() {
        try {
            if (s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f8299d = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            f8299d = l(f8299d);
        } catch (Exception unused) {
        }
    }

    public static final void E0(Runnable runnable) {
        try {
            com.facebook.z.w().execute(runnable);
        } catch (Exception unused) {
        }
    }

    public static final String F(String str) {
        String strX = com.facebook.z.x();
        if (str != null) {
            if (kotlin.jvm.internal.j.a(str, "gaming")) {
                return kotlin.text.f.H(strX, "facebook.com", "fb.gg", false, 4, null);
            }
            if (kotlin.jvm.internal.j.a(str, "instagram")) {
                return kotlin.text.f.H(strX, "facebook.com", "instagram.com", false, 4, null);
            }
        }
        return strX;
    }

    public static final void F0(JSONObject params, b bVar, String str, boolean z10, Context context) throws JSONException {
        kotlin.jvm.internal.j.f(params, "params");
        kotlin.jvm.internal.j.f(context, "context");
        FeatureManager.Feature feature = FeatureManager.Feature.ServiceUpdateCompliance;
        if (!FeatureManager.g(feature)) {
            params.put("anon_id", str);
        }
        params.put("application_tracking_enabled", !z10);
        params.put("advertiser_id_collection_enabled", com.facebook.z.l());
        Boolean boolK = com.facebook.z.k();
        if (boolK != null) {
            params.put("add_to_messaging_customer_base_for_whatsapp", boolK.booleanValue() ? "1" : "0");
        }
        if (bVar != null) {
            if (FeatureManager.g(feature)) {
                f8296a.c(params, bVar, str, context);
            }
            if (bVar.o() != null) {
                if (FeatureManager.g(feature)) {
                    f8296a.d(params, bVar, context);
                } else {
                    params.put("attribution", bVar.o());
                }
            }
            if (bVar.m() != null) {
                params.put("advertiser_id", bVar.m());
                params.put("advertiser_tracking_enabled", !bVar.q());
            }
            if (!bVar.q()) {
                String strB = com.facebook.appevents.h.b();
                if (strB.length() != 0) {
                    params.put("ud", strB);
                }
            }
            if (bVar.n() != null) {
                params.put("installer_package", bVar.n());
            }
        }
        AppLinkManager.a aVar = AppLinkManager.f7778c;
        AppLinkManager appLinkManagerA = aVar.a();
        Object objI = appLinkManagerA != null ? appLinkManagerA.i("campaign_ids") : null;
        if (objI != null) {
            params.put("campaign_ids", objI);
        }
        AppLinkManager appLinkManagerA2 = aVar.a();
        Object objI2 = appLinkManagerA2 != null ? appLinkManagerA2.i("click_id") : null;
        if (objI2 != null) {
            params.put("click_id", objI2);
        }
    }

    private final GraphRequest G(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", N(C()));
        bundle.putString("access_token", str);
        GraphRequest graphRequestY = GraphRequest.f7260n.y(null, null);
        graphRequestY.G(bundle);
        graphRequestY.F(HttpMethod.GET);
        return graphRequestY;
    }

    public static final void G0(JSONObject params, Context appContext) throws JSONException {
        Locale locale;
        int i10;
        kotlin.jvm.internal.j.f(params, "params");
        kotlin.jvm.internal.j.f(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        f8296a.B0(appContext);
        String packageName = appContext.getPackageName();
        int i11 = 0;
        int i12 = -1;
        try {
            PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i12 = packageInfo.versionCode;
            f8304i = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i12);
        jSONArray.put(f8304i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().getLocales().get(0);
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        f8305j = locale;
        StringBuilder sb = new StringBuilder();
        Locale locale2 = f8305j;
        String language = locale2 != null ? locale2.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        sb.append(language);
        sb.append('_');
        Locale locale3 = f8305j;
        String country = locale3 != null ? locale3.getCountry() : null;
        sb.append(country != null ? country : "");
        jSONArray.put(sb.toString());
        jSONArray.put(f8301f);
        jSONArray.put(f8303h);
        double d10 = 0.0d;
        try {
            Object systemService = appContext.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                int i13 = displayMetrics.widthPixels;
                try {
                    i11 = displayMetrics.heightPixels;
                    d10 = displayMetrics.density;
                } catch (Exception unused3) {
                }
                i10 = i11;
                i11 = i13;
            } else {
                i10 = 0;
            }
        } catch (Exception unused4) {
        }
        jSONArray.put(i11);
        jSONArray.put(i10);
        jSONArray.put(new DecimalFormat("#.##").format(d10));
        jSONArray.put(f8296a.y0());
        jSONArray.put(f8299d);
        jSONArray.put(f8300e);
        jSONArray.put(f8302g);
        params.put("extinfo", jSONArray.toString());
    }

    public static final void H(final String accessToken, final a callback) {
        kotlin.jvm.internal.j.f(accessToken, "accessToken");
        kotlin.jvm.internal.j.f(callback, "callback");
        JSONObject jSONObjectA = s0.a(accessToken);
        if (jSONObjectA != null) {
            callback.a(jSONObjectA);
            return;
        }
        GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.internal.w0
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.f0 f0Var) {
                y0.I(callback, accessToken, f0Var);
            }
        };
        GraphRequest graphRequestG = f8296a.G(accessToken);
        graphRequestG.C(bVar);
        graphRequestG.l();
    }

    public static final String H0(byte[] bytes) {
        kotlin.jvm.internal.j.f(bytes, "bytes");
        return f8296a.U("SHA-1", bytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(a callback, String accessToken, com.facebook.f0 response) {
        kotlin.jvm.internal.j.f(callback, "$callback");
        kotlin.jvm.internal.j.f(accessToken, "$accessToken");
        kotlin.jvm.internal.j.f(response, "response");
        if (response.b() != null) {
            callback.b(response.b().e());
            return;
        }
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null) {
            throw new IllegalStateException("Required value was null.");
        }
        s0.b(accessToken, jSONObjectD);
        callback.a(response.d());
    }

    public static final String I0(String str) {
        if (str == null) {
            return null;
        }
        return f8296a.T("SHA-256", str);
    }

    public static final void J0(Parcel parcel, Map map) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final String K(Context context) {
        z0.m(context, "context");
        return com.facebook.z.n();
    }

    public static final void K0(Parcel parcel, Map map) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final Method L(Class clazz, String methodName, Class... parameterTypes) {
        kotlin.jvm.internal.j.f(clazz, "clazz");
        kotlin.jvm.internal.j.f(methodName, "methodName");
        kotlin.jvm.internal.j.f(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method M(String className, String methodName, Class... parameterTypes) {
        kotlin.jvm.internal.j.f(className, "className");
        kotlin.jvm.internal.j.f(methodName, "methodName");
        kotlin.jvm.internal.j.f(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            kotlin.jvm.internal.j.e(clazz, "clazz");
            return L(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private final String N(String str) {
        return kotlin.jvm.internal.j.a(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    public static final Locale O() {
        try {
            return com.facebook.z.m().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object P(JSONObject jsonObject, String str, String str2) throws JSONException {
        kotlin.jvm.internal.j.f(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(str2, objOpt);
        return jSONObject;
    }

    public static final String Q(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    private final String S(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        kotlin.jvm.internal.j.e(digest, "digest");
        for (byte b10 : digest) {
            sb.append(Integer.toHexString((b10 >> 4) & 15));
            sb.append(Integer.toHexString(b10 & 15));
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "builder.toString()");
        return string;
    }

    private final String T(String str, String str2) {
        byte[] bytes = str2.getBytes(u8.a.f17677b);
        kotlin.jvm.internal.j.e(bytes, "this as java.lang.String).getBytes(charset)");
        return U(str, bytes);
    }

    private final String U(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            kotlin.jvm.internal.j.e(hash, "hash");
            return S(hash, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object V(Object obj, Method method, Object... args) {
        kotlin.jvm.internal.j.f(method, "method");
        kotlin.jvm.internal.j.f(args, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean W() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.z.n()}, 1));
            kotlin.jvm.internal.j.e(str, "format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextM = com.facebook.z.m();
            PackageManager packageManager = contextM.getPackageManager();
            String packageName = contextM.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            kotlin.jvm.internal.j.e(listQueryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.j.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean X(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        return autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    public static final boolean Y(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    public static final boolean Z(Uri uri) {
        return uri != null && kotlin.text.f.A(FirebaseAnalytics.Param.CONTENT, uri.getScheme(), true);
    }

    public static final boolean a0(AccessToken accessToken) {
        return accessToken != null && kotlin.jvm.internal.j.a(accessToken, AccessToken.f7143p.e());
    }

    public static final boolean b0() {
        if (m4.a.c(y0.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectD = D();
            if (jSONObjectD == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectD.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    kotlin.jvm.internal.j.e(string, "options.getString(i)");
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.j.e(locale, "getDefault()");
                    String lowerCase = string.toLowerCase(locale);
                    kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.jvm.internal.j.a(lowerCase, "ldu")) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                m0("FacebookSDK", "Failed to check data processing restriction", e10);
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, y0.class);
            return false;
        }
    }

    private final void c(JSONObject jSONObject, b bVar, String str, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !d0(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (bVar.q()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    public static final boolean c0(Uri uri) {
        return uri != null && kotlin.text.f.A("file", uri.getScheme(), true);
    }

    private final void d(JSONObject jSONObject, b bVar, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !d0(context)) {
            jSONObject.put("attribution", bVar.o());
        } else {
            if (bVar.q()) {
                return;
            }
            jSONObject.put("attribution", bVar.o());
        }
    }

    private final boolean d0(Context context) {
        Method methodM = M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodM == null) {
            return false;
        }
        Object objV = V(null, methodM, context);
        return (objV instanceof Integer) && kotlin.jvm.internal.j.a(objV, 0);
    }

    public static final boolean e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return kotlin.jvm.internal.j.a(obj, obj2);
    }

    public static final boolean e0(String str) {
        return str == null || str.length() == 0;
    }

    public static final JSONObject f(String accessToken) {
        kotlin.jvm.internal.j.f(accessToken, "accessToken");
        JSONObject jSONObjectA = s0.a(accessToken);
        if (jSONObjectA != null) {
            return jSONObjectA;
        }
        com.facebook.f0 f0VarK = f8296a.G(accessToken).k();
        if (f0VarK.b() != null) {
            return null;
        }
        return f0VarK.d();
    }

    public static final boolean f0(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static final Uri g(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        kotlin.jvm.internal.j.e(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static final boolean g0(Uri uri) {
        if (uri != null) {
            return kotlin.text.f.A("http", uri.getScheme(), true) || kotlin.text.f.A("https", uri.getScheme(), true) || kotlin.text.f.A("fbstaging", uri.getScheme(), true);
        }
        return false;
    }

    private final void h(Context context, String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) kotlin.text.f.B0(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0])) {
            String[] strArr = (String[]) kotlin.text.f.B0(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = kotlin.jvm.internal.j.g(str3.charAt(!z10 ? i10 : length), 32) <= 0;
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
                sb.append(str3.subSequence(i10, length + 1).toString());
                sb.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb.toString());
            }
        }
        cookieManager.flush();
    }

    public static final Set h0(JSONArray jsonArray) throws JSONException {
        kotlin.jvm.internal.j.f(jsonArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            kotlin.jvm.internal.j.e(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final void i(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        try {
            y0 y0Var = f8296a;
            y0Var.h(context, "facebook.com");
            y0Var.h(context, ".facebook.com");
            y0Var.h(context, "https://facebook.com");
            y0Var.h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final List i0(JSONArray jsonArray) {
        kotlin.jvm.internal.j.f(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(jsonArray.getString(i10));
        }
        return arrayList;
    }

    public static final void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final Map j0(String str) {
        kotlin.jvm.internal.j.f(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                kotlin.jvm.internal.j.e(key, "key");
                String string = jSONObject.getString(key);
                kotlin.jvm.internal.j.e(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String k(String str, String str2) {
        return e0(str) ? str2 : str;
    }

    public static final void k0(String str, Exception exc) {
        if (!com.facebook.z.I() || str == null || exc == null) {
            return;
        }
        exc.getMessage();
    }

    private final long l(double d10) {
        return Math.round(d10 / 1.073741824E9d);
    }

    public static final void l0(String str, String str2) {
        com.facebook.z.I();
    }

    public static final HashSet m(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            kotlin.jvm.internal.j.e(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final void m0(String str, String str2, Throwable th) {
        if (com.facebook.z.I()) {
            e0(str);
        }
    }

    public static final List n(JSONArray jsonArray) {
        kotlin.jvm.internal.j.f(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jsonArray.getString(i10);
                kotlin.jvm.internal.j.e(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final String n0(Map map) {
        kotlin.jvm.internal.j.f(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str != null) {
                    jSONObject.put(str, str2);
                }
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        kotlin.jvm.internal.j.e(string, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        return string;
    }

    public static final Map o(JSONObject jsonObject) {
        kotlin.jvm.internal.j.f(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArrayNames.getString(i10);
                    kotlin.jvm.internal.j.e(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = o((JSONObject) value);
                    }
                    kotlin.jvm.internal.j.e(value, "value");
                    map.put(string, value);
                } catch (JSONException e10) {
                    m0("FacebookSDK", "Failed to convert JSONObject to HashMap", e10);
                }
            }
        }
        return map;
    }

    public static final String o0(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return f8296a.T("MD5", key);
    }

    public static final Map p(JSONObject jsonObject) {
        kotlin.jvm.internal.j.f(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            kotlin.jvm.internal.j.e(key, "key");
            String strOptString = jsonObject.optString(key);
            kotlin.jvm.internal.j.e(strOptString, "jsonObject.optString(key)");
            map.put(key, strOptString);
        }
        return map;
    }

    public static final boolean p0(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        return X(context);
    }

    public static final int q(InputStream inputStream, OutputStream outputStream) {
        kotlin.jvm.internal.j.f(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
            int i10 = 0;
            while (true) {
                int i11 = bufferedInputStream.read(bArr);
                if (i11 == -1) {
                    z7.m mVar = z7.m.f18844a;
                    j8.b.a(bufferedInputStream, null);
                    return i10;
                }
                outputStream.write(bArr, 0, i11);
                i10 += i11;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j8.b.a(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    public static final Bundle q0(String str) {
        Bundle bundle = new Bundle();
        if (!e0(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) kotlin.text.f.B0(str, new String[]{"&"}, false, 0, 6, null).toArray(new String[0])) {
                String[] strArr = (String[]) kotlin.text.f.B0(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e10) {
                    k0("FacebookSDK", e10);
                }
            }
        }
        return bundle;
    }

    public static final void r(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static final boolean r0(Bundle bundle, String str, Object obj) {
        kotlin.jvm.internal.j.f(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, ((JSONObject) obj).toString());
        return true;
    }

    private final boolean s() {
        return kotlin.jvm.internal.j.a("mounted", Environment.getExternalStorageState());
    }

    public static final void s0(Bundle b10, String str, String str2) {
        kotlin.jvm.internal.j.f(b10, "b");
        if (e0(str2)) {
            return;
        }
        b10.putString(str, str2);
    }

    public static final String t(int i10) {
        String string = new BigInteger(i10 * 5, new SecureRandom()).toString(32);
        kotlin.jvm.internal.j.e(string, "BigInteger(length * 5, r).toString(32)");
        return string;
    }

    public static final void t0(Bundle b10, String str, Uri uri) {
        kotlin.jvm.internal.j.f(b10, "b");
        if (uri != null) {
            s0(b10, str, uri.toString());
        }
    }

    public static final String u(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        kotlin.jvm.internal.j.e(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    public static final Map u0(Parcel parcel) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (string != null && string2 != null) {
                map.put(string, string2);
            }
        }
        return map;
    }

    public static final String v(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        try {
            String strO = com.facebook.z.o();
            if (strO != null) {
                return strO;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i10);
            kotlin.jvm.internal.j.e(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String v0(InputStream inputStream) {
        InputStreamReader inputStreamReader = new InputStreamReader(new BufferedInputStream(inputStream));
        try {
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[2048];
            while (true) {
                int i10 = inputStreamReader.read(cArr);
                if (i10 == -1) {
                    String string = sb.toString();
                    j8.b.a(inputStreamReader, null);
                    kotlin.jvm.internal.j.e(string, "InputStreamReader(buffer…gBuilder.toString()\n    }");
                    return string;
                }
                sb.append(cArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j8.b.a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static final String w() {
        Context contextM = com.facebook.z.m();
        try {
            PackageInfo packageInfo = contextM.getPackageManager().getPackageInfo(contextM.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static final Map w0(Parcel parcel) {
        kotlin.jvm.internal.j.f(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return map;
    }

    private final void x0() {
        try {
            if (s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f8300e = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            f8300e = l(f8300e);
        } catch (Exception unused) {
        }
    }

    public static final Date y(Bundle bundle, String str, Date dateBase) {
        long jLongValue;
        kotlin.jvm.internal.j.f(dateBase, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            jLongValue = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(dateBase.getTime() + (jLongValue * 1000));
    }

    private final int y0() {
        if (f8297b > 0) {
            return f8297b;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: com.facebook.internal.x0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return y0.z0(file, str);
                }
            });
            if (fileArrListFiles != null) {
                f8297b = fileArrListFiles.length;
            }
        } catch (Exception e10) {
            m0("FacebookSDK", "Failed to enumerate CPU cores", e10);
        }
        if (f8297b <= 0) {
            f8297b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return f8297b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    public final String E() {
        return f8302g;
    }

    public final Locale J() {
        return f8305j;
    }

    public final String R() {
        return f8304i;
    }

    public final long x() {
        return f8300e;
    }

    public final String z() {
        return f8303h;
    }
}
