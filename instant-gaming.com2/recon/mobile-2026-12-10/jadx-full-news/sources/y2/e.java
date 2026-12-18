package y2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f18603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18604c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s2.a f18606e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18605d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f18602a = new j();

    protected e(File file, long j10) {
        this.f18603b = file;
        this.f18604c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized s2.a d() {
        try {
            if (this.f18606e == null) {
                this.f18606e = s2.a.c0(this.f18603b, 1, 1, this.f18604c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18606e;
    }

    @Override // y2.a
    public void a(u2.b bVar, a.b bVar2) {
        String strB = this.f18602a.b(bVar);
        this.f18605d.a(strB);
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
            this.f18605d.b(strB);
        } catch (Throwable th2) {
            this.f18605d.b(strB);
            throw th2;
        }
    }

    @Override // y2.a
    public File b(u2.b bVar) throws Throwable {
        String strB = this.f18602a.b(bVar);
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
