package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2841a = versionedParcel.p(iconCompat.f2841a, 1);
        iconCompat.f2843c = versionedParcel.j(iconCompat.f2843c, 2);
        iconCompat.f2844d = versionedParcel.r(iconCompat.f2844d, 3);
        iconCompat.f2845e = versionedParcel.p(iconCompat.f2845e, 4);
        iconCompat.f2846f = versionedParcel.p(iconCompat.f2846f, 5);
        iconCompat.f2847g = (ColorStateList) versionedParcel.r(iconCompat.f2847g, 6);
        iconCompat.f2849i = versionedParcel.t(iconCompat.f2849i, 7);
        iconCompat.f2850j = versionedParcel.t(iconCompat.f2850j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.k(versionedParcel.f());
        int i10 = iconCompat.f2841a;
        if (-1 != i10) {
            versionedParcel.F(i10, 1);
        }
        byte[] bArr = iconCompat.f2843c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2844d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i11 = iconCompat.f2845e;
        if (i11 != 0) {
            versionedParcel.F(i11, 4);
        }
        int i12 = iconCompat.f2846f;
        if (i12 != 0) {
            versionedParcel.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f2847g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f2849i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f2850j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
