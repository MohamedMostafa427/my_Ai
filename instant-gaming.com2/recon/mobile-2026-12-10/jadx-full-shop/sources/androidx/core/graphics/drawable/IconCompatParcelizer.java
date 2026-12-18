package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2836a = versionedParcel.p(iconCompat.f2836a, 1);
        iconCompat.f2838c = versionedParcel.j(iconCompat.f2838c, 2);
        iconCompat.f2839d = versionedParcel.r(iconCompat.f2839d, 3);
        iconCompat.f2840e = versionedParcel.p(iconCompat.f2840e, 4);
        iconCompat.f2841f = versionedParcel.p(iconCompat.f2841f, 5);
        iconCompat.f2842g = (ColorStateList) versionedParcel.r(iconCompat.f2842g, 6);
        iconCompat.f2844i = versionedParcel.t(iconCompat.f2844i, 7);
        iconCompat.f2845j = versionedParcel.t(iconCompat.f2845j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.k(versionedParcel.f());
        int i10 = iconCompat.f2836a;
        if (-1 != i10) {
            versionedParcel.F(i10, 1);
        }
        byte[] bArr = iconCompat.f2838c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2839d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i11 = iconCompat.f2840e;
        if (i11 != 0) {
            versionedParcel.F(i11, 4);
        }
        int i12 = iconCompat.f2841f;
        if (i12 != 0) {
            versionedParcel.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f2842g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f2844i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f2845j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
