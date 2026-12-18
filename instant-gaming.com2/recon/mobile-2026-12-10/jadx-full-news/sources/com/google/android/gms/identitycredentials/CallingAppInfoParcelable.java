package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CallingAppInfoParcelable implements Parcelable {
    private final String origin;
    private final List<byte[]> packageCertificates;
    private final String packageName;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<CallingAppInfoParcelable> CREATOR = new Parcelable.Creator<CallingAppInfoParcelable>() { // from class: com.google.android.gms.identitycredentials.CallingAppInfoParcelable$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CallingAppInfoParcelable createFromParcel(Parcel source) {
            k.f(source, "source");
            String string = source.readString();
            ArrayList byteArrayList = CallingAppInfoParcelable.Companion.readByteArrayList(source);
            String string2 = source.readString();
            if (string == null || byteArrayList == null) {
                return null;
            }
            return new CallingAppInfoParcelable(string, byteArrayList, string2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CallingAppInfoParcelable[] newArray(int i10) {
            return new CallingAppInfoParcelable[i10];
        }
    };

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ArrayList<byte[]> readByteArrayList(Parcel parcel) {
            int i10 = parcel.readInt();
            if (i10 < 0) {
                return null;
            }
            if (i10 == 0) {
                return new ArrayList<>();
            }
            ArrayList<byte[]> arrayList = new ArrayList<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                byte[] bArr = new byte[parcel.readInt()];
                parcel.readByteArray(bArr);
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public CallingAppInfoParcelable(String packageName, List<byte[]> packageCertificates, String str) {
        k.f(packageName, "packageName");
        k.f(packageCertificates, "packageCertificates");
        this.packageName = packageName;
        this.packageCertificates = packageCertificates;
        this.origin = str;
    }

    private final void writeByteArrayList(List<byte[]> list, Parcel parcel) {
        parcel.writeInt(list.size());
        for (byte[] bArr : list) {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final List<byte[]> getPackageCertificates() {
        return this.packageCertificates;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        dest.writeString(this.packageName);
        writeByteArrayList(this.packageCertificates, dest);
        dest.writeString(this.origin);
    }
}
