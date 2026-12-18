package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.instantgaming.android.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import services.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final okhttp3.u f6308a = okhttp3.u.f("application/json; charset=utf-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f6309b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Handler f6310c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final okhttp3.w f6311d = new okhttp3.w.a().c(false).d(false).J(false).a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(File file);

        void onFailure(Exception exc);
    }

    public static /* synthetic */ void a(Context context, b bVar, Exception exc) {
        Toast.makeText(context, R.string.error_please_try_again, 1).show();
        bVar.onFailure(exc);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static /* synthetic */ void b(final Context context, String str, String str2, final b bVar) {
        File file = null;
        try {
            okhttp3.s sVarJ = j(context, str);
            File file2 = new File(context.getCacheDir(), "downloads");
            if (!file2.isDirectory() && !file2.mkdirs() && !file2.isDirectory()) {
                throw new IOException("Unable to create private download directory");
            }
            String name = new File(str2).getName();
            if (name.isEmpty()) {
                throw new IOException("Download filename is empty");
            }
            final File file3 = new File(file2, name);
            File fileCreateTempFile = File.createTempFile("download-", ".part", file2);
            try {
                okhttp3.x.a aVarD = new okhttp3.x.a().k(sVarJ).c().d("X-IG-Download-Token", h(context, sVarJ.toString())).d("User-Agent", Constants.a.a(context));
                String strA = a.p.a(context);
                if (strA != null) {
                    aVarD.d("Authorization", strA);
                }
                okhttp3.z zVarExecute = FirebasePerfOkHttpClient.execute(f6311d.w(aVarD.b()));
                try {
                    if (!zVarExecute.y()) {
                        throw new IOException("Download failed with HTTP status " + zVarExecute.f());
                    }
                    okhttp3.a0 a0VarA = zVarExecute.a();
                    if (a0VarA == null) {
                        throw new IOException("Download response was empty");
                    }
                    InputStream inputStreamA = a0VarA.a();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                            while (true) {
                                int i10 = inputStreamA.read(bArr);
                                if (i10 == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                                if (inputStreamA != null) {
                                    try {
                                        inputStreamA.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                }
                                throw th;
                            }
                            fileOutputStream.close();
                            inputStreamA.close();
                            zVarExecute.close();
                            if (file3.exists() && !file3.delete()) {
                                throw new IOException("Unable to replace existing download");
                            }
                            if (!fileCreateTempFile.renameTo(file3)) {
                                throw new IOException("Unable to finalize download");
                            }
                            f6310c.post(new Runnable() { // from class: c.u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bVar.a(file3);
                                }
                            });
                            return;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (inputStreamA != null) {
                            inputStreamA.close();
                        }
                        throw th4;
                    }
                } catch (Throwable th5) {
                    if (zVarExecute != null) {
                        try {
                            zVarExecute.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (RuntimeException e11) {
                e = e11;
            }
            e = e10;
            file = fileCreateTempFile;
            if (file != null && file.exists()) {
                file.delete();
            }
            f6310c.post(new Runnable() { // from class: c.v
                @Override // java.lang.Runnable
                public final void run() {
                    w.a(context, bVar, e);
                }
            });
        } catch (IOException e12) {
            e = e12;
        } catch (RuntimeException e13) {
            e = e13;
        }
    }

    private static String g(Context context) throws IOException {
        String strB = a.g.b(context);
        if (strB == null || strB.isEmpty()) {
            throw new IOException("No session cookies are available for the download token request");
        }
        StringBuilder sb = new StringBuilder();
        boolean zEquals = false;
        for (String str : strB.split(";")) {
            String strTrim = str.trim();
            int iIndexOf = strTrim.indexOf(61);
            if (iIndexOf > 0) {
                String strTrim2 = strTrim.substring(0, iIndexOf).trim();
                if ("PHPSESSID".equals(strTrim2) || "auto".equals(strTrim2)) {
                    if (sb.length() > 0) {
                        sb.append("; ");
                    }
                    sb.append(strTrim);
                    zEquals |= "PHPSESSID".equals(strTrim2);
                }
            }
        }
        if (zEquals) {
            return sb.toString();
        }
        throw new IOException("No PHPSESSID cookie is available for the download token request");
    }

    private static String h(Context context, String str) throws IOException {
        String strG = g(context);
        okhttp3.s sVarL = okhttp3.s.l(context.getString(R.string.host_service_api));
        okhttp3.s sVarL2 = okhttp3.s.l(str);
        if (sVarL == null || !sVarL.i() || sVarL2 == null || !sVarL.h().equals(sVarL2.h()) || sVarL.n() != 443) {
            throw new IOException("Download token service origin is not configured for this download");
        }
        okhttp3.s sVarC = sVarL.j().a("api").a("download-tokens").c();
        String strA = a.p.a(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ImagesContract.URL, str);
            okhttp3.x.a aVarD = new okhttp3.x.a().k(sVarC).h(okhttp3.y.d(f6308a, jSONObject.toString())).d("Accept", "application/json").d("Content-Type", "application/json").d("Cookie", strG).d("User-Agent", Constants.a.a(context));
            if (strA != null) {
                aVarD.d("Authorization", strA);
            }
            okhttp3.z zVarExecute = FirebasePerfOkHttpClient.execute(f6311d.w(aVarD.b()));
            try {
                if (zVarExecute.f() != 201) {
                    throw new IOException("Download token request failed with HTTP status " + zVarExecute.f());
                }
                okhttp3.a0 a0VarA = zVarExecute.a();
                if (a0VarA == null) {
                    throw new IOException("Download token response was empty");
                }
                try {
                    try {
                        String string = new JSONObject(a0VarA.k()).getJSONObject(FirebaseAnalytics.Param.CONTENT).getString("token");
                        if (!string.matches("[0-9a-f]{32}")) {
                            throw new IOException("Download token response contained an invalid token");
                        }
                        zVarExecute.close();
                        return string;
                    } catch (JSONException e10) {
                        throw new IOException("Download token response did not contain a token", e10);
                    }
                } catch (JSONException e11) {
                    throw new IOException("Invalid download token response", e11);
                }
            } catch (Throwable th) {
                if (zVarExecute != null) {
                    try {
                        zVarExecute.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (JSONException e12) {
            throw new IOException("Unable to encode download URL for token request", e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(Context context, File file) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(x.a(file.getName()));
            intent.putExtra("android.intent.extra.STREAM", FileProvider.h(context, "com.instantgaming.android" + context.getString(R.string.file_provider_name), file));
            if (mimeTypeFromExtension == null) {
                mimeTypeFromExtension = "application/octet-stream";
            }
            intent.setType(mimeTypeFromExtension);
            intent.addFlags(1);
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            intentCreateChooser.addFlags(268435456);
            context.startActivity(intentCreateChooser);
        } catch (Exception unused) {
        }
    }

    private static okhttp3.s j(Context context, String str) throws IOException {
        try {
            URI uri = new URI(str);
            okhttp3.s sVarL = okhttp3.s.l(str);
            String string = context.getString(R.string.host_website);
            if (sVarL != null && "https".equalsIgnoreCase(uri.getScheme()) && uri.getPort() == -1 && uri.getRawUserInfo() == null && uri.getRawFragment() == null && uri.getHost() != null && string.equalsIgnoreCase(uri.getHost())) {
                return sVarL;
            }
            throw new IOException("Download URL does not match the configured HTTPS host");
        } catch (NullPointerException | URISyntaxException e10) {
            throw new IOException("Invalid download URL", e10);
        }
    }

    public void e(Context context, final String str, final String str2, final b bVar) {
        final Context applicationContext = context.getApplicationContext();
        f6309b.execute(new Runnable() { // from class: c.t
            @Override // java.lang.Runnable
            public final void run() {
                w.b(applicationContext, str, str2, bVar);
            }
        });
    }

    public void f(Context context, String str, String str2, BroadcastReceiver broadcastReceiver) {
        Context applicationContext = context.getApplicationContext();
        e(applicationContext, str, str2, new a(applicationContext, broadcastReceiver));
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver f6313b;

        a(Context context, BroadcastReceiver broadcastReceiver) {
            this.f6312a = context;
            this.f6313b = broadcastReceiver;
        }

        @Override // c.w.b
        public void a(File file) {
            w.i(this.f6312a, file);
            this.f6313b.onReceive(this.f6312a, new Intent());
        }

        @Override // c.w.b
        public void onFailure(Exception exc) {
        }
    }
}
