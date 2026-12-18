package Model.Web;

import Model.DownloadDataFile;
import a.l;
import a.o;
import a.p;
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
import c.d0;
import c.s;
import c.t;
import c.w;
import com.instantgaming.android.news.R;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f51a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f52b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f53c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f54d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f55e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WebView f56f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f57g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f58h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DownloadDataFile f59i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b.g f60j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f61k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Toast.makeText(context.getApplicationContext(), "Download completed", 0).show();
            j.this.f59i = null;
        }
    }

    public j(Activity activity, f fVar, WebView webView, b.g gVar) {
        this.f52b = activity;
        this.f53c = new w(activity);
        this.f54d = new d0(activity);
        this.f55e = fVar;
        this.f56f = webView;
        this.f61k = new l(activity);
        this.f57g = new s(activity, new a());
        this.f60j = gVar;
        this.f58h = new p(activity);
    }

    public static /* synthetic */ void a(j jVar, String str) {
        if (!str.startsWith("https://" + jVar.f52b.getString(R.string.host_website)) || jVar.f58h.j(str) || jVar.f58h.k(str)) {
            return;
        }
        jVar.f54d.q(Uri.parse(str).toString());
        jVar.f53c.e();
    }

    public static /* synthetic */ void b(j jVar, String str) {
        jVar.g(str);
        jVar.f54d.g(System.currentTimeMillis());
    }

    private boolean d(String str) {
        if (str.contains("?order=download") || str.contains(".pdf")) {
            DownloadDataFile downloadDataFile = new DownloadDataFile(str, "application/pdf", "inline; filename=\"ig_doc_" + System.currentTimeMillis() + ".pdf");
            this.f59i = downloadDataFile;
            return e(downloadDataFile, ".pdf");
        }
        if (str.contains("?export_data=1")) {
            DownloadDataFile downloadDataFile2 = new DownloadDataFile(str, "application/json", "inline; filename=\"data_" + System.currentTimeMillis() + ".json");
            this.f59i = downloadDataFile2;
            return e(downloadDataFile2, ".json");
        }
        if (!str.contains("?i=true")) {
            return false;
        }
        DownloadDataFile downloadDataFile3 = new DownloadDataFile(str, "image/jpeg", "inline; filename=\"image_" + System.currentTimeMillis() + ".jpeg");
        this.f59i = downloadDataFile3;
        this.f55e.s(downloadDataFile3);
        this.f55e.m(Boolean.FALSE);
        return true;
    }

    private boolean e(DownloadDataFile downloadDataFile, String str) {
        if (!o.a(this.f52b, 134)) {
            return false;
        }
        this.f57g.a(downloadDataFile.f1a, downloadDataFile.f3e, downloadDataFile.f2c, str);
        this.f55e.m(Boolean.FALSE);
        return true;
    }

    private void f(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (intent.resolveActivity(this.f52b.getPackageManager()) != null) {
            this.f52b.startActivity(intent);
        } else {
            try {
                this.f52b.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    private void g(final String str) {
        this.f51a.execute(new Runnable() { // from class: Model.Web.i
            @Override // java.lang.Runnable
            public final void run() {
                j.a(this.f49a, str);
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
        Activity activity = this.f52b;
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.app_name)));
        return true;
    }

    public void c() {
        WebStorage.getInstance().deleteAllData();
        a.g.a();
        this.f56f.clearCache(true);
        this.f56f.clearFormData();
        this.f56f.clearHistory();
        this.f56f.clearSslPreferences();
    }

    public boolean h(String str) {
        String path;
        String[] strArrSplit = str.split("base64,");
        if (strArrSplit.length > 1) {
            Uri[] uriArrE = this.f61k.e(this.f61k.b(strArrSplit[1]));
            Intent intent = new Intent("android.intent.action.SEND");
            if (uriArrE != null && uriArrE.length > 0 && (path = uriArrE[0].getPath()) != null) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(t.a(path));
                    intent.putExtra("android.intent.extra.STREAM", uriArrE[0]);
                    intent.setType(mimeTypeFromExtension);
                    intent.addFlags(1);
                    this.f52b.startActivity(Intent.createChooser(intent, ""));
                    return true;
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, final String str) {
        super.onPageFinished(this.f56f, str);
        a.g.d();
        this.f54d.t(this.f52b, new Runnable() { // from class: Model.Web.h
            @Override // java.lang.Runnable
            public final void run() {
                j.b(this.f47a, str);
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        this.f60j.a();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        String host = Uri.parse(string).getHost();
        String string2 = this.f52b.getString(R.string.host_website);
        if (host != null && host.equals(string2)) {
            this.f55e.m(Boolean.TRUE);
            if (this.f58h.d(host, string) && i(string)) {
                return true;
            }
            if (string.startsWith("https:") && this.f58h.j(string)) {
                return d(string);
            }
            if (this.f58h.f(string)) {
                return h(string);
            }
            this.f56f.loadUrl(Uri.parse(string).toString());
            return true;
        }
        if (this.f58h.i(string)) {
            this.f55e.m(Boolean.FALSE);
            return true;
        }
        if (this.f58h.l(string)) {
            this.f55e.m(Boolean.FALSE);
            f(string);
            return true;
        }
        if (this.f58h.e(string)) {
            return false;
        }
        if (this.f58h.g(string)) {
            this.f55e.m(Boolean.FALSE);
            this.f56f.loadUrl(Uri.parse(string).toString());
            return true;
        }
        if (!this.f58h.d(host, string)) {
            this.f55e.m(Boolean.FALSE);
            f(string);
            return true;
        }
        HashMap map = new HashMap();
        map.put("Referer", this.f52b.getString(R.string.base_url_website));
        this.f56f.loadUrl(Uri.parse(string).toString(), map);
        return true;
    }
}
