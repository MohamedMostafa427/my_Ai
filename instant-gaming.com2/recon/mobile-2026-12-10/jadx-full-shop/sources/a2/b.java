package a2;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f103a = new b();

    private b() {
    }

    public static final File a(Context context) {
        j.f(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        j.e(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }
}
