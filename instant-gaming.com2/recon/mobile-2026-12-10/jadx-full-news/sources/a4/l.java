package a4;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f263c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(File file);
    }

    public l(String uriStr, File destFile, a onSuccess) {
        kotlin.jvm.internal.k.f(uriStr, "uriStr");
        kotlin.jvm.internal.k.f(destFile, "destFile");
        kotlin.jvm.internal.k.f(onSuccess, "onSuccess");
        this.f261a = uriStr;
        this.f262b = destFile;
        this.f263c = onSuccess;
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
                kotlin.jvm.internal.k.f(args, "args");
                try {
                    URL url = new URL(this.f261a);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f262b));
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
                    this.f263c.a(this.f262b);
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
