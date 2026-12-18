package y2;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f18607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f18608b;

        a(Context context, String str) {
            this.f18607a = context;
            this.f18608b = str;
        }

        @Override // y2.d.a
        public File a() {
            File cacheDir = this.f18607a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f18608b != null ? new File(cacheDir, this.f18608b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
