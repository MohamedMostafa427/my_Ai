package i6;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i6.f
    public final void d(String str, Bundle bundle, h hVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        int i10 = c.f13759a;
        parcelQ0.writeInt(1);
        bundle.writeToParcel(parcelQ0, 0);
        parcelQ0.writeStrongBinder(hVar);
        r0(2, parcelQ0);
    }
}
