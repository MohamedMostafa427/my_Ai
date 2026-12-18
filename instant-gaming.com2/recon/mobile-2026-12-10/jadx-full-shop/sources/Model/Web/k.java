package Model.Web;

import Model.DownloadDataFile;
import a.l;
import a.o;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.HttpAuthHandler;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import c.b0;
import c.i0;
import c.s;
import c.x;
import com.instantgaming.android.R;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f52a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f53b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0 f54c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i0 f55d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f56e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WebView f57f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f58g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o f59h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DownloadDataFile f60i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b.g f61j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f62k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Toast.makeText(context.getApplicationContext(), "Download completed", 0).show();
            k.this.f60i = null;
        }
    }

    public k(Activity activity, f fVar, WebView webView, b.g gVar) {
        this.f53b = activity;
        this.f54c = new b0(activity);
        this.f55d = new i0(activity);
        this.f56e = fVar;
        this.f57f = webView;
        this.f62k = new l(activity);
        this.f58g = new s(activity, new a());
        this.f61j = gVar;
        this.f59h = new o(activity);
    }

    public static /* synthetic */ void a(k kVar, String str) {
        if (!kVar.f59h.e(str) || kVar.f59h.k(str) || kVar.f59h.l(str)) {
            return;
        }
        kVar.f55d.q(Uri.parse(str).toString());
        kVar.f54c.e();
    }

    public static /* synthetic */ void b(k kVar, String str) {
        kVar.g(str);
        kVar.f55d.g(System.currentTimeMillis());
    }

    private boolean d(String str) {
        if (str.contains("?order=download") || str.contains(".pdf")) {
            DownloadDataFile downloadDataFile = new DownloadDataFile(str, "application/pdf", "inline; filename=\"ig_doc_" + System.currentTimeMillis() + ".pdf");
            this.f60i = downloadDataFile;
            return e(downloadDataFile, ".pdf");
        }
        if (str.contains("?export_data=1")) {
            DownloadDataFile downloadDataFile2 = new DownloadDataFile(str, "application/json", "inline; filename=\"data_" + System.currentTimeMillis() + ".json");
            this.f60i = downloadDataFile2;
            return e(downloadDataFile2, ".json");
        }
        if (!str.contains("?i=true")) {
            return false;
        }
        DownloadDataFile downloadDataFile3 = new DownloadDataFile(str, "image/jpeg", "inline; filename=\"image_" + System.currentTimeMillis() + ".jpeg");
        this.f60i = downloadDataFile3;
        this.f56e.s(downloadDataFile3);
        this.f56e.m(Boolean.FALSE);
        return true;
    }

    private boolean e(DownloadDataFile downloadDataFile, String str) {
        this.f58g.a(downloadDataFile.f1a, downloadDataFile.f3e, downloadDataFile.f2c, str);
        this.f56e.m(Boolean.FALSE);
        return true;
    }

    private void f(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (intent.resolveActivity(this.f53b.getPackageManager()) != null) {
            this.f53b.startActivity(intent);
        } else {
            try {
                this.f53b.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    private void g(final String str) {
        this.f52a.execute(new Runnable() { // from class: Model.Web.j
            @Override // java.lang.Runnable
            public final void run() {
                k.a(this.f50a, str);
            }
        });
    }

    private boolean i(String str) {
        String path;
        if (str == null || (path = Uri.parse(str).getPath()) == null || !path.endsWith("rss.xml")) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        Activity activity = this.f53b;
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.app_name)));
        return true;
    }

    public void c() {
        WebStorage.getInstance().deleteAllData();
        a.g.a();
        this.f57f.clearCache(true);
        this.f57f.clearFormData();
        this.f57f.clearHistory();
        this.f57f.clearSslPreferences();
    }

    public boolean h(String str) {
        String path;
        String[] strArrSplit = str.split("base64,");
        if (strArrSplit.length > 1) {
            Uri[] uriArrE = this.f62k.e(this.f62k.b(strArrSplit[1]));
            Intent intent = new Intent("android.intent.action.SEND");
            if (uriArrE != null && uriArrE.length > 0 && (path = uriArrE[0].getPath()) != null) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(x.a(path));
                    intent.putExtra("android.intent.extra.STREAM", uriArrE[0]);
                    intent.setType(mimeTypeFromExtension);
                    intent.addFlags(1);
                    this.f53b.startActivity(Intent.createChooser(intent, ""));
                    return true;
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, final String str) {
        super.onPageFinished(this.f57f, str);
        a.g.d();
        this.f55d.t(this.f53b, new Runnable() { // from class: Model.Web.i
            @Override // java.lang.Runnable
            public final void run() {
                k.b(this.f48a, str);
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        this.f61j.a();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        String host = Uri.parse(string).getHost();
        String string2 = this.f53b.getString(R.string.host_website);
        if (host != null && host.equals(string2)) {
            this.f56e.m(Boolean.TRUE);
            if (this.f59h.d(host, string) && i(string)) {
                return true;
            }
            if (string.startsWith("https:") && this.f59h.k(string)) {
                return d(string);
            }
            if (this.f59h.g(string)) {
                return h(string);
            }
            this.f57f.loadUrl(Uri.parse(string).toString());
            return true;
        }
        if (this.f59h.j(string)) {
            this.f56e.m(Boolean.FALSE);
            return true;
        }
        if (this.f59h.m(string)) {
            this.f56e.m(Boolean.FALSE);
            f(string);
            return true;
        }
        if (this.f59h.f(string)) {
            return false;
        }
        if (this.f59h.h(string)) {
            this.f56e.m(Boolean.FALSE);
            this.f57f.loadUrl(Uri.parse(string).toString());
            return true;
        }
        if (!this.f59h.d(host, string)) {
            this.f56e.m(Boolean.FALSE);
            f(string);
            return true;
        }
        HashMap map = new HashMap();
        map.put("Referer", this.f53b.getString(R.string.base_url_website));
        this.f57f.loadUrl(Uri.parse(string).toString(), map);
        return true;
    }
}
