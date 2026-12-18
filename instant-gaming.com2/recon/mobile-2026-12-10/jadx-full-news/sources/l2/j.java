package l2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15451a;

    static {
        String strI = t.i("NetworkStateTracker");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f15451a = strI;
    }

    public static final g a(Context context, o2.b taskExecutor) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(taskExecutor, "taskExecutor");
        return new i(context, taskExecutor);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public static final androidx.work.impl.constraints.g c(ConnectivityManager connectivityManager, boolean z10) {
        boolean z11;
        SecurityException securityException;
        boolean z12;
        kotlin.jvm.internal.k.f(connectivityManager, "connectivityManager");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z13 = false;
            if (activeNetworkInfo == null) {
                z12 = true;
                boolean zE = e(connectivityManager);
                boolean zA = k0.a.a(connectivityManager);
                if (activeNetworkInfo != null) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                z11 = z10;
                return new androidx.work.impl.constraints.g(z13, zE, zA, z12, z11);
            }
            try {
                if (activeNetworkInfo.isConnected()) {
                    z13 = true;
                    z12 = true;
                } else {
                    z12 = true;
                }
                boolean zE2 = e(connectivityManager);
                boolean zA2 = k0.a.a(connectivityManager);
                if (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) {
                    z12 = false;
                }
                z11 = z10;
                try {
                    return new androidx.work.impl.constraints.g(z13, zE2, zA2, z12, z11);
                } catch (SecurityException e10) {
                    e = e10;
                    securityException = e;
                    t.e().d(f15451a, "Unable to get active network state", securityException);
                    return new androidx.work.impl.constraints.g(false, false, false, true, z11);
                }
            } catch (SecurityException e11) {
                securityException = e11;
                z11 = z10;
            }
        } catch (SecurityException e12) {
            e = e12;
            z11 = z10;
        }
        t.e().d(f15451a, "Unable to get active network state", securityException);
        return new androidx.work.impl.constraints.g(false, false, false, true, z11);
    }

    public static final androidx.work.impl.constraints.g d(NetworkCapabilities capabilities, boolean z10) {
        kotlin.jvm.internal.k.f(capabilities, "capabilities");
        return new androidx.work.impl.constraints.g(capabilities.hasCapability(12), capabilities.hasCapability(16), !capabilities.hasCapability(11), capabilities.hasCapability(18), z10);
    }

    public static final boolean e(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.k.f(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e10) {
            t.e().d(f15451a, "Unable to validate active network", e10);
            return false;
        }
    }
}
