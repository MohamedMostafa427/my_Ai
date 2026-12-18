package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2708a = (IconCompat) versionedParcel.v(remoteActionCompat.f2708a, 1);
        remoteActionCompat.f2709b = versionedParcel.l(remoteActionCompat.f2709b, 2);
        remoteActionCompat.f2710c = versionedParcel.l(remoteActionCompat.f2710c, 3);
        remoteActionCompat.f2711d = (PendingIntent) versionedParcel.r(remoteActionCompat.f2711d, 4);
        remoteActionCompat.f2712e = versionedParcel.h(remoteActionCompat.f2712e, 5);
        remoteActionCompat.f2713f = versionedParcel.h(remoteActionCompat.f2713f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f2708a, 1);
        versionedParcel.D(remoteActionCompat.f2709b, 2);
        versionedParcel.D(remoteActionCompat.f2710c, 3);
        versionedParcel.H(remoteActionCompat.f2711d, 4);
        versionedParcel.z(remoteActionCompat.f2712e, 5);
        versionedParcel.z(remoteActionCompat.f2713f, 6);
    }
}
