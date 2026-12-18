package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2703a = (IconCompat) versionedParcel.v(remoteActionCompat.f2703a, 1);
        remoteActionCompat.f2704b = versionedParcel.l(remoteActionCompat.f2704b, 2);
        remoteActionCompat.f2705c = versionedParcel.l(remoteActionCompat.f2705c, 3);
        remoteActionCompat.f2706d = (PendingIntent) versionedParcel.r(remoteActionCompat.f2706d, 4);
        remoteActionCompat.f2707e = versionedParcel.h(remoteActionCompat.f2707e, 5);
        remoteActionCompat.f2708f = versionedParcel.h(remoteActionCompat.f2708f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f2703a, 1);
        versionedParcel.D(remoteActionCompat.f2704b, 2);
        versionedParcel.D(remoteActionCompat.f2705c, 3);
        versionedParcel.H(remoteActionCompat.f2706d, 4);
        versionedParcel.z(remoteActionCompat.f2707e, 5);
        versionedParcel.z(remoteActionCompat.f2708f, 6);
    }
}
