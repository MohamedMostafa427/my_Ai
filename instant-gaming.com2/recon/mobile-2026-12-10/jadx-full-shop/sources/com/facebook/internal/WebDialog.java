package com.facebook.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.AccessToken;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.login.LoginTargetApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class WebDialog extends Dialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f8002q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f8003r = f4.f.f13329a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile int f8004s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8005a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8006c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f8007e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WebView f8008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ProgressDialog f8009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f8010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f8011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f8012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f8015o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WindowManager.LayoutParams f8016p;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            z0.o();
            return WebDialog.f8004s;
        }

        protected final void b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && WebDialog.f8004s == 0) {
                    e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        public final WebDialog c(Context context, String str, Bundle bundle, int i10, d dVar) {
            kotlin.jvm.internal.j.f(context, "context");
            WebDialog.s(context);
            return new WebDialog(context, str, bundle, i10, LoginTargetApp.FACEBOOK, dVar, null);
        }

        public final WebDialog d(Context context, String str, Bundle bundle, int i10, LoginTargetApp targetApp, d dVar) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(targetApp, "targetApp");
            WebDialog.s(context);
            return new WebDialog(context, str, bundle, i10, targetApp, dVar, null);
        }

        public final void e(int i10) {
            if (i10 == 0) {
                i10 = WebDialog.f8003r;
            }
            WebDialog.f8004s = i10;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(url, "url");
            super.onPageFinished(view, url);
            if (!WebDialog.this.f8014n && (progressDialog = WebDialog.this.f8009i) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = WebDialog.this.f8011k;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webViewR = WebDialog.this.r();
            if (webViewR != null) {
                webViewR.setVisibility(0);
            }
            ImageView imageView = WebDialog.this.f8010j;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            WebDialog.this.f8015o = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bitmap) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(url, "url");
            y0.l0("FacebookSDK.WebDialog", "Webview loading URL: " + url);
            super.onPageStarted(view, url, bitmap);
            if (WebDialog.this.f8014n || (progressDialog = WebDialog.this.f8009i) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(description, "description");
            kotlin.jvm.internal.j.f(failingUrl, "failingUrl");
            super.onReceivedError(view, i10, description, failingUrl);
            WebDialog.this.y(new FacebookDialogException(description, i10, failingUrl));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(handler, "handler");
            kotlin.jvm.internal.j.f(error, "error");
            super.onReceivedSslError(view, handler, error);
            handler.cancel();
            WebDialog.this.y(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            int i10;
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(url, "url");
            y0.l0("FacebookSDK.WebDialog", "Redirect URL: " + url);
            String path = Uri.parse(url).getPath();
            boolean z10 = path != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", path);
            if (!kotlin.text.f.L(url, WebDialog.this.f8006c, false, 2, null)) {
                if (kotlin.text.f.L(url, "fbconnect://cancel", false, 2, null)) {
                    WebDialog.this.cancel();
                    return true;
                }
                if (!z10 && !kotlin.text.f.R(url, "touch", false, 2, null)) {
                    try {
                        WebDialog.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                return false;
            }
            Bundle bundleW = WebDialog.this.w(url);
            String string = bundleW.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (string == null) {
                string = bundleW.getString("error_type");
            }
            String string2 = bundleW.getString("error_msg");
            if (string2 == null) {
                string2 = bundleW.getString("error_message");
            }
            if (string2 == null) {
                string2 = bundleW.getString("error_description");
            }
            String string3 = bundleW.getString("error_code");
            if (string3 == null || y0.e0(string3)) {
                i10 = -1;
            } else {
                try {
                    i10 = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i10 = -1;
                }
            }
            if (y0.e0(string) && y0.e0(string2) && i10 == -1) {
                WebDialog.this.z(bundleW);
            } else if ((string == null || !(kotlin.jvm.internal.j.a(string, "access_denied") || kotlin.jvm.internal.j.a(string, "OAuthAccessDeniedException"))) && i10 != 4201) {
                WebDialog.this.y(new FacebookServiceException(new FacebookRequestError(i10, string, string2), string2));
            } else {
                WebDialog.this.cancel();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        void a(Bundle bundle, FacebookException facebookException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    final class e extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f8026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Exception[] f8027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WebDialog f8028d;

        public e(WebDialog webDialog, String action, Bundle parameters) {
            kotlin.jvm.internal.j.f(action, "action");
            kotlin.jvm.internal.j.f(parameters, "parameters");
            this.f8028d = webDialog;
            this.f8025a = action;
            this.f8026b = parameters;
            this.f8027c = new Exception[0];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String[] results, int i10, e this$0, CountDownLatch latch, com.facebook.f0 response) {
            kotlin.jvm.internal.j.f(results, "$results");
            kotlin.jvm.internal.j.f(this$0, "this$0");
            kotlin.jvm.internal.j.f(latch, "$latch");
            kotlin.jvm.internal.j.f(response, "response");
            try {
                FacebookRequestError facebookRequestErrorB = response.b();
                String str = "Error staging photo.";
                if (facebookRequestErrorB != null) {
                    String strC = facebookRequestErrorB.c();
                    if (strC != null) {
                        str = strC;
                    }
                    throw new FacebookGraphResponseException(response, str);
                }
                JSONObject jSONObjectC = response.c();
                if (jSONObjectC == null) {
                    throw new FacebookException("Error staging photo.");
                }
                String strOptString = jSONObjectC.optString("uri");
                if (strOptString == null) {
                    throw new FacebookException("Error staging photo.");
                }
                results[i10] = strOptString;
                latch.countDown();
            } catch (Exception e10) {
                this$0.f8027c[i10] = e10;
            }
        }

        protected String[] b(Void... p10) {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                if (m4.a.c(this)) {
                    return null;
                }
                try {
                    kotlin.jvm.internal.j.f(p10, "p0");
                    String[] stringArray = this.f8026b.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.f8027c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    AccessToken accessTokenE = AccessToken.f7143p.e();
                    try {
                        int length = stringArray.length;
                        for (final int i10 = 0; i10 < length; i10++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((com.facebook.d0) it.next()).cancel(true);
                                }
                                return null;
                            }
                            Uri uri = Uri.parse(stringArray[i10]);
                            if (y0.g0(uri)) {
                                strArr[i10] = uri.toString();
                                countDownLatch.countDown();
                            } else {
                                GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.internal.d1
                                    @Override // com.facebook.GraphRequest.b
                                    public final void a(com.facebook.f0 f0Var) {
                                        WebDialog.e.c(strArr, i10, this, countDownLatch, f0Var);
                                    }
                                };
                                kotlin.jvm.internal.j.e(uri, "uri");
                                concurrentLinkedQueue.add(t4.h.u(accessTokenE, uri, bVar).l());
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((com.facebook.d0) it2.next()).cancel(true);
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    m4.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
                return null;
            }
        }

        protected void d(String[] strArr) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    ProgressDialog progressDialog = this.f8028d.f8009i;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    for (Exception exc : this.f8027c) {
                        if (exc != null) {
                            this.f8028d.y(exc);
                            return;
                        }
                    }
                    if (strArr == null) {
                        this.f8028d.y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listE = kotlin.collections.e.e(strArr);
                    if (listE.contains(null)) {
                        this.f8028d.y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    y0.r0(this.f8026b, "media", new JSONArray((Collection) listE));
                    this.f8028d.f8005a = y0.g(t0.b(), com.facebook.z.z() + "/dialog/" + this.f8025a, this.f8026b).toString();
                    ImageView imageView = this.f8028d.f8010j;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f8028d.C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                if (m4.a.c(this)) {
                    return null;
                }
                try {
                    return b((Void[]) objArr);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    d((String[]) obj);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8029a;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8029a = iArr;
        }
    }

    public /* synthetic */ WebDialog(Context context, String str, Bundle bundle, int i10, LoginTargetApp loginTargetApp, d dVar, kotlin.jvm.internal.f fVar) {
        this(context, str, bundle, i10, loginTargetApp, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i10) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        final Context context = getContext();
        WebView webView = new WebView(context) { // from class: com.facebook.internal.WebDialog$setUpWebView$1
            @Override // android.webkit.WebView, android.view.View
            public void onWindowFocusChanged(boolean z10) {
                try {
                    super.onWindowFocusChanged(z10);
                } catch (NullPointerException unused) {
                }
            }
        };
        this.f8008h = webView;
        webView.setVerticalScrollBarEnabled(false);
        WebView webView2 = this.f8008h;
        if (webView2 != null) {
            webView2.setHorizontalScrollBarEnabled(false);
        }
        WebView webView3 = this.f8008h;
        if (webView3 != null) {
            webView3.setWebViewClient(new c());
        }
        WebView webView4 = this.f8008h;
        WebSettings settings = webView4 != null ? webView4.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView5 = this.f8008h;
        if (webView5 != null) {
            String str = this.f8005a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webView5.loadUrl(str);
        }
        WebView webView6 = this.f8008h;
        if (webView6 != null) {
            webView6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView7 = this.f8008h;
        if (webView7 != null) {
            webView7.setVisibility(4);
        }
        WebView webView8 = this.f8008h;
        WebSettings settings2 = webView8 != null ? webView8.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView9 = this.f8008h;
        WebSettings settings3 = webView9 != null ? webView9.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView10 = this.f8008h;
        if (webView10 != null) {
            webView10.setFocusable(true);
        }
        WebView webView11 = this.f8008h;
        if (webView11 != null) {
            webView11.setFocusableInTouchMode(true);
        }
        WebView webView12 = this.f8008h;
        if (webView12 != null) {
            webView12.setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.internal.a1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WebDialog.D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(i10, i10, i10, i10);
        linearLayout.addView(this.f8008h);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f8011k;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    private final void o() {
        ImageView imageView = new ImageView(getContext());
        this.f8010j = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.internal.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebDialog.p(this.f8088a, view);
            }
        });
        Drawable drawableF = f0.h.f(getContext().getResources(), f4.b.f13311b, null);
        ImageView imageView2 = this.f8010j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawableF);
        }
        ImageView imageView3 = this.f8010j;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(WebDialog this$0, View view) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.cancel();
    }

    private final int q(int i10, float f10, int i11, int i12) {
        double d10;
        int i13 = (int) (i10 / f10);
        if (i13 <= i11) {
            d10 = 1.0d;
        } else {
            d10 = i13 >= i12 ? 0.5d : ((((double) (i12 - i13)) / ((double) (i12 - i11))) * 0.5d) + 0.5d;
        }
        return (int) (((double) i10) * d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final void s(Context context) {
        f8002q.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(WebDialog this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.cancel();
    }

    protected final void A(String expectedRedirectUrl) {
        kotlin.jvm.internal.j.f(expectedRedirectUrl, "expectedRedirectUrl");
        this.f8006c = expectedRedirectUrl;
    }

    public final void B(d dVar) {
        this.f8007e = dVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f8007e == null || this.f8013m) {
            return;
        }
        y(new FacebookOperationCanceledException());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.f8008h;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.f8014n && (progressDialog = this.f8009i) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f8014n = false;
        Context context = getContext();
        kotlin.jvm.internal.j.e(context, "context");
        if (y0.p0(context) && (layoutParams = this.f8016p) != null) {
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Set token on onAttachedToWindow(): ");
                WindowManager.LayoutParams layoutParams2 = this.f8016p;
                sb.append(layoutParams2 != null ? layoutParams2.token : null);
                y0.l0("FacebookSDK.WebDialog", sb.toString());
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f8009i = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f8009i;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(f4.e.f13325d));
        }
        ProgressDialog progressDialog3 = this.f8009i;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f8009i;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.internal.b1
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebDialog.v(this.f8080a, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.f8011k = new FrameLayout(getContext());
        x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        o();
        if (this.f8005a != null) {
            ImageView imageView = this.f8010j;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f8011k;
        if (frameLayout != null) {
            frameLayout.addView(this.f8010j, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f8011k;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f8014n = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent event) {
        kotlin.jvm.internal.j.f(event, "event");
        if (i10 == 4) {
            WebView webView = this.f8008h;
            if (webView != null && webView != null && webView.canGoBack()) {
                WebView webView2 = this.f8008h;
                if (webView2 != null) {
                    webView2.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i10, event);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        e eVar = this.f8012l;
        if (eVar != null) {
            if ((eVar != null ? eVar.getStatus() : null) == AsyncTask.Status.PENDING) {
                e eVar2 = this.f8012l;
                if (eVar2 != null) {
                    eVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f8009i;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        x();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        e eVar = this.f8012l;
        if (eVar != null) {
            eVar.cancel(true);
            ProgressDialog progressDialog = this.f8009i;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        kotlin.jvm.internal.j.f(params, "params");
        if (params.token == null) {
            this.f8016p = params;
        }
        super.onWindowAttributesChanged(params);
    }

    protected final WebView r() {
        return this.f8008h;
    }

    protected final boolean t() {
        return this.f8013m;
    }

    protected final boolean u() {
        return this.f8015o;
    }

    public Bundle w(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleQ0 = y0.q0(uri.getQuery());
        bundleQ0.putAll(y0.q0(uri.getFragment()));
        return bundleQ0;
    }

    public final void x() {
        Object systemService = getContext().getSystemService("window");
        kotlin.jvm.internal.j.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int i12 = i10 < i11 ? i10 : i11;
        if (i10 < i11) {
            i10 = i11;
        }
        int iMin = Math.min(q(i12, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(q(i10, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(iMin, iMin2);
        }
    }

    protected final void y(Throwable th) {
        if (this.f8007e == null || this.f8013m) {
            return;
        }
        this.f8013m = true;
        FacebookException facebookException = th instanceof FacebookException ? (FacebookException) th : new FacebookException(th);
        d dVar = this.f8007e;
        if (dVar != null) {
            dVar.a(null, facebookException);
        }
        dismiss();
    }

    protected final void z(Bundle bundle) {
        d dVar = this.f8007e;
        if (dVar == null || this.f8013m) {
            return;
        }
        this.f8013m = true;
        if (dVar != null) {
            dVar.a(bundle, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    protected WebDialog(Context context, String url) {
        this(context, url, f8002q.a());
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(url, "url");
    }

    private WebDialog(Context context, String str, int i10) {
        super(context, i10 == 0 ? f8002q.a() : i10);
        this.f8006c = "fbconnect://success";
        this.f8005a = str;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f8017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8020d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f8021e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bundle f8022f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private AccessToken f8023g;

        public a(Context context, String action, Bundle bundle) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(action, "action");
            AccessToken.c cVar = AccessToken.f7143p;
            this.f8023g = cVar.e();
            if (!cVar.g()) {
                this.f8018b = y0.K(context);
            }
            b(context, action, bundle);
        }

        private final void b(Context context, String str, Bundle bundle) {
            this.f8017a = context;
            this.f8019c = str;
            if (bundle != null) {
                this.f8022f = bundle;
            } else {
                this.f8022f = new Bundle();
            }
        }

        public WebDialog a() {
            AccessToken accessToken = this.f8023g;
            if (accessToken != null) {
                Bundle bundle = this.f8022f;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken != null ? accessToken.c() : null);
                }
                Bundle bundle2 = this.f8022f;
                if (bundle2 != null) {
                    AccessToken accessToken2 = this.f8023g;
                    bundle2.putString("access_token", accessToken2 != null ? accessToken2.l() : null);
                }
            } else {
                Bundle bundle3 = this.f8022f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.f8018b);
                }
            }
            b bVar = WebDialog.f8002q;
            Context context = this.f8017a;
            if (context != null) {
                return bVar.c(context, this.f8019c, this.f8022f, this.f8020d, this.f8021e);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String c() {
            return this.f8018b;
        }

        public final Context d() {
            return this.f8017a;
        }

        public final d e() {
            return this.f8021e;
        }

        public final Bundle f() {
            return this.f8022f;
        }

        public final int g() {
            return this.f8020d;
        }

        public final a h(d dVar) {
            this.f8021e = dVar;
            return this;
        }

        public a(Context context, String str, String action, Bundle bundle) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(action, "action");
            this.f8018b = z0.n(str == null ? y0.K(context) : str, "applicationId");
            b(context, action, bundle);
        }
    }

    private WebDialog(Context context, String str, Bundle bundle, int i10, LoginTargetApp loginTargetApp, d dVar) {
        Uri uriG;
        super(context, i10 == 0 ? f8002q.a() : i10);
        this.f8006c = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = y0.Y(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f8006c = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
        bundle.putString("client_id", com.facebook.z.n());
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{com.facebook.z.G()}, 1));
        kotlin.jvm.internal.j.e(str3, "format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.f8007e = dVar;
        if (kotlin.jvm.internal.j.a(str, FirebaseAnalytics.Event.SHARE) && bundle.containsKey("media")) {
            this.f8012l = new e(this, str, bundle);
            return;
        }
        if (f.f8029a[loginTargetApp.ordinal()] == 1) {
            uriG = y0.g(t0.k(), "oauth/authorize", bundle);
        } else {
            uriG = y0.g(t0.b(), com.facebook.z.z() + "/dialog/" + str, bundle);
        }
        this.f8005a = uriG.toString();
    }
}
