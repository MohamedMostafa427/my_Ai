package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static v f720d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f723c = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f725b;

        a() {
        }
    }

    v(Context context, LocationManager locationManager) {
        this.f721a = context;
        this.f722b = locationManager;
    }

    static v a(Context context) {
        if (f720d == null) {
            Context applicationContext = context.getApplicationContext();
            f720d = new v(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f720d;
    }

    private Location b() {
        Location locationC = d0.d.b(this.f721a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = d0.d.b(this.f721a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f722b.isProviderEnabled(str)) {
                return this.f722b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean e() {
        return this.f723c.f725b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f723c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        u uVarB = u.b();
        uVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        uVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = uVarB.f719c == 1;
        long j11 = uVarB.f718b;
        long j12 = uVarB.f717a;
        uVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = uVarB.f718b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f724a = z10;
        aVar.f725b = j10;
    }

    boolean d() {
        a aVar = this.f723c;
        if (e()) {
            return aVar.f724a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f724a;
        }
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
