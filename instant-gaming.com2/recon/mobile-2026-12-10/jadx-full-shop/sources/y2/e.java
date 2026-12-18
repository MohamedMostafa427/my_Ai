package y2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f18619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18620c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s2.a f18622e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18621d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f18618a = new j();

    protected e(File file, long j10) {
        this.f18619b = file;
        this.f18620c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized s2.a d() {
        try {
            if (this.f18622e == null) {
                this.f18622e = s2.a.c0(this.f18619b, 1, 1, this.f18620c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18622e;
    }

    @Override // y2.a
    public void a(u2.b bVar, a.b bVar2) {
        String strB = this.f18618a.b(bVar);
        this.f18621d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(bVar);
            }
            try {
                s2.a aVarD = d();
                if (aVarD.V(strB) == null) {
                    s2.a.c cVarF = aVarD.F(strB);
                    if (cVarF == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (bVar2.a(cVarF.f(0))) {
                            cVarF.e();
                        }
                        cVarF.b();
                    } catch (Throwable th) {
                        cVarF.b();
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
            this.f18621d.b(strB);
        } catch (Throwable th2) {
            this.f18621d.b(strB);
            throw th2;
        }
    }

    @Override // y2.a
    public File b(u2.b bVar) throws Throwable {
        String strB = this.f18618a.b(bVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(bVar);
        }
        try {
            s2.a.e eVarV = d().V(strB);
            if (eVarV != null) {
                return eVarV.a(0);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }
}
