package q2;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static boolean a(Parcel parcel) {
        return parcel.readInt() == 1;
    }

    public static Parcelable b(Parcel parcel, Class cls) {
        ClassLoader classLoader = cls.getClassLoader();
        return Build.VERSION.SDK_INT >= 33 ? (Parcelable) parcel.readParcelable(classLoader, cls) : parcel.readParcelable(classLoader);
    }

    public static void c(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }
}
