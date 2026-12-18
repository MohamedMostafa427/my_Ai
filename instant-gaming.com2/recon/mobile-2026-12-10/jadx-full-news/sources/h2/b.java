package h2;

import android.content.pm.PackageInfo;
import android.net.Uri;
import i2.j;
import i2.k;
import i2.l;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f13559a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f13560b = Uri.parse("");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakHashMap f13561c = new WeakHashMap();

    public static PackageInfo a() {
        return i2.b.a();
    }

    private static l b() {
        return k.d();
    }

    public static boolean c() {
        if (j.S.d()) {
            return b().getStatics().isMultiProcessEnabled();
        }
        throw j.a();
    }
}
