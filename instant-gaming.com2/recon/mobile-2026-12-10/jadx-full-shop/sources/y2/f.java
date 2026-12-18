package y2;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f18623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f18624b;

        a(Context context, String str) {
            this.f18623a = context;
            this.f18624b = str;
        }

        @Override // y2.d.a
        public File a() {
            File cacheDir = this.f18623a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f18624b != null ? new File(cacheDir, this.f18624b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
