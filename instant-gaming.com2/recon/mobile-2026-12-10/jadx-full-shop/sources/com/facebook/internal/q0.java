package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f8218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f8220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f8221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f8222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f8223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer[] f8224g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends e {
        @Override // com.facebook.internal.q0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // com.facebook.internal.q0.e
        public String d() {
            return "com.facebook.arstudio.player";
        }

        public Void g() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends e {
        @Override // com.facebook.internal.q0.e
        public String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // com.facebook.internal.q0.e
        public String d() {
            return "com.instagram.android";
        }

        @Override // com.facebook.internal.q0.e
        public String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends e {
        private final boolean g() {
            return com.facebook.z.m().getApplicationInfo().targetSdkVersion >= 30;
        }

        @Override // com.facebook.internal.q0.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.q0.e
        public String d() {
            return "com.facebook.katana";
        }

        @Override // com.facebook.internal.q0.e
        public void f() {
            if (g()) {
                q0.c();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends e {
        @Override // com.facebook.internal.q0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // com.facebook.internal.q0.e
        public String d() {
            return "com.facebook.orca";
        }

        public Void g() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8226c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f8227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8228b;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final f a(e eVar, int i10) {
                f fVar = new f(null);
                fVar.f8227a = eVar;
                fVar.f8228b = i10;
                return fVar;
            }

            public final f b() {
                f fVar = new f(null);
                fVar.f8228b = -1;
                return fVar;
            }

            private a() {
            }
        }

        public /* synthetic */ f(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final e c() {
            return this.f8227a;
        }

        public final int d() {
            return this.f8228b;
        }

        private f() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class g extends e {
        @Override // com.facebook.internal.q0.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.q0.e
        public String d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        q0 q0Var = new q0();
        f8218a = q0Var;
        f8219b = q0.class.getName();
        f8220c = q0Var.f();
        f8221d = q0Var.e();
        f8222e = q0Var.d();
        f8223f = new AtomicBoolean(false);
        f8224g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private q0() {
    }

    public static final Bundle A(Intent intent) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(intent, "intent");
            return !E(B(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final int B(Intent intent) {
        if (m4.a.c(q0.class)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.j.f(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return 0;
        }
    }

    public static final Bundle C(Intent resultIntent) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(resultIntent, "resultIntent");
            int iB = B(resultIntent);
            Bundle extras = resultIntent.getExtras();
            if (E(iB) && extras != null) {
                return extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
            }
            return extras;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final boolean D(Intent resultIntent) {
        if (m4.a.c(q0.class)) {
            return false;
        }
        try {
            kotlin.jvm.internal.j.f(resultIntent, "resultIntent");
            Bundle bundleS = s(resultIntent);
            return bundleS != null ? bundleS.containsKey(Constants.IPC_BUNDLE_KEY_SEND_ERROR) : resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return false;
        }
    }

    public static final boolean E(int i10) {
        if (m4.a.c(q0.class)) {
            return false;
        }
        try {
            return kotlin.collections.e.A(f8224g, Integer.valueOf(i10)) && i10 >= 20140701;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return false;
        }
    }

    public static final void F(Intent intent, String str, String str2, int i10, Bundle bundle) {
        if (m4.a.c(q0.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(intent, "intent");
            String strN = com.facebook.z.n();
            String strO = com.facebook.z.o();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i10).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", strN);
            if (!E(i10)) {
                intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
                if (!y0.e0(strO)) {
                    intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", strO);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                    return;
                }
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", str);
            y0.s0(bundle2, "app_name", strO);
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
        }
    }

    public static final void G() {
        if (m4.a.c(q0.class)) {
            return;
        }
        try {
            if (f8223f.compareAndSet(false, true)) {
                com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.internal.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.H();
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        if (m4.a.c(q0.class)) {
            return;
        }
        try {
            try {
                Iterator it = f8220c.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a(true);
                }
                f8223f.set(false);
            } catch (Throwable th) {
                f8223f.set(false);
                throw th;
            }
        } catch (Throwable th2) {
            m4.a.b(th2, q0.class);
        }
    }

    public static final Intent I(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveActivity;
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            kotlin.jvm.internal.j.e(str, "resolveInfo.activityInfo.packageName");
            if (m.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Intent J(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveService;
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveService.serviceInfo.packageName;
            kotlin.jvm.internal.j.e(str, "resolveInfo.serviceInfo.packageName");
            if (m.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final /* synthetic */ TreeSet b(q0 q0Var, e eVar) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            return q0Var.r(eVar);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            return f8219b;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    private final Map d() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d());
            List list = f8220c;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", f8221d);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final List e() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayListG = kotlin.collections.k.g(new a());
            arrayListG.addAll(f());
            return arrayListG;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final List f() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return kotlin.collections.k.g(new c(), new g());
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final String g(String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return "intent://" + str;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Uri h(e eVar) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + eVar.d() + ".provider.PlatformProvider/versions");
            kotlin.jvm.internal.j.e(uri, "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final int i(TreeSet treeSet, int i10, int[] versionSpec) {
        if (m4.a.c(q0.class)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.j.f(versionSpec, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = versionSpec.length - 1;
            Iterator itDescendingIterator = treeSet.descendingIterator();
            int iMax = -1;
            while (itDescendingIterator.hasNext()) {
                Integer fbAppVersion = (Integer) itDescendingIterator.next();
                kotlin.jvm.internal.j.e(fbAppVersion, "fbAppVersion");
                iMax = Math.max(iMax, fbAppVersion.intValue());
                while (length >= 0 && versionSpec[length] > fbAppVersion.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (versionSpec[length] == fbAppVersion.intValue()) {
                    if (length % 2 != 0) {
                        break;
                    }
                    return Math.min(iMax, i10);
                }
            }
            return -1;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return 0;
        }
    }

    public static final Bundle j(FacebookException facebookException) {
        if (m4.a.c(q0.class) || facebookException == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", facebookException.toString());
            if (!(facebookException instanceof FacebookOperationCanceledException)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Intent k(Context context, String applicationId, Collection permissions, String e2e, boolean z10, boolean z11, DefaultAudience defaultAudience, String clientState, String authType, String str, boolean z12, boolean z13, boolean z14) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            kotlin.jvm.internal.j.f(permissions, "permissions");
            kotlin.jvm.internal.j.f(e2e, "e2e");
            kotlin.jvm.internal.j.f(defaultAudience, "defaultAudience");
            kotlin.jvm.internal.j.f(clientState, "clientState");
            kotlin.jvm.internal.j.f(authType, "authType");
            b bVar = new b();
            return I(context, m(f8218a, bVar, applicationId, permissions, e2e, z11, defaultAudience, clientState, authType, false, str, z12, LoginTargetApp.INSTAGRAM, z13, z14, "", null, null, null, null, false, null, null, 3670016, null), bVar);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    private final Intent l(e eVar, String str, Collection collection, String str2, boolean z10, DefaultAudience defaultAudience, String str3, String str4, boolean z11, String str5, boolean z12, LoginTargetApp loginTargetApp, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12) {
        String strC;
        if (m4.a.c(this)) {
            return null;
        }
        if (str11 == null) {
            try {
                strC = eVar.c();
                if (strC == null) {
                    return null;
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        } else {
            strC = str11;
        }
        Intent intentPutExtra = new Intent().setClassName(eVar.d(), strC).putExtra("client_id", str);
        kotlin.jvm.internal.j.e(intentPutExtra, "Intent()\n            .se…PP_ID_KEY, applicationId)");
        intentPutExtra.putExtra("facebook_sdk_version", com.facebook.z.G());
        if (!y0.f0(collection)) {
            intentPutExtra.putExtra("scope", TextUtils.join(",", collection));
        }
        if (!y0.e0(str2)) {
            intentPutExtra.putExtra("e2e", str2);
        }
        intentPutExtra.putExtra(RemoteConfigConstants.ResponseFieldKey.STATE, str3);
        intentPutExtra.putExtra("response_type", eVar.e());
        intentPutExtra.putExtra("nonce", str6);
        intentPutExtra.putExtra("return_scopes", "true");
        if (z10) {
            intentPutExtra.putExtra("default_audience", defaultAudience.b());
        }
        intentPutExtra.putExtra("legacy_override", com.facebook.z.z());
        intentPutExtra.putExtra("auth_type", str4);
        if (z11) {
            intentPutExtra.putExtra("fail_on_logged_out", true);
        }
        intentPutExtra.putExtra("messenger_page_id", str5);
        intentPutExtra.putExtra("reset_messenger_state", z12);
        if (z13) {
            intentPutExtra.putExtra("fx_app", loginTargetApp.toString());
        }
        if (z14) {
            intentPutExtra.putExtra("skip_dedupe", true);
        }
        if (z15) {
            intentPutExtra.putExtra("force_confirmation", true);
        }
        if (str9 != null && str9.length() != 0) {
            intentPutExtra.putExtra("https_redirect_uri", str9);
        } else if (str10 != null && str10.length() != 0) {
            intentPutExtra.putExtra("intent_uri_package_target", g(str10));
        }
        if (str12 != null && str12.length() != 0) {
            intentPutExtra.putExtra("android_sso_context", str12);
        }
        return intentPutExtra;
    }

    static /* synthetic */ Intent m(q0 q0Var, e eVar, String str, Collection collection, String str2, boolean z10, DefaultAudience defaultAudience, String str3, String str4, boolean z11, String str5, boolean z12, LoginTargetApp loginTargetApp, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12, int i10, Object obj) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            return q0Var.l(eVar, str, collection, str2, z10, defaultAudience, str3, str4, z11, str5, z12, loginTargetApp, z13, z14, str6, str7, str8, str9, str10, (i10 & 524288) != 0 ? false : z15, (i10 & 1048576) != 0 ? null : str11, (i10 & 2097152) != 0 ? null : str12);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Intent n(Context context, String str, String str2, f fVar, Bundle bundle) {
        e eVarC;
        Intent intentI;
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            if (fVar == null || (eVarC = fVar.c()) == null || (intentI = I(context, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(eVarC.d()).addCategory("android.intent.category.DEFAULT"), eVarC)) == null) {
                return null;
            }
            F(intentI, str, str2, fVar.d(), bundle);
            return intentI;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Intent o(Context context) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            for (e eVar : f8220c) {
                Intent intentJ = J(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.d()).addCategory("android.intent.category.DEFAULT"), eVar);
                if (intentJ != null) {
                    return intentJ;
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Intent p(Intent requestIntent, Bundle bundle, FacebookException facebookException) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(requestIntent, "requestIntent");
            UUID uuidT = t(requestIntent);
            if (uuidT == null) {
                return null;
            }
            Intent intent = new Intent();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", B(requestIntent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", uuidT.toString());
            if (facebookException != null) {
                bundle2.putBundle(Constants.IPC_BUNDLE_KEY_SEND_ERROR, j(facebookException));
            }
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle != null) {
                intent.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
            }
            return intent;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final List q(Context context, String str, Collection collection, String str2, boolean z10, boolean z11, DefaultAudience defaultAudience, String str3, String str4, boolean z12, String str5, boolean z13, boolean z14, boolean z15, String str6, String str7, String str8, String str9, String str10, boolean z16, String str11) {
        List list;
        List list2 = null;
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            String applicationId = str;
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            Collection permissions = collection;
            kotlin.jvm.internal.j.f(permissions, "permissions");
            String e2e = str2;
            kotlin.jvm.internal.j.f(e2e, "e2e");
            DefaultAudience defaultAudience2 = defaultAudience;
            kotlin.jvm.internal.j.f(defaultAudience2, "defaultAudience");
            String clientState = str3;
            kotlin.jvm.internal.j.f(clientState, "clientState");
            String authType = str4;
            kotlin.jvm.internal.j.f(authType, "authType");
            List list3 = f8220c;
            ArrayList arrayList = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                list = list2;
                try {
                    Intent intentM = m(f8218a, (e) it.next(), applicationId, permissions, e2e, z11, defaultAudience2, clientState, authType, z12, str5, z13, LoginTargetApp.FACEBOOK, z14, z15, str6, str7, str8, str9, str10, z16, null, str11, 1048576, null);
                    if (intentM != null) {
                        arrayList2.add(intentM);
                    }
                    applicationId = str;
                    permissions = collection;
                    e2e = str2;
                    defaultAudience2 = defaultAudience;
                    clientState = str3;
                    authType = str4;
                    arrayList = arrayList2;
                    list2 = list;
                } catch (Throwable th) {
                    th = th;
                    m4.a.b(th, q0.class);
                    return list;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            list = list2;
        }
    }

    private final TreeSet r(e eVar) {
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = com.facebook.z.m().getContentResolver();
            String[] strArr = {"version"};
            Uri uriH = h(eVar);
            try {
                try {
                    providerInfoResolveContentProvider = com.facebook.z.m().getPackageManager().resolveContentProvider(eVar.d() + ".provider.PlatformProvider", 0);
                } catch (RuntimeException unused) {
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        cursorQuery = contentResolver.query(uriH, strArr, null, null, null);
                    } catch (IllegalArgumentException | NullPointerException | SecurityException unused2) {
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th2) {
                                cursor = cursorQuery;
                                th = th2;
                                if (cursor == null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            m4.a.b(th4, this);
            return null;
        }
    }

    public static final Bundle s(Intent intent) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(intent, "intent");
            if (E(B(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final UUID t(Intent intent) {
        String stringExtra;
        if (m4.a.c(q0.class) || intent == null) {
            return null;
        }
        try {
            if (E(B(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException e10) {
                    y0.m0(f8219b, "Failed to parse call ID from string: " + stringExtra, e10);
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final Bundle u(Intent resultIntent) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(resultIntent, "resultIntent");
            if (!D(resultIntent)) {
                return null;
            }
            Bundle bundleS = s(resultIntent);
            return bundleS != null ? bundleS.getBundle(Constants.IPC_BUNDLE_KEY_SEND_ERROR) : resultIntent.getExtras();
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final FacebookException v(Bundle bundle) {
        if (m4.a.c(q0.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString("error_description");
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !kotlin.text.f.A(string, "UserCanceled", true)) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    public static final f w(String action, int[] versionSpec) {
        if (m4.a.c(q0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(action, "action");
            kotlin.jvm.internal.j.f(versionSpec, "versionSpec");
            List listL = (List) f8222e.get(action);
            if (listL == null) {
                listL = kotlin.collections.k.l();
            }
            return f8218a.x(listL, versionSpec);
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return null;
        }
    }

    private final f x(List list, int[] iArr) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            G();
            if (list == null) {
                return f.f8226c.b();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                int i10 = i(eVar.b(), z(), iArr);
                if (i10 != -1) {
                    return f.f8226c.a(eVar, i10);
                }
            }
            return f.f8226c.b();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final int y(int i10) {
        if (m4.a.c(q0.class)) {
            return 0;
        }
        try {
            return f8218a.x(f8220c, new int[]{i10}).d();
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return 0;
        }
    }

    public static final int z() {
        if (m4.a.c(q0.class)) {
            return 0;
        }
        try {
            return f8224g[0].intValue();
        } catch (Throwable th) {
            m4.a.b(th, q0.class);
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TreeSet f8225a;

        /* JADX WARN: Code duplicated, block: B:12:0x0012 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:7:0x0009, B:13:0x001a, B:15:0x001e, B:17:0x0024, B:12:0x0012), top: B:22:0x0003 }] */
        public final synchronized void a(boolean z10) {
            if (z10) {
                this.f8225a = q0.b(q0.f8218a, this);
            } else {
                try {
                    TreeSet treeSet = this.f8225a;
                    if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                        this.f8225a = q0.b(q0.f8218a, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            TreeSet treeSet2 = this.f8225a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                f();
            }
        }

        public final TreeSet b() {
            TreeSet treeSet = this.f8225a;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                a(false);
            }
            return this.f8225a;
        }

        public abstract String c();

        public abstract String d();

        public String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }
    }
}
