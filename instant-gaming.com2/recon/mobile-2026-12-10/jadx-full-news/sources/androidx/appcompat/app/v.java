package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static v f725d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f728c = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f730b;

        a() {
        }
    }

    v(Context context, LocationManager locationManager) {
        this.f726a = context;
        this.f727b = locationManager;
    }

    static v a(Context context) {
        if (f725d == null) {
            Context applicationContext = context.getApplicationContext();
            f725d = new v(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f725d;
    }

    private Location b() {
        Location locationC = d0.d.b(this.f726a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = d0.d.b(this.f726a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f727b.isProviderEnabled(str)) {
                return this.f727b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean e() {
        return this.f728c.f730b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f728c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        u uVarB = u.b();
        uVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        uVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = uVarB.f724c == 1;
        long j11 = uVarB.f723b;
        long j12 = uVarB.f722a;
        uVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = uVarB.f723b;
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
        aVar.f729a = z10;
        aVar.f730b = j10;
    }

    boolean d() {
        a aVar = this.f728c;
        if (e()) {
            return aVar.f729a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f729a;
        }
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
