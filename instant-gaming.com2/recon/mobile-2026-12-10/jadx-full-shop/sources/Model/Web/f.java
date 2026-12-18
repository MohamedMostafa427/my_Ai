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
import c.j0;
import com.instantgaming.android.Activities.WebViewActivity;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebViewActivity f30a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0 f31b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.e f32c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebView f33d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f34e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f35f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f36g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.c f37h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final FrameLayout.LayoutParams f38i = new FrameLayout.LayoutParams(-1, -1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ViewGroup f39j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f40k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h.b f41l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h.b f42m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    public f(ViewGroup viewGroup, WebViewActivity webViewActivity, j0 j0Var, FrameLayout frameLayout, b.e eVar, b.c cVar) {
        this.f34e = frameLayout;
        this.f30a = webViewActivity;
        this.f32c = eVar;
        this.f31b = j0Var;
        this.f39j = viewGroup;
        this.f37h = cVar;
        this.f41l = webViewActivity.registerForActivityResult(new i.d(), new h.a() { // from class: Model.Web.a
            @Override // h.a
            public final void a(Object obj) {
                f.d(this.f27a, (Boolean) obj);
            }
        });
        this.f42m = webViewActivity.registerForActivityResult(new i.b(), new a());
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
        if (fVar.f30a.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            fVar.t();
        } else {
            fVar.u();
        }
    }

    public static /* synthetic */ void e(f fVar, DialogInterface dialogInterface, int i10) {
        fVar.getClass();
        dialogInterface.dismiss();
        fVar.f41l.b("android.permission.CAMERA");
    }

    private Intent h() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(this.f30a.getPackageManager()) != null) {
            File fileA = new l(this.f30a).a(this.f30a);
            intent.putExtra("PhotoPath", this.f31b.f6265b);
            if (fileA != null) {
                this.f31b.f6265b = "file:" + fileA.getAbsolutePath();
                try {
                    this.f31b.f6264a = l.d(this.f30a);
                    intent.putExtra("output", this.f31b.f6264a);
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
        intent3.putExtra("android.intent.extra.TITLE", this.f30a.getResources().getString(com.instantgaming.android.R.string.choose_action));
        intent3.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent3;
    }

    private boolean k() {
        if (d0.a.a(this.f30a, "android.permission.CAMERA") != 0) {
            this.f41l.b("android.permission.CAMERA");
            return false;
        }
        if (!f()) {
            return false;
        }
        this.f31b.f6266c = true;
        return true;
    }

    private void o() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.f30a.getPackageName(), null));
        this.f30a.startActivity(intent);
    }

    private void t() {
        new AlertDialog.Builder(this.f30a).setTitle(this.f30a.getString(com.instantgaming.android.R.string.camera_permission_required)).setMessage(this.f30a.getString(com.instantgaming.android.R.string.camera_permission_message)).setPositiveButton(this.f30a.getString(com.instantgaming.android.R.string.ok), new DialogInterface.OnClickListener() { // from class: Model.Web.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                f.e(this.f28a, dialogInterface, i10);
            }
        }).setNegativeButton(this.f30a.getString(com.instantgaming.android.R.string.cancel), new DialogInterface.OnClickListener() { // from class: Model.Web.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    private void u() {
        new AlertDialog.Builder(this.f30a).setTitle(this.f30a.getString(com.instantgaming.android.R.string.permission_denied_title)).setMessage(this.f30a.getString(com.instantgaming.android.R.string.permission_denied_message)).setPositiveButton(this.f30a.getString(com.instantgaming.android.R.string.go_to_settings), new DialogInterface.OnClickListener() { // from class: Model.Web.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                f.b(this.f29a, dialogInterface, i10);
            }
        }).setNegativeButton(this.f30a.getString(com.instantgaming.android.R.string.cancel), new DialogInterface.OnClickListener() { // from class: Model.Web.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public boolean f() {
        if (this.f30a.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return false;
        }
        this.f30a.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 1);
        return true;
    }

    public String g() {
        return this.f31b.f6265b;
    }

    public boolean i() {
        View view = this.f40k;
        return (view == null || this.f39j.indexOfChild(view) == -1) ? false : true;
    }

    public ValueCallback j() {
        return this.f31b.f6267d;
    }

    public void l() {
        m.a(this.f30a);
    }

    public void m(Boolean bool) {
        WebView webView = this.f33d;
        if (webView != null) {
            webView.setVisibility(8);
            this.f34e.removeView(this.f33d);
            if (bool.booleanValue()) {
                this.f30a.f12920j.reload();
            }
            this.f33d = null;
            l();
        }
    }

    public Uri n() {
        return this.f31b.f6264a;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView webView2 = new WebView(this.f30a);
        this.f33d = webView2;
        webView2.setVerticalScrollBarEnabled(false);
        this.f33d.setHorizontalScrollBarEnabled(false);
        WebView webView3 = this.f33d;
        WebViewActivity webViewActivity = this.f30a;
        webView3.setWebViewClient(new k(webViewActivity, this, webViewActivity.f12920j, new b()));
        this.f33d.getSettings().setJavaScriptEnabled(true);
        this.f33d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f34e.addView(this.f33d);
        ((WebView.WebViewTransport) message.obj).setWebView(this.f33d);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.f40k == null) {
            return;
        }
        ((FrameLayout) this.f30a.getWindow().getDecorView()).removeView(this.f35f);
        this.f35f = null;
        this.f40k = null;
        this.f36g.onCustomViewHidden();
        this.f37h.g();
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        this.f32c.a(i10);
        super.onProgressChanged(webView, i10);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.f40k != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f30a.getWindow().getDecorView();
        c cVar = new c(this.f30a);
        this.f35f = cVar;
        cVar.addView(view);
        frameLayout.addView(this.f35f);
        this.f40k = view;
        this.f36g = customViewCallback;
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.f31b.f6267d = valueCallback;
        if (!k()) {
            return false;
        }
        this.f30a.startActivityForResult(h(), 154);
        return true;
    }

    public void p() {
        this.f31b.f6265b = null;
    }

    public void q() {
        this.f31b.f6267d = null;
    }

    public void r(boolean z10) {
        this.f31b.f6266c = z10;
    }

    public void s(DownloadDataFile downloadDataFile) {
        this.f30a.V0(downloadDataFile);
    }

    public boolean v() {
        return this.f31b.f6266c;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements b.g {
        b() {
        }

        @Override // b.g
        public void a() {
        }
    }
}
