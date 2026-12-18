package q2;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
