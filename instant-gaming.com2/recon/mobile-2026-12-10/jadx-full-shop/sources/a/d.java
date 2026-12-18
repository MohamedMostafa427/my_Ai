package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.instantgaming.android.R;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f69a;

    public d(Context context) {
        this.f69a = context;
    }

    public PackageInfo a() {
        try {
            return this.f69a.getPackageManager().getPackageInfo(this.f69a.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return null;
        }
    }

    public String b() {
        String str = this.f69a.getString(R.string.user_agent) + " " + a().versionName;
        return str != null ? str : "";
    }

    public boolean c() {
        return (this.f69a.getApplicationInfo().flags & 2) != 0;
    }
}
