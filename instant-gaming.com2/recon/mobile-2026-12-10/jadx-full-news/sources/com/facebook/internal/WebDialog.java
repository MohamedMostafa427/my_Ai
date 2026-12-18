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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class WebDialog extends Dialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f7989q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f7990r = f4.f.f13312a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile int f7991s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7992a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7993c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f7994e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WebView f7995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ProgressDialog f7996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f7997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f7998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f7999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8001n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f8002o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WindowManager.LayoutParams f8003p;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            x0.o();
            return WebDialog.f7991s;
        }

        protected final void b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && WebDialog.f7991s == 0) {
                    e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        public final WebDialog c(Context context, String str, Bundle bundle, int i10, d dVar) {
            kotlin.jvm.internal.k.f(context, "context");
            WebDialog.s(context);
            return new WebDialog(context, str, bundle, i10, LoginTargetApp.FACEBOOK, dVar, null);
        }

        public final WebDialog d(Context context, String str, Bundle bundle, int i10, LoginTargetApp targetApp, d dVar) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(targetApp, "targetApp");
            WebDialog.s(context);
            return new WebDialog(context, str, bundle, i10, targetApp, dVar, null);
        }

        public final void e(int i10) {
            if (i10 == 0) {
                i10 = WebDialog.f7990r;
            }
            WebDialog.f7991s = i10;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(url, "url");
            super.onPageFinished(view, url);
            if (!WebDialog.this.f8001n && (progressDialog = WebDialog.this.f7996i) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = WebDialog.this.f7998k;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webViewR = WebDialog.this.r();
            if (webViewR != null) {
                webViewR.setVisibility(0);
            }
            ImageView imageView = WebDialog.this.f7997j;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            WebDialog.this.f8002o = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bitmap) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(url, "url");
            w0.l0("FacebookSDK.WebDialog", "Webview loading URL: " + url);
            super.onPageStarted(view, url, bitmap);
            if (WebDialog.this.f8001n || (progressDialog = WebDialog.this.f7996i) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(description, "description");
            kotlin.jvm.internal.k.f(failingUrl, "failingUrl");
            super.onReceivedError(view, i10, description, failingUrl);
            WebDialog.this.y(new FacebookDialogException(description, i10, failingUrl));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(handler, "handler");
            kotlin.jvm.internal.k.f(error, "error");
            super.onReceivedSslError(view, handler, error);
            handler.cancel();
            WebDialog.this.y(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            int i10;
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(url, "url");
            w0.l0("FacebookSDK.WebDialog", "Redirect URL: " + url);
            Uri uri = Uri.parse(url);
            boolean z10 = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            if (!kotlin.text.f.L(url, WebDialog.this.f7993c, false, 2, null)) {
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
            if (string3 == null || w0.e0(string3)) {
                i10 = -1;
            } else {
                try {
                    i10 = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i10 = -1;
                }
            }
            if (w0.e0(string) && w0.e0(string2) && i10 == -1) {
                WebDialog.this.z(bundleW);
            } else if ((string == null || !(kotlin.jvm.internal.k.a(string, "access_denied") || kotlin.jvm.internal.k.a(string, "OAuthAccessDeniedException"))) && i10 != 4201) {
                WebDialog.this.y(new FacebookServiceException(new FacebookRequestError(i10, string, string2), string2));
            } else {
                WebDialog.this.cancel();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        void a(Bundle bundle, FacebookException facebookException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    final class e extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f8013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Exception[] f8014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WebDialog f8015d;

        public e(WebDialog webDialog, String action, Bundle parameters) {
            kotlin.jvm.internal.k.f(action, "action");
            kotlin.jvm.internal.k.f(parameters, "parameters");
            this.f8015d = webDialog;
            this.f8012a = action;
            this.f8013b = parameters;
            this.f8014c = new Exception[0];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String[] results, int i10, e this$0, CountDownLatch latch, com.facebook.f0 response) {
            kotlin.jvm.internal.k.f(results, "$results");
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(latch, "$latch");
            kotlin.jvm.internal.k.f(response, "response");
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
                this$0.f8014c[i10] = e10;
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
                    kotlin.jvm.internal.k.f(p10, "p0");
                    String[] stringArray = this.f8013b.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.f8014c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    AccessToken accessTokenE = AccessToken.f7130p.e();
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
                            if (w0.g0(uri)) {
                                strArr[i10] = uri.toString();
                                countDownLatch.countDown();
                            } else {
                                GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.internal.b1
                                    @Override // com.facebook.GraphRequest.b
                                    public final void a(com.facebook.f0 f0Var) {
                                        WebDialog.e.c(strArr, i10, this, countDownLatch, f0Var);
                                    }
                                };
                                kotlin.jvm.internal.k.e(uri, "uri");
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
                    ProgressDialog progressDialog = this.f8015d.f7996i;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    for (Exception exc : this.f8014c) {
                        if (exc != null) {
                            this.f8015d.y(exc);
                            return;
                        }
                    }
                    if (strArr == null) {
                        this.f8015d.y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listE = kotlin.collections.e.e(strArr);
                    if (listE.contains(null)) {
                        this.f8015d.y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    w0.r0(this.f8013b, "media", new JSONArray((Collection) listE));
                    this.f8015d.f7992a = w0.g(s0.b(), com.facebook.z.z() + "/dialog/" + this.f8012a, this.f8013b).toString();
                    ImageView imageView = this.f8015d.f7997j;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f8015d.C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8016a;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8016a = iArr;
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
        this.f7995h = webView;
        webView.setVerticalScrollBarEnabled(false);
        WebView webView2 = this.f7995h;
        if (webView2 != null) {
            webView2.setHorizontalScrollBarEnabled(false);
        }
        WebView webView3 = this.f7995h;
        if (webView3 != null) {
            webView3.setWebViewClient(new c());
        }
        WebView webView4 = this.f7995h;
        WebSettings settings = webView4 != null ? webView4.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView5 = this.f7995h;
        if (webView5 != null) {
            String str = this.f7992a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webView5.loadUrl(str);
        }
        WebView webView6 = this.f7995h;
        if (webView6 != null) {
            webView6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView7 = this.f7995h;
        if (webView7 != null) {
            webView7.setVisibility(4);
        }
        WebView webView8 = this.f7995h;
        WebSettings settings2 = webView8 != null ? webView8.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView9 = this.f7995h;
        WebSettings settings3 = webView9 != null ? webView9.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView10 = this.f7995h;
        if (webView10 != null) {
            webView10.setFocusable(true);
        }
        WebView webView11 = this.f7995h;
        if (webView11 != null) {
            webView11.setFocusableInTouchMode(true);
        }
        WebView webView12 = this.f7995h;
        if (webView12 != null) {
            webView12.setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.internal.y0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WebDialog.D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(i10, i10, i10, i10);
        linearLayout.addView(this.f7995h);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f7998k;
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
        this.f7997j = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.internal.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebDialog.p(this.f8050a, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(f4.b.f13294b);
        ImageView imageView2 = this.f7997j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f7997j;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(WebDialog this$0, View view) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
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
        f7989q.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(WebDialog this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        this$0.cancel();
    }

    protected final void A(String expectedRedirectUrl) {
        kotlin.jvm.internal.k.f(expectedRedirectUrl, "expectedRedirectUrl");
        this.f7993c = expectedRedirectUrl;
    }

    public final void B(d dVar) {
        this.f7994e = dVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f7994e == null || this.f8000m) {
            return;
        }
        y(new FacebookOperationCanceledException());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.f7995h;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.f8001n && (progressDialog = this.f7996i) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f8001n = false;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        if (w0.p0(context) && (layoutParams = this.f8003p) != null) {
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Set token on onAttachedToWindow(): ");
                WindowManager.LayoutParams layoutParams2 = this.f8003p;
                sb.append(layoutParams2 != null ? layoutParams2.token : null);
                w0.l0("FacebookSDK.WebDialog", sb.toString());
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f7996i = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f7996i;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(f4.e.f13308d));
        }
        ProgressDialog progressDialog3 = this.f7996i;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f7996i;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.internal.z0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebDialog.v(this.f8293a, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.f7998k = new FrameLayout(getContext());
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
        if (this.f7992a != null) {
            ImageView imageView = this.f7997j;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f7998k;
        if (frameLayout != null) {
            frameLayout.addView(this.f7997j, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f7998k;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f8001n = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent event) {
        kotlin.jvm.internal.k.f(event, "event");
        if (i10 == 4) {
            WebView webView = this.f7995h;
            if (webView != null && webView != null && webView.canGoBack()) {
                WebView webView2 = this.f7995h;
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
        e eVar = this.f7999l;
        if (eVar != null) {
            if ((eVar != null ? eVar.getStatus() : null) == AsyncTask.Status.PENDING) {
                e eVar2 = this.f7999l;
                if (eVar2 != null) {
                    eVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f7996i;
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
        e eVar = this.f7999l;
        if (eVar != null) {
            eVar.cancel(true);
            ProgressDialog progressDialog = this.f7996i;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        kotlin.jvm.internal.k.f(params, "params");
        if (params.token == null) {
            this.f8003p = params;
        }
        super.onWindowAttributesChanged(params);
    }

    protected final WebView r() {
        return this.f7995h;
    }

    protected final boolean t() {
        return this.f8000m;
    }

    protected final boolean u() {
        return this.f8002o;
    }

    public Bundle w(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleQ0 = w0.q0(uri.getQuery());
        bundleQ0.putAll(w0.q0(uri.getFragment()));
        return bundleQ0;
    }

    public final void x() {
        Object systemService = getContext().getSystemService("window");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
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
        if (this.f7994e == null || this.f8000m) {
            return;
        }
        this.f8000m = true;
        FacebookException facebookException = th instanceof FacebookException ? (FacebookException) th : new FacebookException(th);
        d dVar = this.f7994e;
        if (dVar != null) {
            dVar.a(null, facebookException);
        }
        dismiss();
    }

    protected final void z(Bundle bundle) {
        d dVar = this.f7994e;
        if (dVar == null || this.f8000m) {
            return;
        }
        this.f8000m = true;
        if (dVar != null) {
            dVar.a(bundle, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    protected WebDialog(Context context, String url) {
        this(context, url, f7989q.a());
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(url, "url");
    }

    private WebDialog(Context context, String str, int i10) {
        super(context, i10 == 0 ? f7989q.a() : i10);
        this.f7993c = "fbconnect://success";
        this.f7992a = str;
    }

    private WebDialog(Context context, String str, Bundle bundle, int i10, LoginTargetApp loginTargetApp, d dVar) {
        Uri uriG;
        super(context, i10 == 0 ? f7989q.a() : i10);
        this.f7993c = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = w0.Y(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f7993c = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
        bundle.putString("client_id", com.facebook.z.n());
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{com.facebook.z.G()}, 1));
        kotlin.jvm.internal.k.e(str3, "format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.f7994e = dVar;
        if (kotlin.jvm.internal.k.a(str, FirebaseAnalytics.Event.SHARE) && bundle.containsKey("media")) {
            this.f7999l = new e(this, str, bundle);
            return;
        }
        if (f.f8016a[loginTargetApp.ordinal()] == 1) {
            uriG = w0.g(s0.k(), "oauth/authorize", bundle);
        } else {
            uriG = w0.g(s0.b(), com.facebook.z.z() + "/dialog/" + str, bundle);
        }
        this.f7992a = uriG.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f8004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f8008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bundle f8009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private AccessToken f8010g;

        public a(Context context, String action, Bundle bundle) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(action, "action");
            AccessToken.c cVar = AccessToken.f7130p;
            this.f8010g = cVar.e();
            if (!cVar.g()) {
                String strK = w0.K(context);
                if (strK == null) {
                    throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.f8005b = strK;
            }
            b(context, action, bundle);
        }

        private final void b(Context context, String str, Bundle bundle) {
            this.f8004a = context;
            this.f8006c = str;
            if (bundle != null) {
                this.f8009f = bundle;
            } else {
                this.f8009f = new Bundle();
            }
        }

        public WebDialog a() {
            AccessToken accessToken = this.f8010g;
            if (accessToken != null) {
                Bundle bundle = this.f8009f;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken != null ? accessToken.c() : null);
                }
                Bundle bundle2 = this.f8009f;
                if (bundle2 != null) {
                    AccessToken accessToken2 = this.f8010g;
                    bundle2.putString("access_token", accessToken2 != null ? accessToken2.l() : null);
                }
            } else {
                Bundle bundle3 = this.f8009f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.f8005b);
                }
            }
            b bVar = WebDialog.f7989q;
            Context context = this.f8004a;
            if (context != null) {
                return bVar.c(context, this.f8006c, this.f8009f, this.f8007d, this.f8008e);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String c() {
            return this.f8005b;
        }

        public final Context d() {
            return this.f8004a;
        }

        public final d e() {
            return this.f8008e;
        }

        public final Bundle f() {
            return this.f8009f;
        }

        public final int g() {
            return this.f8007d;
        }

        public final a h(d dVar) {
            this.f8008e = dVar;
            return this;
        }

        public a(Context context, String str, String action, Bundle bundle) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(action, "action");
            this.f8005b = x0.n(str == null ? w0.K(context) : str, "applicationId");
            b(context, action, bundle);
        }
    }
}
