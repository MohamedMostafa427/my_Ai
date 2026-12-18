package com.instantgaming.android.Activities;

import Interface.OnScrollChangedListener;
import Model.DownloadDataFile;
import Model.Enum.LoginMethod;
import Model.Enum.WebJSQueryLiteral;
import Model.FlowType;
import Model.NetworkBroadcastReceiver;
import Model.Web.IGWebView;
import Model.Web.JSBridge;
import Model.Web.j;
import a.k;
import a.n;
import a.o;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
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
import android.os.Looper;
import android.util.Base64;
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
import c.d0;
import c.l;
import c.p;
import c.q;
import c.r;
import c.s;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.instantgaming.android.Activities.WebViewActivity;
import com.instantgaming.android.Activities.Widget.NewsAppWidget;
import com.instantgaming.android.news.R;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import services.ConnectivityStatusReceiver;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class WebViewActivity extends BaseActivity implements b.a, b.b, b.c, b.f {
    private BroadcastReceiver A;
    private k B;
    private p C;
    private a.c D;
    private a.p E;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IGWebView f12904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ProgressBar f12905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m f12906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d0 f12907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ConnectivityStatusReceiver f12908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Model.Web.f f12909o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f12910p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a.d f12911q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FrameLayout f12912r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CoordinatorLayout f12913s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SwipeRefreshLayout f12914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.play.core.appupdate.b f12915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private f6.a f12916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f12917w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private FlowType f12919y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f12920z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f12903i = "latestUpdateRequestedTime";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12918x = 0;
    private e0 F = new a(true);
    private final h.b G = registerForActivityResult(new i.d(), new h.a() { // from class: w7.q
        @Override // h.a
        public final void a(Object obj) {
            WebViewActivity.n0((Boolean) obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends e0 {
        a(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.e0
        public void d() {
            WebViewActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewActivity.this.startActivity(new Intent(WebViewActivity.this, (Class<?>) WidgetOnBoardingActivity.class));
            WebViewActivity.this.f12917w.h(true, "hasSeenOnboarding");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements b.g {
        c() {
        }

        @Override // b.g
        public void a() {
            WebViewActivity.this.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Toast.makeText(context.getApplicationContext(), "Download completed", 0).show();
            WebViewActivity.this.f12910p.f59i = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12927a;

        static {
            int[] iArr = new int[LoginMethod.values().length];
            f12927a = iArr;
            try {
                iArr[LoginMethod.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12927a[LoginMethod.FACEBOOK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12927a[LoginMethod.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void A0() {
        if (Build.VERSION.SDK_INT < 33 || shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS") || d0.a.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        this.G.b("android.permission.POST_NOTIFICATIONS");
    }

    private void B0() {
        Task taskC = this.f12915u.c();
        f6.a aVar = new f6.a() { // from class: w7.f
            @Override // h6.a
            public final void a(Object obj) {
                WebViewActivity.e0(this.f17996a, (InstallState) obj);
            }
        };
        this.f12916v = aVar;
        com.google.android.play.core.appupdate.b bVar = this.f12915u;
        if (bVar != null) {
            bVar.a(aVar);
        }
        taskC.addOnSuccessListener(new OnSuccessListener() { // from class: w7.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.k0(this.f17997a, (com.google.android.play.core.appupdate.a) obj);
            }
        });
    }

    private void C0() {
        this.f12906l = m.b.a();
        t.m().y(this.f12906l, new e());
    }

    private void F0(Uri[] uriArr) {
        ValueCallback valueCallbackJ = this.f12909o.j();
        if (uriArr == null || valueCallbackJ == null) {
            return;
        }
        valueCallbackJ.onReceiveValue(uriArr);
        this.f12909o.q();
        this.f12909o.p();
    }

    private void G0(Intent intent) {
        try {
            this.f12909o.l();
            String googleIdToken = Identity.getSignInClient((Activity) this).getSignInCredentialFromIntent(intent).getGoogleIdToken();
            if (googleIdToken != null) {
                a1(googleIdToken, LoginMethod.GOOGLE, null);
            }
        } catch (ApiException unused) {
            this.f12909o.l();
        }
    }

    private void H0(Intent intent) {
        try {
            this.f12909o.l();
            String googleIdToken = Identity.getSignInClient((Activity) this).getSignInCredentialFromIntent(intent).getGoogleIdToken();
            if (googleIdToken == null) {
                Toast.makeText(this, getString(R.string.error_please_try_again), 1).show();
                return;
            }
            this.f12904j.evaluateJavascript("validateUAGToken(\"" + googleIdToken + "\"); true;", new ValueCallback() { // from class: w7.r
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.m0((String) obj);
                }
            });
        } catch (ApiException unused) {
            this.f12909o.l();
        }
    }

    private void I0(Intent intent) {
        String action = intent.getAction();
        Uri data = intent.getData();
        Bundle extras = intent.getExtras();
        if (!"android.intent.action.VIEW".equals(action) || data == null) {
            O0(extras);
            return;
        }
        String string = data.toString();
        if (this.E.d(Uri.parse(string).getHost(), string)) {
            this.f12904j.loadUrl(string, Collections.singletonMap("Referer", getString(R.string.base_url_website)));
        }
        getIntent().setData(null);
    }

    private boolean J0() {
        String strE = this.f12917w.e("latestUpdateRequestedTime");
        if (strE == null) {
            return true;
        }
        return Instant.ofEpochMilli(Long.parseLong(strE)).isBefore(Instant.now().minus(6L, (TemporalUnit) ChronoUnit.DAYS));
    }

    private void K0(FlowType flowType) {
        this.f12919y = flowType;
        t.m().t(this, Arrays.asList(Scopes.EMAIL, "public_profile"));
    }

    private void L0() {
        this.f12904j.addJavascriptInterface(new JSBridge(this, this, this), "IGABridge");
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.f12904j, true);
        if (this.f12911q.c()) {
            registerForContextMenu(this.f12904j);
        }
        c cVar = new c();
        this.f12909o = new Model.Web.f(this.f12913s, this, new c.e0(), this.f12912r, new b.e() { // from class: w7.j
            @Override // b.e
            public final void a(int i10) {
                WebViewActivity.X(this.f18000a, i10);
            }
        }, this);
        j jVar = new j(this, this.f12909o, this.f12904j, cVar);
        this.f12910p = jVar;
        this.f12904j.setWebViewClient(jVar);
        this.f12904j.setWebChromeClient(this.f12909o);
        this.f12904j.setDownloadListener(new DownloadListener() { // from class: w7.k
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                WebViewActivity.b0(this.f18001a, str, str2, str3, str4, j10);
            }
        });
        this.f12904j.setOnScrollChangedListener(new OnScrollChangedListener() { // from class: w7.l
            @Override // Interface.OnScrollChangedListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                WebViewActivity.V(this.f18002a, view, i10, i11, i12, i13);
            }
        });
        if ((getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (h2.c.a("WEB_AUTHENTICATION")) {
            h2.a.b(this.f12904j.getSettings(), 1);
        }
    }

    private void M0() {
        new r(this).f();
    }

    private void N0() {
        Snackbar snackbarJ0 = Snackbar.j0(findViewById(R.id.frame_web_layout), getString(R.string.update_has_been_downloaded), -2);
        snackbarJ0.l0(getString(R.string.restart), new View.OnClickListener() { // from class: w7.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f18003a.f12915u.b();
            }
        });
        snackbarJ0.m0(getResources().getColor(R.color.base_color));
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) snackbarJ0.F().getLayoutParams();
        fVar.setMargins(10, 0, 10, 10);
        snackbarJ0.F().setLayoutParams(fVar);
        snackbarJ0.V();
    }

    private void O0(Bundle bundle) {
        if (bundle == null) {
            if (this.f12909o.g() != null || this.f12909o.v()) {
                return;
            }
            P0();
            return;
        }
        String string = bundle.getString(ImagesContract.URL);
        final String string2 = bundle.getString("urlAnalytics");
        if (string2 != null) {
            runOnUiThread(new Runnable() { // from class: w7.e
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.l0(this.f17994a, string2);
                }
            });
        }
        if (y9.a.a(string)) {
            P0();
            return;
        }
        if (this.E.d(Uri.parse(string).getHost(), string)) {
            this.f12904j.loadUrl(string.replaceAll("\"", ""), Collections.singletonMap("Referer", getString(R.string.base_url_website)));
        } else {
            P0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        String strN = this.f12907m.n();
        boolean z10 = (strN == null || strN.isEmpty()) ? false : true;
        boolean zBooleanValue = this.f12907m.i().booleanValue();
        if (z10 && zBooleanValue) {
            this.f12904j.loadUrl(getString(R.string.base_url_website));
        } else if (this.f12904j.getUrl() == null) {
            IGWebView iGWebView = this.f12904j;
            if (!z10) {
                strN = getString(R.string.base_url_website);
            }
            iGWebView.loadUrl(strN);
        }
    }

    private void Q0() {
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.A, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), 2);
        } else {
            registerReceiver(this.A, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    private void R0() {
        this.f12917w.i(String.valueOf(Long.valueOf(System.currentTimeMillis())), "latestUpdateRequestedTime");
    }

    private void T0() {
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(getString(R.string.default_notification_channel_id), getString(R.string.default_notification_channel_name), 2));
        FirebaseMessaging.getInstance().subscribeToTopic("news-broadcast");
        FirebaseMessaging.getInstance().subscribeToTopic("news-broadcast-" + Locale.getDefault().getLanguage().toLowerCase());
    }

    private void U0() {
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);
        this.f12905k = progressBar;
        progressBar.setMax(100);
        this.f12905k.setProgress(0);
        this.f12905k.setVisibility(0);
    }

    public static /* synthetic */ void V(WebViewActivity webViewActivity, View view, int i10, int i11, int i12, int i13) {
        webViewActivity.getClass();
        IGWebView iGWebView = (IGWebView) view;
        if (webViewActivity.f12918x <= 0 || System.currentTimeMillis() - webViewActivity.f12918x >= 350) {
            return;
        }
        iGWebView.SafeScrollTo(i12, i13);
    }

    private void V0(l lVar) {
        a.c cVar = this.D;
        if (cVar != null) {
            cVar.c();
        }
        a.c cVar2 = new a.c(this, lVar);
        this.D = cVar2;
        cVar2.f();
    }

    private void W0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.app_name));
        builder.setMessage(getString(R.string.back_message));
        builder.setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() { // from class: w7.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f18008a.finish();
            }
        });
        builder.setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() { // from class: w7.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                WebViewActivity.j0(dialogInterface, i10);
            }
        });
        builder.show();
    }

    public static /* synthetic */ void X(final WebViewActivity webViewActivity, final int i10) {
        webViewActivity.getClass();
        webViewActivity.runOnUiThread(new Runnable() { // from class: w7.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f18004a.S0(i10);
            }
        });
    }

    public static /* synthetic */ void Z(final WebViewActivity webViewActivity) {
        webViewActivity.f12914t.setRefreshing(true);
        webViewActivity.f12904j.reload();
        new Handler().postDelayed(new Runnable() { // from class: w7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f17999a.f12914t.setRefreshing(false);
            }
        }, 2000L);
    }

    private void Z0() {
        if (this.f12917w.c("hasSeenOnboarding")) {
            this.f12917w.h(true, "hasSeenOnboarding");
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new b(), 1000L);
        }
    }

    public static /* synthetic */ void a0(final WebViewActivity webViewActivity, String str) {
        webViewActivity.getClass();
        if (str.contains("net::ERR_INTERNET_DISCONNECTED") || str.equals("null") || str.isEmpty()) {
            webViewActivity.runOnUiThread(new Runnable() { // from class: w7.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17998a.f12904j.reload();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(String str, LoginMethod loginMethod, String str2) {
        new q(this).h(loginMethod, str, str2 != null ? str2.trim() : null, new f());
    }

    public static /* synthetic */ void b0(WebViewActivity webViewActivity, String str, String str2, String str3, String str4, long j10) {
        webViewActivity.getClass();
        if (!str.startsWith("https")) {
            if (str.startsWith("data:image")) {
                webViewActivity.f12910p.h(str);
            }
        } else {
            webViewActivity.f12910p.f59i = new DownloadDataFile(str, str4, str3);
            if (o.a(webViewActivity, 134)) {
                new s(webViewActivity, webViewActivity.new d()).a(str, str3, str4, str.contains("?export_data=1") ? ".json" : ".pdf");
            } else {
                webViewActivity.f12910p.f59i = null;
            }
        }
    }

    public static /* synthetic */ z7.m c0(WebViewActivity webViewActivity, l lVar) {
        webViewActivity.V0(lVar);
        return z7.m.f18828a;
    }

    private void c1() {
        ConnectivityStatusReceiver connectivityStatusReceiver = this.f12908n;
        if (connectivityStatusReceiver != null) {
            try {
                unregisterReceiver(connectivityStatusReceiver);
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ void d0(WebViewActivity webViewActivity, FlowType flowType, PendingIntent pendingIntent) {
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

    private void d1() {
        f6.a aVar;
        com.google.android.play.core.appupdate.b bVar = this.f12915u;
        if (bVar == null || (aVar = this.f12916v) == null) {
            return;
        }
        bVar.d(aVar);
    }

    public static /* synthetic */ void e0(WebViewActivity webViewActivity, InstallState installState) {
        webViewActivity.getClass();
        if (installState.c() == 11) {
            webViewActivity.N0();
        }
    }

    private void e1() {
        Context applicationContext = getApplicationContext();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(applicationContext);
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(applicationContext, (Class<?>) NewsAppWidget.class));
        Intent intent = new Intent(this, (Class<?>) NewsAppWidget.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", appWidgetIds);
        sendBroadcast(intent);
        appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetIds, R.id.news_widget_list);
    }

    public static /* synthetic */ void i0(WebViewActivity webViewActivity, com.google.android.play.core.appupdate.a aVar) {
        webViewActivity.getClass();
        if (aVar.a() == 11) {
            webViewActivity.N0();
        }
    }

    public static /* synthetic */ void k0(WebViewActivity webViewActivity, com.google.android.play.core.appupdate.a aVar) {
        webViewActivity.getClass();
        if (aVar.d() == 2 && aVar.b(0) && webViewActivity.J0()) {
            try {
                webViewActivity.R0();
                webViewActivity.f12915u.e(aVar, 0, webViewActivity, 993);
            } catch (IntentSender.SendIntentException e10) {
                webViewActivity.d1();
                throw new RuntimeException(e10);
            }
        }
    }

    public static /* synthetic */ void l0(WebViewActivity webViewActivity, String str) {
        webViewActivity.getClass();
        c.a.a(webViewActivity, str, "click");
    }

    public void D0(FlowType flowType) {
        this.f12919y = flowType;
        K0(flowType);
    }

    public void E0(final FlowType flowType) {
        Identity.getSignInClient((Activity) this).getSignInIntent(GetSignInIntentRequest.builder().setServerClientId(getString(R.string.google_web_client_id)).build()).addOnSuccessListener(new OnSuccessListener() { // from class: w7.d
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.d0(this.f17992a, flowType, (PendingIntent) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: w7.o
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                WebViewActivity.f0(exc);
            }
        });
    }

    public void S0(int i10) {
        ProgressBar progressBar = this.f12905k;
        if (progressBar != null) {
            progressBar.setVisibility(0);
            this.f12905k.setProgress(i10);
            if (i10 >= 100) {
                this.f12905k.setVisibility(8);
            }
        }
    }

    public void X0(DownloadDataFile downloadDataFile) {
        Intent intent = new Intent(this, (Class<?>) ImageCodeActivity.class);
        intent.putExtra("metadata", downloadDataFile);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public void Y0() {
        if (n.a(this)) {
            return;
        }
        U();
    }

    @Override // b.f
    public void a(LoginMethod loginMethod, FlowType flowType, String str) {
        if (flowType != FlowType.LOGIN) {
            str = null;
        }
        this.f12920z = str;
        int i10 = g.f12927a[loginMethod.ordinal()];
        if (i10 == 1) {
            E0(flowType);
        } else {
            if (i10 != 2) {
                return;
            }
            D0(flowType);
        }
    }

    @Override // b.a
    public void b(boolean z10) {
        if (z10) {
            return;
        }
        Y0();
    }

    protected void b1() {
        try {
            unregisterReceiver(this.A);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // b.c
    public void g() {
        this.f12918x = System.currentTimeMillis();
        this.f12904j.postDelayed(new Runnable() { // from class: w7.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f18006a.f12918x = 0L;
            }
        }, 300L);
    }

    @Override // b.b
    public void h() {
        this.f12904j.evaluateJavascript(new Model.Web.g(WebJSQueryLiteral.BODY_CONTENT_QUERY).a(), new ValueCallback() { // from class: w7.v
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                WebViewActivity.a0(this.f18009a, (String) obj);
            }
        });
    }

    @Override // b.f
    public void i(LoginMethod loginMethod, FlowType flowType) {
        a(loginMethod, flowType, null);
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f12909o.r(false);
        super.onActivityResult(i10, i11, intent);
        if (i10 == 993 && i11 != -1) {
            d1();
        }
        if (i10 == 111) {
            if (i11 == -1) {
                G0(intent);
                return;
            } else {
                Toast.makeText(this, getString(R.string.error_please_try_again), 1).show();
                return;
            }
        }
        if (i10 == 112 && i11 == -1) {
            H0(intent);
            return;
        }
        if (i10 != 154 || this.f12909o.j() == null) {
            super.onActivityResult(i10, i11, intent);
            this.f12906l.a(i10, i11, intent);
            return;
        }
        if (i11 == -1) {
            Uri uriN = this.f12909o.n();
            String strG = this.f12909o.g();
            F0(new a.f(this, uriN, strG).c(intent));
            if (intent != null && intent.getData() != null) {
                Uri data = intent.getData();
                if (data != null) {
                    F0(new Uri[]{data});
                }
            } else if (strG != null) {
                F0(new Uri[]{Uri.fromFile(new File(strG))});
            }
        } else if (i11 != 0) {
            return;
        }
        F0(new Uri[0]);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f12909o.m(Boolean.TRUE);
        if (this.f12904j.canGoBack()) {
            if (!this.f12909o.i()) {
                this.f12904j.goBack();
                return;
            } else {
                this.f12909o.onHideCustomView();
                this.f12904j.reload();
                return;
            }
        }
        if (!this.f12909o.i()) {
            W0();
        } else {
            this.f12909o.onHideCustomView();
            this.f12904j.reload();
        }
    }

    @Override // androidx.appcompat.app.c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e1();
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.erase_all_cache) {
            this.f12910p.c();
            this.f12907m.h();
        } else if (menuItem.getItemId() == R.id.erase_web_cache_only) {
            this.f12910p.c();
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
        M0();
        this.f12913s = (CoordinatorLayout) findViewById(R.id.frame_web_layout);
        this.f12912r = (FrameLayout) findViewById(R.id.webview_frame);
        this.f12914t = (SwipeRefreshLayout) findViewById(R.id.swipe);
        this.f12904j = (IGWebView) findViewById(R.id.webview);
        this.f12911q = new a.d(this);
        this.f12908n = new ConnectivityStatusReceiver(this);
        this.f12907m = new d0(this);
        this.f12917w = new r(this);
        this.B = k.i(this);
        this.E = new a.p(this);
        T0();
        U0();
        L0();
        a.h.a(this);
        C0();
        I0(getIntent());
        this.f12914t.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: w7.w
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void a() {
                WebViewActivity.Z(this.f18010a);
            }
        });
        this.f12914t.setColorSchemeColors(getResources().getColor(R.color.base_color));
        A0();
        this.f12915u = com.google.android.play.core.appupdate.c.a(this);
        B0();
        getOnBackPressedDispatcher().h(this, this.F);
        e1();
        Z0();
        this.A = new NetworkBroadcastReceiver();
        Q0();
        p pVar = (p) new p0(this).a(p.class);
        this.C = pVar;
        pVar.f(new m8.l() { // from class: w7.x
            @Override // m8.l
            public final Object invoke(Object obj) {
                return WebViewActivity.c0(this.f18011a, (c.l) obj);
            }
        });
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        if (this.f12911q.c()) {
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
        d1();
        b1();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        I0(intent);
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, android.app.Activity
    protected void onPause() {
        c1();
        super.onPause();
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 133) {
            if (iArr.length <= 0 || iArr[0] != -1) {
                return;
            }
            Toast.makeText(this, R.string.write_permission_request_access_message, 1).show();
            return;
        }
        if (i10 == 134 && iArr.length > 0 && iArr[0] == -1) {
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
            V0(lVarH);
        }
        registerReceiver(this.f12908n, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f12915u.c().addOnSuccessListener(new OnSuccessListener() { // from class: w7.s
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                WebViewActivity.i0(this.f18007a, (com.google.android.play.core.appupdate.a) obj);
            }
        });
        T0();
        e1();
        this.B.d();
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    public void onStop() {
        c1();
        super.onStop();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e implements com.facebook.o {
        e() {
        }

        public static /* synthetic */ void b(e eVar, String str) {
            eVar.getClass();
            WebViewActivity.this.f12904j.evaluateJavascript("validateUAGToken(\"" + str + "\"); true;", new ValueCallback() { // from class: com.instantgaming.android.Activities.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.e.c((String) obj);
                }
            });
        }

        @Override // com.facebook.o
        public void a(FacebookException facebookException) {
            WebViewActivity.this.f12909o.m(Boolean.FALSE);
            if (facebookException.getMessage() != null) {
                facebookException.getMessage();
            }
        }

        @Override // com.facebook.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(u uVar) {
            final String strL = uVar.a().l();
            if (WebViewActivity.this.f12919y == FlowType.LOGIN) {
                WebViewActivity.this.a1(strL, LoginMethod.FACEBOOK, null);
            } else if (WebViewActivity.this.f12919y == FlowType.TWOFA) {
                WebViewActivity.this.f12909o.l();
                a.g.d();
                WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewActivity.e.b(this.f12928a, strL);
                    }
                });
            }
        }

        @Override // com.facebook.o
        public void onCancel() {
            WebViewActivity.this.f12909o.l();
        }

        public static /* synthetic */ void c(String str) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f implements b.d {
        f() {
        }

        public static /* synthetic */ void e(final f fVar, String str, final LoginMethod loginMethod) {
            WebViewActivity.this.f12909o.l();
            if (str != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(WebViewActivity.this);
                final EditText editText = new EditText(WebViewActivity.this);
                editText.setHint(str);
                builder.setMessage(str);
                builder.setView(editText);
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.instantgaming.android.Activities.g
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        WebViewActivity.f.i(this.f12938a, editText, loginMethod, dialogInterface, i10);
                    }
                });
                builder.show();
            }
        }

        public static /* synthetic */ void f(f fVar, Error error) {
            WebViewActivity.this.f12909o.l();
            WebViewActivity.this.P0();
            if (error.getMessage() != null) {
                Toast.makeText(WebViewActivity.this, error.getMessage(), 1).show();
            }
        }

        public static /* synthetic */ void h(f fVar) {
            WebViewActivity.this.f12909o.l();
            a.g.d();
            WebViewActivity.this.f12904j.evaluateJavascript(new Model.Web.g(WebJSQueryLiteral.EXECUTE_2FA_UI_JS).a(), new ValueCallback() { // from class: com.instantgaming.android.Activities.h
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewActivity.f.g((String) obj);
                }
            });
            WebViewActivity.this.f12919y = FlowType.TWOFA;
        }

        public static /* synthetic */ void i(f fVar, EditText editText, LoginMethod loginMethod, DialogInterface dialogInterface, int i10) {
            fVar.getClass();
            String string = editText.getText().toString();
            if (string.isEmpty()) {
                return;
            }
            WebViewActivity.this.a1(null, loginMethod, string);
        }

        public static /* synthetic */ void j(f fVar, String str) {
            WebViewActivity.this.f12909o.l();
            a.g.d();
            String strJ = WebViewActivity.this.f12907m.j() == null ? "en" : WebViewActivity.this.f12907m.j();
            String string = WebViewActivity.this.getString(R.string.host_service_auth_api);
            String str2 = WebViewActivity.this.f12920z;
            boolean z10 = (str2 == null || str2.isEmpty()) ? false : true;
            WebViewActivity.this.f12920z = null;
            String str3 = new Uri.Builder().scheme("https").authority("news.instant-gaming.com").appendPath(strJ).appendPath("api").appendPath("authentication").appendPath(FirebaseAnalytics.Event.LOGIN).build().toString() + "?sso_token=" + Uri.encode(str);
            if (z10) {
                str3 = str3 + "&redirectTo=" + Uri.encode("b:" + Base64.encodeToString(str2.getBytes(StandardCharsets.UTF_8), 3));
            }
            String strEncode = Uri.encode("b:" + Base64.encodeToString(str3.getBytes(StandardCharsets.UTF_8), 3), "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~");
            WebViewActivity.this.f12904j.loadUrl(Uri.parse(string).buildUpon().clearQuery().encodedQuery("redirect=" + strEncode).build().toString());
        }

        @Override // b.d
        public void a() {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.d
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.f.h(this.f12932a);
                }
            });
        }

        @Override // b.d
        public void b(final String str) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.c
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.f.j(this.f12930a, str);
                }
            });
        }

        @Override // b.d
        public void c(final String str, final LoginMethod loginMethod) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.e
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.f.e(this.f12933a, str, loginMethod);
                }
            });
        }

        @Override // b.d
        public void d(final Error error) {
            WebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.instantgaming.android.Activities.f
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewActivity.f.f(this.f12936a, error);
                }
            });
        }

        public static /* synthetic */ void g(String str) {
        }
    }

    public static /* synthetic */ void f0(Exception exc) {
    }

    public static /* synthetic */ void m0(String str) {
    }

    public static /* synthetic */ void n0(Boolean bool) {
    }

    public static /* synthetic */ void j0(DialogInterface dialogInterface, int i10) {
    }
}
