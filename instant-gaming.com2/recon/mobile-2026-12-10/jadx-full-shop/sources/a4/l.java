package a4;

import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f258c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(File file);
    }

    public l(String uriStr, File destFile, a onSuccess) {
        kotlin.jvm.internal.j.f(uriStr, "uriStr");
        kotlin.jvm.internal.j.f(destFile, "destFile");
        kotlin.jvm.internal.j.f(onSuccess, "onSuccess");
        this.f256a = uriStr;
        this.f257b = destFile;
        this.f258c = onSuccess;
    }

    public Boolean a(String... args) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                kotlin.jvm.internal.j.f(args, "args");
                try {
                    URL url = new URL(this.f256a);
                    int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f257b));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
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

    protected void b(boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (!m4.a.c(this) && z10) {
                try {
                    this.f258c.a(this.f257b);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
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
                return a((String[]) objArr);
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
                b(((Boolean) obj).booleanValue());
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
        }
    }
}
