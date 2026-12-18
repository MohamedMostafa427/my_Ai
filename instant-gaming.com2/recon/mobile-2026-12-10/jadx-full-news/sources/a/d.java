package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.instantgaming.android.news.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f68a;

    public d(Context context) {
        this.f68a = context;
    }

    public PackageInfo a() {
        try {
            return this.f68a.getPackageManager().getPackageInfo(this.f68a.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return null;
        }
    }

    public String b() {
        String str = this.f68a.getString(R.string.user_agent) + " " + a().versionName;
        return str != null ? str : "";
    }

    public boolean c() {
        return (this.f68a.getApplicationInfo().flags & 2) != 0;
    }
}
