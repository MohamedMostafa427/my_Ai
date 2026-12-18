package c6;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x extends s implements y {
    public x() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetModuleServiceCallback");
    }

    @Override // c6.s
    protected final boolean q0(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 2:
                int i12 = parcel.readInt();
                Bundle bundle = (Bundle) t.a(parcel, Bundle.CREATOR);
                t.b(parcel);
                m(i12, bundle);
                return true;
            case 3:
                int i13 = parcel.readInt();
                Bundle bundle2 = (Bundle) t.a(parcel, Bundle.CREATOR);
                t.b(parcel);
                G(i13, bundle2);
                return true;
            case 4:
                int i14 = parcel.readInt();
                Bundle bundle3 = (Bundle) t.a(parcel, Bundle.CREATOR);
                t.b(parcel);
                b(i14, bundle3);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                t.b(parcel);
                r(arrayListCreateTypedArrayList);
                return true;
            case 6:
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) t.a(parcel, creator);
                Bundle bundle5 = (Bundle) t.a(parcel, creator);
                t.b(parcel);
                t(bundle4, bundle5);
                return true;
            case 7:
                Bundle bundle6 = (Bundle) t.a(parcel, Bundle.CREATOR);
                t.b(parcel);
                Q(bundle6);
                return true;
            case 8:
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle7 = (Bundle) t.a(parcel, creator2);
                Bundle bundle8 = (Bundle) t.a(parcel, creator2);
                t.b(parcel);
                w(bundle7, bundle8);
                return true;
            case 9:
            default:
                return false;
            case 10:
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle9 = (Bundle) t.a(parcel, creator3);
                Bundle bundle10 = (Bundle) t.a(parcel, creator3);
                t.b(parcel);
                C(bundle9, bundle10);
                return true;
            case 11:
                Parcelable.Creator creator4 = Bundle.CREATOR;
                Bundle bundle11 = (Bundle) t.a(parcel, creator4);
                Bundle bundle12 = (Bundle) t.a(parcel, creator4);
                t.b(parcel);
                j(bundle11, bundle12);
                return true;
            case 12:
                Parcelable.Creator creator5 = Bundle.CREATOR;
                Bundle bundle13 = (Bundle) t.a(parcel, creator5);
                Bundle bundle14 = (Bundle) t.a(parcel, creator5);
                t.b(parcel);
                X(bundle13, bundle14);
                return true;
            case 13:
                Parcelable.Creator creator6 = Bundle.CREATOR;
                Bundle bundle15 = (Bundle) t.a(parcel, creator6);
                Bundle bundle16 = (Bundle) t.a(parcel, creator6);
                t.b(parcel);
                S(bundle15, bundle16);
                return true;
            case 14:
                Parcelable.Creator creator7 = Bundle.CREATOR;
                Bundle bundle17 = (Bundle) t.a(parcel, creator7);
                Bundle bundle18 = (Bundle) t.a(parcel, creator7);
                t.b(parcel);
                M(bundle17, bundle18);
                return true;
            case 15:
                Bundle bundle19 = (Bundle) t.a(parcel, Bundle.CREATOR);
                t.b(parcel);
                a(bundle19);
                return true;
        }
    }
}
