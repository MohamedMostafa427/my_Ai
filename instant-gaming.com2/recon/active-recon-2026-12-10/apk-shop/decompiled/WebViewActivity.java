package com.instantgaming.android.Activities;

import Interface.OnScrollChangedListener;
import Model.DownloadDataFile;
import Model.Enum.LoginMethod;
import Model.Enum.WebJSQueryLiteral;
import Model.FlowType;
import Model.NetworkBroadcastReceiver;
import Model.Web.IGWebView;
import Model.Web.JSBridge;
import a.k;
import a.n;
import a.o;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.activity.e0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.p0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import c.i0;
import c.j0;
import c.l;
import c.p;
import c.q;
import c.r;
import c.s;
import c.z;
import com.facebook.FacebookException;
import com.facebook.login.t;
import com.facebook.login.u;
import com.facebook.m;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.install.InstallState;
import com.google.firebase.messaging.FirebaseMessaging;
import com.instantgaming.android.Activities.WebViewActivity;
import com.instantgaming.android.R;
import java.io.File;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.function.Supplier;
import services.ConnectivityStatusReceiver;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class WebViewActivity extends BaseActivity implements b.a, b.b, b.c, b.f {
    private BroadcastReceiver A;
    private k B;
    private p C;
    private a.c D;
    private o E;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IGWebView f12920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ProgressBar f12921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m f12922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i0 f12923m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ConnectivityStatusReceiver f12924n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Model.Web.f f12925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Model.Web.k f12926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a.d f12927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FrameLayout f12928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CoordinatorLayout f12929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SwipeRefreshLayout f12930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.play.core.appupdate.b f12931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private f6.a f12932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f12933w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private FlowType f12935y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f12936z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f12919i = "latestUpdateRequestedTime";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12934x = 0;
    private e0 F = new a(true);
    private final h.b G = registerForActivityResult(new i.d(), new h.a() { // from class: w7.r
        @Override // h.a
        public final void a(Object obj) {
            WebViewActivity.n0((Boolean) obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends e0 {
        a(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.e0
        public void d() {
            WebViewActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements b.g {
        b() {
        }

        @Override // b.g
        public void a() {
            WebViewActivity.this.W0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Toast.makeText(context.getApplicationContext(), "Download completed", 0).show();
            WebViewActivity.this.f12926p.f60i = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12942a;

        static {
            int[] iArr = new int[LoginMethod.values().length];
            f12942a = iArr;
            try {
                iArr[LoginMethod.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12942a[LoginMethod.FACEBOOK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12942a[LoginMethod.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void A0() {
        this.f12922l = m.b.a();
        t.m().y(this.f12922l, new d());
    }

    private void D0(Uri[] uriArr) {
        ValueCallback valueCallbackJ = this.f12925o.j();
        if (uriArr == null || valueCallbackJ == null) {
            return;
        }
        valueCallbackJ.onReceiveValue(uriArr);
        this.f12925o.q();
        this.f12925o.p();
    }

    private void E0(Intent intent) {
        try {
            this.f12925o.l();
            String googleIdToken = Identity.getSignInClient((Activity) this).getSignInCredentialFromIntent(intent).getGoogleIdToken();
            if (googleIdToken != null) {
                Y0(googleIdToken, LoginMethod.GOOGLE, null);
            }
        } catch (ApiException unused) {
            this.f12925o.l();
        }
    }

    private void F0(Intent intent) {
        try {
            this.f12925o.l();
            String googleIdToken = Identity.getSignInClient((Activity) this).getSignInCredentialFromIntent(intent).getGoogleIdToken();
            if (googleIdToken == null) {
                Toast.makeText(this, getString(R.string.error_please_try_again), 1).show();
                return;
            }
            this.f12920j.evaluateJavascript("validateUAGToken(\"" + googleIdToken + "\"); true;", new ValueCallback() { // from class: w7.s
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.i0((String) obj);
                }
            });
        } catch (ApiException unused) {
            this.f12925o.l();
        }
    }

    private void G0(Intent intent) {
        String action = intent.getAction();
        Uri data = intent.getData();
        Bundle extras = intent.getExtras();
        if (!"android.intent.action.VIEW".equals(action) || data == null) {
            M0(extras);
            return;
        }
        String string = data.toString();
        if (this.E.d(Uri.parse(string).getHost(), string)) {
            this.f12920j.loadUrl(string, Collections.singletonMap("Referer", getString(R.string.base_url_website)));
        }
        getIntent().setData(null);
    }

    private boolean H0() {
        String strE = this.f12933w.e("latestUpdateRequestedTime");
        if (strE == null) {
            return true;
        }
        return Instant.ofEpochMilli(Long.parseLong(strE)).isBefore(Instant.now().minus(6L, (TemporalUnit) ChronoUnit.DAYS));
    }

    private void I0(FlowType flowType) {
        this.f12935y = flowType;
        t.m().t(this, Arrays.asList(Scopes.EMAIL, "public_profile"));
    }

    private void J0() {
        this.f12920j.addJavascriptInterface(new JSBridge(this, this, this, new Supplier() { // from class: w7.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.f18016a.f12920j.getUrl();
            }
        }), "IGABridge");
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.f12920j, true);
        if (this.f12927q.c()) {
            registerForContextMenu(this.f12920j);
        }
        b bVar = new b();
        this.f12925o = new Model.Web.f(this.f12929s, this, new j0(), this.f12928r, new b.e() { // from class: w7.k
            @Override // b.e
            public final void a(int i10) {
                WebViewActivity.X(this.f18017a, i10);
            }
        }, this);
        Model.Web.k kVar = new Model.Web.k(this, this.f12925o, this.f12920j, bVar);
        this.f12926p = kVar;
        this.f12920j.setWebViewClient(kVar);
        this.f12920j.setWebChromeClient(this.f12925o);
        this.f12920j.setDownloadListener(new DownloadListener() { // from class: w7.l
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                WebViewActivity.W(this.f18018a, str, str2, str3, str4, j10);
            }
        });
        this.f12920j.setOnScrollChangedListener(new OnScrollChangedListener() { // from class: w7.m
            @Override // Interface.OnScrollChangedListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                WebViewActivity.a0(this.f18019a, view, i10, i11, i12, i13);
            }
        });
        if ((getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (h2.c.a("WEB_AUTHENTICATION")) {
            h2.a.b(this.f12920j.getSettings(), 1);
        }
    }

    private void K0() {
        new r(this).f();
    }

    private void L0() {
        Snackbar snackbarJ0 = Snackbar.j0(findViewById(R.id.frame_web_layout), getString(R.string.update_has_been_downloaded), -2);
        snackbarJ0.l0(getString(R.string.restart), new View.OnClickListener() { // from class: w7.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f18020a.f12931u.b();
            }
        });
        snackbarJ0.m0(getResources().getColor(R.color.base_color));
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) snackbarJ0.F().getLayoutParams();
        fVar.setMargins(10, 0, 10, 10);
        snackbarJ0.F().setLayoutParams(fVar);
        snackbarJ0.V();
    }

    private void M0(Bundle bundle) {
        if (bundle == null) {
            if (this.f12925o.g() != null || this.f12925o.v()) {
                return;
            }
            N0();
            return;
        }
        String string = bundle.getString(ImagesContract.URL);
        final String strA = z.a(this, bundle.getString("notification_analytics_click_id"));
        if (strA != null) {
            runOnUiThread(new Runnable() { // from class: w7.e
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.l0(this.f18010a, strA);
                }
            });
        }
        if (y9.a.a(string)) {
            N0();
            return;
        }
        if (this.E.d(Uri.parse(string).getHost(), string)) {
            this.f12920j.loadUrl(string.replaceAll("\"", ""), Collections.singletonMap("Referer", getString(R.string.base_url_website)));
        } else {
            N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        String strN = this.f12923m.n();
        boolean z10 = false;
        boolean z11 = (strN == null || strN.isEmpty()) ? false : true;
        boolean zBooleanValue = this.f12923m.i().booleanValue();
        if (z11 && this.E.e(strN)) {
            z10 = true;
        }
        if (z10 && zBooleanValue) {
            this.f12920j.loadUrl(getString(R.string.base_url_website));
        } else if (this.f12920j.getUrl() == null) {
            IGWebView iGWebView = this.f12920j;
            if (!z10) {
                strN = getString(R.string.base_url_website);
            }
            iGWebView.loadUrl(strN);
        }
    }

    private void O0() {
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.A, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), 2);
        } else {
            registerReceiver(this.A, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    private void P0() {
        this.f12933w.i(String.valueOf(Long.valueOf(System.currentTimeMillis())), "latestUpdateRequestedTime");
    }

    private void R0() {
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(getString(R.string.default_notification_channel_id), getString(R.string.default_notification_channel_name), 2));
        FirebaseMessaging.getInstance().subscribeToTopic("ig-broadcast-v2");
        FirebaseMessaging.getInstance().subscribeToTopic("ig-broadcast-v2-" + Locale.getDefault().getLanguage().toLowerCase());
        FirebaseMessaging.getInstance().unsubscribeFromTopic("ig-broadcast");
        FirebaseMessaging.getInstance().unsubscribeFromTopic("ig-broadcast-" + Locale.getDefault().getLanguage().toLowerCase());
    }

    private void S0() {
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);
        this.f12921k = progressBar;
        progressBar.setMax(100);
        this.f12921k.setProgress(0);
        this.f12921k.setVisibility(0);
    }

    private void T0(l lVar) {
        a.c cVar = this.D;
        if (cVar != null) {
            cVar.c();
        }
        a.c cVar2 = new a.c(this, lVar);
        this.D = cVar2;
        cVar2.f();
    }

    private void U0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.app_name));
        builder.setMessage(getString(R.string.back_message));
        builder.setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() { // from class: w7.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f18025a.finish();
            }
        });
        builder.setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() { // from class: w7.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                WebViewActivity.V(dialogInterface, i10);
            }
        });
        builder.show();
    }

    public static /* synthetic */ void W(WebViewActivity webViewActivity, String str, String str2, String str3, String str4, long j10) {
        webViewActivity.getClass();
        if (str.startsWith("https")) {
            webViewActivity.f12926p.f60i = new DownloadDataFile(str, str4, str3);
            new s(webViewActivity, webViewActivity.new c()).a(str, str3, str4, str.contains("?export_data=1") ? ".json" : ".pdf");
        } else if (str.startsWith("data:image")) {
            webViewActivity.f12926p.h(str);
        }
    }

    public static /* synthetic */ void X(final WebViewActivity webViewActivity, final int i10) {
        webViewActivity.getClass();
        webViewActivity.runOnUiThread(new Runnable() { // from class: w7.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f18021a.Q0(i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0(String str, LoginMethod loginMethod, String str2) {
        new q(this).h(loginMethod, str, str2 != null ? str2.trim() : null, new e());
    }

    public static /* synthetic */ void Z(WebViewActivity webViewActivity, FlowType flowType, PendingIntent pendingIntent) {
        webViewActivity.getClass();
        try {
            if (flowType == FlowType.LOGIN) {
                webViewActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), com.karumi.dexter.R.styleable.AppCompatTheme_textColorSearchUrl, null, 0, 0, 0, null);
            } else if (flowType == FlowType.TWOFA) {
                webViewActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), com.karumi.dexter.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, null, 0, 0, 0, null);
            }
        } catch (IntentSender.SendIntentException unused) {
        }
    }

    public static /* synthetic */ void a0(WebViewActivity webViewActivity, View view, int i10, int i11, int i12, int i13) {
        webViewActivity.getClass();
        IGWebView iGWebView = (IGWebView) view;
        if (webViewActivity.f12934x <= 0 || System.currentTimeMillis() - webViewActivity.f12934x >= 350) {
            return;
        }
        iGWebView.SafeScrollTo(i12, i13);
    }

    private void a1() {
        ConnectivityStatusReceiver connectivityStatusReceiver = this.f12924n;
        if (connectivityStatusReceiver != null) {
            try {
                unregisterReceiver(connectivityStatusReceiver);
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ void b0(final WebViewActivity webViewActivity) {
        webViewActivity.f12930t.setRefreshing(true);
        webViewActivity.f12920j.reload();
        new Handler().postDelayed(new Runnable() { // from class: w7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f18015a.f12930t.setRefreshing(false);
            }
        }, 2000L);
    }

    private void b1() {
        f6.a aVar;
        com.google.android.play.core.appupdate.b bVar = this.f12931u;
        if (bVar == null || (aVar = this.f12932v) == null) {
            return;
        }
        bVar.d(aVar);
    }

    public static /* synthetic */ void c0(final WebViewActivity webViewActivity, String str) {
        webViewActivity.getClass();
        if (str.contains("net::ERR_INTERNET_DISCONNECTED") || str.equals("null") || str.isEmpty()) {
            webViewActivity.runOnUiThread(new Runnable() { // from class: w7.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18014a.f12920j.reload();
                }
            });
        }
    }

    public static /* synthetic */ z7.m d0(WebViewActivity webViewActivity, l lVar) {
        webViewActivity.T0(lVar);
        return z7.m.f18844a;
    }

    public static /* synthetic */ void e0(WebViewActivity webViewActivity, InstallState installState) {
        webViewActivity.getClass();
        if (installState.c() == 11) {
            webViewActivity.L0();
        }
    }

    public static /* synthetic */ void h0(WebViewActivity webViewActivity, com.google.android.play.core.appupdate.a aVar) {
        webViewActivity.getClass();
        if (aVar.a() == 11) {
            webViewActivity.L0();
        }
    }

    public static /* synthetic */ void k0(WebViewActivity webViewActivity, com.google.android.play.core.appupdate.a aVar) {
        webViewActivity.getClass();
        if (aVar.d() == 2 && aVar.b(0) && webViewActivity.H0()) {
            try {
                webViewActivity.P0();
                webViewActivity.f12931u.e(aVar, 0, webViewActivity, 993);
            } catch (IntentSender.SendIntentException e10) {
                webViewActivity.b1();
                throw new RuntimeException(e10);
            }
        }
    }

    public static /* synthetic */ void l0(WebViewActivity webViewActivity, String str) {
        webViewActivity.getClass();
        c.a.c(webViewActivity, str, "click");
    }

    private void y0() {
        if (Build.VERSION.SDK_INT < 33 || shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS") || d0.a.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        this.G.b("android.permission.POST_NOTIFICATIONS");
    }

    private void z0() {
        Task taskC = this.f12931u.c();
        f6.a aVar = new f6.a() { // from class: w7.f
            @Override // h6.a
            public final void a(Object obj) {
                WebViewActivity.e0(this.f18012a, (InstallState) obj);
            }
        };
        this.f12932v = aVar;
        com.google.android.play.core.appupdate.b bVar = this.f12931u;
        if (bVar != null) {
            bVar.a(aVar);
        }
        taskC.addOnSuccessListener(new OnSuccessListener() { // from class: w7.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.k0(this.f18013a, (com.google.android.play.core.appupdate.a) obj);
            }
        });
    }

    public void B0(FlowType flowType) {
        this.f12935y = flowType;
        I0(flowType);
    }

    public void C0(final FlowType flowType) {
        Identity.getSignInClient((Activity) this).getSignInIntent(GetSignInIntentRequest.builder().setServerClientId(getString(R.string.google_web_client_id)).build()).addOnSuccessListener(new OnSuccessListener() { // from class: w7.d
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.Z(this.f18008a, flowType, (PendingIntent) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: w7.o
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                WebViewActivity.j0(exc);
            }
        });
    }

    public void Q0(int i10) {
        ProgressBar progressBar = this.f12921k;
        if (progressBar != null) {
            progressBar.setVisibility(0);
            this.f12921k.setProgress(i10);
            if (i10 >= 100) {
                this.f12921k.setVisibility(8);
            }
        }
    }

    public void V0(DownloadDataFile downloadDataFile) {
        Intent intent = new Intent(this, (Class<?>) ImageCodeActivity.class);
        intent.putExtra("metadata", downloadDataFile);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public void W0() {
        if (n.a(this)) {
            return;
        }
        U();
    }

    protected void Z0() {
        try {
            unregisterReceiver(this.A);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // b.f
    public void a(LoginMethod loginMethod, FlowType flowType, String str) {
        if (flowType != FlowType.LOGIN) {
            str = null;
        }
        this.f12936z = str;
        int i10 = f.f12942a[loginMethod.ordinal()];
        if (i10 == 1) {
            C0(flowType);
        } else {
            if (i10 != 2) {
                return;
            }
            B0(flowType);
        }
    }

    @Override // b.a
    public void b(boolean z10) {
        if (z10) {
            return;
        }
        W0();
    }

    @Override // b.c
    public void g() {
        this.f12934x = System.currentTimeMillis();
        this.f12920j.postDelayed(new Runnable() { // from class: w7.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f18023a.f12934x = 0L;
            }
        }, 300L);
    }

    @Override // b.b
    public void h() {
        this.f12920j.evaluateJavascript(new Model.Web.h(WebJSQueryLiteral.BODY_CONTENT_QUERY).a(), new ValueCallback() { // from class: w7.w
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                WebViewActivity.c0(this.f18026a, (String) obj);
            }
        });
    }

    @Override // b.f
    public void i(LoginMethod loginMethod, FlowType flowType) {
        a(loginMethod, flowType, null);
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f12925o.r(false);
        super.onActivityResult(i10, i11, intent);
        if (i10 == 993 && i11 != -1) {
            b1();
        }
        if (i10 == 111) {
            if (i11 == -1) {
                E0(intent);
                return;
            } else {
                Toast.makeText(this, getString(R.string.error_please_try_again), 1).show();
                return;
            }
        }
        if (i10 == 112 && i11 == -1) {
            F0(intent);
            return;
        }
        if (i10 != 154 || this.f12925o.j() == null) {
            super.onActivityResult(i10, i11, intent);
            this.f12922l.a(i10, i11, intent);
            return;
        }
        if (i11 == -1) {
            Uri uriN = this.f12925o.n();
            String strG = this.f12925o.g();
            D0(new a.f(this, uriN, strG).c(intent));
            if (intent != null && intent.getData() != null) {
                Uri data = intent.getData();
                if (data != null) {
                    D0(new Uri[]{data});
                }
            } else if (strG != null) {
                D0(new Uri[]{Uri.fromFile(new File(strG))});
            }
        } else if (i11 != 0) {
            return;
        }
        D0(new Uri[0]);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f12925o.m(Boolean.TRUE);
        if (this.f12920j.canGoBack()) {
            if (!this.f12925o.i()) {
                this.f12920j.goBack();
                return;
            } else {
                this.f12925o.onHideCustomView();
                this.f12920j.reload();
                return;
            }
        }
        if (!this.f12925o.i()) {
            U0();
        } else {
            this.f12925o.onHideCustomView();
            this.f12920j.reload();
        }
    }

    @Override // androidx.appcompat.app.c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c1();
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.erase_all_cache) {
            this.f12926p.c();
            this.f12923m.h();
        } else if (menuItem.getItemId() == R.id.erase_web_cache_only) {
            this.f12926p.c();
        }
        finish();
        startActivity(getIntent());
        return true;
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        n0.c.c(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_view);
        K0();
        this.f12929s = (CoordinatorLayout) findViewById(R.id.frame_web_layout);
        this.f12928r = (FrameLayout) findViewById(R.id.webview_frame);
        this.f12930t = (SwipeRefreshLayout) findViewById(R.id.swipe);
        this.f12920j = (IGWebView) findViewById(R.id.webview);
        this.f12927q = new a.d(this);
        this.f12924n = new ConnectivityStatusReceiver(this);
        this.f12923m = new i0(this);
        this.f12933w = new r(this);
        this.B = k.i(this);
        this.E = new o(this);
        R0();
        S0();
        J0();
        a.h.a(this);
        A0();
        G0(getIntent());
        this.f12930t.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: w7.x
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void a() {
                WebViewActivity.b0(this.f18027a);
            }
        });
        this.f12930t.setColorSchemeColors(getResources().getColor(R.color.base_color));
        y0();
        this.f12931u = com.google.android.play.core.appupdate.c.a(this);
        z0();
        getOnBackPressedDispatcher().h(this, this.F);
        c1();
        X0();
        this.A = new NetworkBroadcastReceiver();
        O0();
        p pVar = (p) new p0(this).a(p.class);
        this.C = pVar;
        pVar.f(new m8.l() { // from class: w7.y
            @Override // m8.l
            public final Object invoke(Object obj) {
                return WebViewActivity.d0(this.f18028a, (c.l) obj);
            }
        });
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        if (this.f12927q.c()) {
            contextMenu.setHeaderTitle("Debug Mode");
            contextMenu.add(0, R.id.erase_all_cache, 0, "Erase Entire App Cache");
            contextMenu.add(0, R.id.erase_web_cache_only, 0, "Erase Web Cache");
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        a.c cVar = this.D;
        if (cVar != null) {
            cVar.c();
        }
        b1();
        Z0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        G0(intent);
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, android.app.Activity
    protected void onPause() {
        a1();
        super.onPause();
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 133 && iArr.length > 0 && iArr[0] == -1) {
            Toast.makeText(this, R.string.write_permission_request_access_message, 1).show();
        }
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, android.app.Activity
    protected void onResume() {
        a.c cVar;
        super.onResume();
        p pVar = this.C;
        l lVarH = pVar != null ? pVar.h() : null;
        if (lVarH != null && !lVarH.d() && ((cVar = this.D) == null || !cVar.d())) {
            T0(lVarH);
        }
        registerReceiver(this.f12924n, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f12931u.c().addOnSuccessListener(new OnSuccessListener() { // from class: w7.t
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.h0(this.f18024a, (com.google.android.play.core.appupdate.a) obj);
            }
        });
        R0();
        c1();
        this.B.d();
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    public void onStop() {
        a1();
        super.onStop();
    }

    private void X0() {
    }

    private void c1() {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d implements com.facebook.o {
        d() {
        }

        public static /* synthetic */ void b(d dVar, String str) {
            dVar.getClass();
            WebViewActivity.this.f12920j.evaluateJavascript("validateUAGToken(\"" + str + "\"); true;", new ValueCallback() { // from class: com.instantgaming.android.Activities.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.d.c((String) obj);
                }
            });
        }

        @Override // com.facebook.o
        public void a(FacebookException facebookException) {
            WebViewActivity.this.f12925o.m(Boolean.FALSE);
            if (facebookException.getMessage() != null) {
                facebookException.getMessage();
            }
        }

        @Override // com.facebook.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(u uVar) {
            final String strL = uVar.a().l();
            if (WebViewActivity.this.f12935y == FlowType.LOGIN) {
                WebViewActivity.this.Y0(strL, LoginMethod.FACEBOOK, null);
            } else if (WebViewActivity.this.f12935y == FlowType.TWOFA) {
                WebViewActivity.this.f12925o.l();
                a.g.d();
                WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewActivity.d.b(this.f12945a, strL);
                    }
                });
            }
        }

        @Override // com.facebook.o
        public void onCancel() {
            WebViewActivity.this.f12925o.l();
        }

        public static /* synthetic */ void c(String str) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e implements b.d {
        e() {
        }

        public static /* synthetic */ void e(final e eVar, String str, final LoginMethod loginMethod) {
            WebViewActivity.this.f12925o.l();
            if (str != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(WebViewActivity.this);
                final EditText editText = new EditText(WebViewActivity.this);
                editText.setHint(str);
                builder.setMessage(str);
                builder.setView(editText);
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.instantgaming.android.Activities.i
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        WebViewActivity.e.i(this.f12955a, editText, loginMethod, dialogInterface, i10);
                    }
                });
                builder.show();
            }
        }

        public static /* synthetic */ void f(e eVar, Error error) {
            WebViewActivity.this.f12925o.l();
            WebViewActivity.this.N0();
            if (error.getMessage() != null) {
                Toast.makeText(WebViewActivity.this, error.getMessage(), 1).show();
            }
        }

        public static /* synthetic */ void h(e eVar) {
            WebViewActivity.this.f12925o.l();
            a.g.d();
            WebViewActivity.this.f12920j.evaluateJavascript(new Model.Web.h(WebJSQueryLiteral.EXECUTE_2FA_UI_JS).a(), new ValueCallback() { // from class: com.instantgaming.android.Activities.j
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.e.g((String) obj);
                }
            });
            WebViewActivity.this.f12935y = FlowType.TWOFA;
        }

        public static /* synthetic */ void i(e eVar, EditText editText, LoginMethod loginMethod, DialogInterface dialogInterface, int i10) {
            eVar.getClass();
            String string = editText.getText().toString();
            if (string.isEmpty()) {
                return;
            }
            WebViewActivity.this.Y0(null, loginMethod, string);
        }

        public static /* synthetic */ void j(e eVar, String str) {
            WebViewActivity.this.f12925o.l();
            a.g.d();
            WebViewActivity.this.f12936z = null;
            WebViewActivity.this.f12920j.reload();
        }

        @Override // b.d
        public void a() {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.f
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.e.h(this.f12949a);
                }
            });
        }

        @Override // b.d
        public void b(final String str) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.e
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.e.j(this.f12947a, str);
                }
            });
        }

        @Override // b.d
        public void c(final String str, final LoginMethod loginMethod) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.g
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.e.e(this.f12950a, str, loginMethod);
                }
            });
        }

        @Override // b.d
        public void d(final Error error) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.h
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.e.f(this.f12953a, error);
                }
            });
        }

        public static /* synthetic */ void g(String str) {
        }
    }

    public static /* synthetic */ void i0(String str) {
    }

    public static /* synthetic */ void j0(Exception exc) {
    }

    public static /* synthetic */ void n0(Boolean bool) {
    }

    public static /* synthetic */ void V(DialogInterface dialogInterface, int i10) {
    }
}
