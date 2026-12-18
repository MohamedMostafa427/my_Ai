package Model.Web;

import Model.DownloadDataFile;
import a.l;
import a.m;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import c.e0;
import com.instantgaming.android.Activities.WebViewActivity;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebViewActivity f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f32b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.e f33c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebView f34d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f35e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f36f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f37g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.c f38h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final FrameLayout.LayoutParams f39i = new FrameLayout.LayoutParams(-1, -1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ViewGroup f40j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f41k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h.b f42l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h.b f43m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements h.a {
        a() {
        }

        @Override // h.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Uri uri) {
            if (uri != null) {
                uri.toString();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c extends FrameLayout {
        public c(Context context) {
            super(context);
            setBackgroundColor(context.getResources().getColor(R.color.black));
            a(context, context.getResources().getConfiguration().orientation);
        }

        private void a(Context context, int i10) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (i10 == 2) {
                layoutParams.leftMargin = com.karumi.dexter.R.styleable.AppCompatTheme_windowFixedHeightMajor;
                layoutParams.rightMargin = 140;
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 140;
            }
            setLayoutParams(layoutParams);
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            a(getContext(), configuration.orientation);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    public f(ViewGroup viewGroup, WebViewActivity webViewActivity, e0 e0Var, FrameLayout frameLayout, b.e eVar, b.c cVar) {
        this.f35e = frameLayout;
        this.f31a = webViewActivity;
        this.f33c = eVar;
        this.f32b = e0Var;
        this.f40j = viewGroup;
        this.f38h = cVar;
        this.f42l = webViewActivity.registerForActivityResult(new i.d(), new h.a() { // from class: Model.Web.a
            @Override // h.a
            public final void a(Object obj) {
                f.d(this.f28a, (Boolean) obj);
            }
        });
        this.f43m = webViewActivity.registerForActivityResult(new i.b(), new a());
    }

    public static /* synthetic */ void b(f fVar, DialogInterface dialogInterface, int i10) {
        fVar.getClass();
        dialogInterface.dismiss();
        fVar.o();
    }

    public static /* synthetic */ void d(f fVar, Boolean bool) {
        fVar.getClass();
        if (bool.booleanValue()) {
            return;
        }
        if (fVar.f31a.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            fVar.t();
        } else {
            fVar.u();
        }
    }

    public static /* synthetic */ void e(f fVar, DialogInterface dialogInterface, int i10) {
        fVar.getClass();
        dialogInterface.dismiss();
        fVar.f42l.b("android.permission.CAMERA");
    }

    private Intent h() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(this.f31a.getPackageManager()) != null) {
            File fileA = new l(this.f31a).a(this.f31a);
            intent.putExtra("PhotoPath", this.f32b.f6240b);
            if (fileA != null) {
                this.f32b.f6240b = "file:" + fileA.getAbsolutePath();
                try {
                    this.f32b.f6239a = l.d(this.f31a);
                    intent.putExtra("output", this.f32b.f6239a);
                    intent.addFlags(1).addFlags(2);
                } catch (IllegalArgumentException e10) {
                    e10.getLocalizedMessage();
                }
            } else {
                intent = null;
            }
        }
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        intent2.addCategory("android.intent.category.OPENABLE");
        intent2.setType("image/*");
        Intent[] intentArr = intent != null ? new Intent[]{intent} : new Intent[0];
        Intent intent3 = new Intent("android.intent.action.CHOOSER");
        intent3.putExtra("android.intent.extra.INTENT", intent2);
        intent3.putExtra("android.intent.extra.TITLE", this.f31a.getResources().getString(com.instantgaming.android.news.R.string.choose_action));
        intent3.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent3;
    }

    private boolean k() {
        if (d0.a.a(this.f31a, "android.permission.CAMERA") != 0) {
            this.f42l.b("android.permission.CAMERA");
            return false;
        }
        if (!f()) {
            return false;
        }
        this.f32b.f6241c = true;
        return true;
    }

    private void o() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.f31a.getPackageName(), null));
        this.f31a.startActivity(intent);
    }

    private void t() {
        new AlertDialog.Builder(this.f31a).setTitle(this.f31a.getString(com.instantgaming.android.news.R.string.camera_permission_required)).setMessage(this.f31a.getString(com.instantgaming.android.news.R.string.camera_permission_message)).setPositiveButton(this.f31a.getString(com.instantgaming.android.news.R.string.ok), new DialogInterface.OnClickListener() { // from class: Model.Web.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                f.e(this.f29a, dialogInterface, i10);
            }
        }).setNegativeButton(this.f31a.getString(com.instantgaming.android.news.R.string.cancel), new DialogInterface.OnClickListener() { // from class: Model.Web.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    private void u() {
        new AlertDialog.Builder(this.f31a).setTitle(this.f31a.getString(com.instantgaming.android.news.R.string.permission_denied_title)).setMessage(this.f31a.getString(com.instantgaming.android.news.R.string.permission_denied_message)).setPositiveButton(this.f31a.getString(com.instantgaming.android.news.R.string.go_to_settings), new DialogInterface.OnClickListener() { // from class: Model.Web.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                f.b(this.f30a, dialogInterface, i10);
            }
        }).setNegativeButton(this.f31a.getString(com.instantgaming.android.news.R.string.cancel), new DialogInterface.OnClickListener() { // from class: Model.Web.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public boolean f() {
        if (this.f31a.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return false;
        }
        this.f31a.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 1);
        return true;
    }

    public String g() {
        return this.f32b.f6240b;
    }

    public boolean i() {
        View view = this.f41k;
        return (view == null || this.f40j.indexOfChild(view) == -1) ? false : true;
    }

    public ValueCallback j() {
        return this.f32b.f6242d;
    }

    public void l() {
        m.a(this.f31a);
    }

    public void m(Boolean bool) {
        WebView webView = this.f34d;
        if (webView != null) {
            webView.setVisibility(8);
            this.f35e.removeView(this.f34d);
            if (bool.booleanValue()) {
                this.f31a.f12904j.reload();
            }
            this.f34d = null;
            l();
        }
    }

    public Uri n() {
        return this.f32b.f6239a;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView webView2 = new WebView(this.f31a);
        this.f34d = webView2;
        webView2.setVerticalScrollBarEnabled(false);
        this.f34d.setHorizontalScrollBarEnabled(false);
        WebView webView3 = this.f34d;
        WebViewActivity webViewActivity = this.f31a;
        webView3.setWebViewClient(new j(webViewActivity, this, webViewActivity.f12904j, new b()));
        this.f34d.getSettings().setJavaScriptEnabled(true);
        this.f34d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f35e.addView(this.f34d);
        ((WebView.WebViewTransport) message.obj).setWebView(this.f34d);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.f41k == null) {
            return;
        }
        ((FrameLayout) this.f31a.getWindow().getDecorView()).removeView(this.f36f);
        this.f36f = null;
        this.f41k = null;
        this.f37g.onCustomViewHidden();
        this.f38h.g();
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        this.f33c.a(i10);
        super.onProgressChanged(webView, i10);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.f41k != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f31a.getWindow().getDecorView();
        c cVar = new c(this.f31a);
        this.f36f = cVar;
        cVar.addView(view);
        frameLayout.addView(this.f36f);
        this.f41k = view;
        this.f37g = customViewCallback;
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.f32b.f6242d = valueCallback;
        if (!k()) {
            return false;
        }
        this.f31a.startActivityForResult(h(), 154);
        return true;
    }

    public void p() {
        this.f32b.f6240b = null;
    }

    public void q() {
        this.f32b.f6242d = null;
    }

    public void r(boolean z10) {
        this.f32b.f6241c = z10;
    }

    public void s(DownloadDataFile downloadDataFile) {
        this.f31a.X0(downloadDataFile);
    }

    public boolean v() {
        return this.f32b.f6241c;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements b.g {
        b() {
        }

        @Override // b.g
        public void a() {
        }
    }
}
