package h2;

import android.content.pm.PackageInfo;
import android.net.Uri;
import i2.j;
import i2.k;
import i2.l;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f13576a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f13577b = Uri.parse("");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakHashMap f13578c = new WeakHashMap();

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
