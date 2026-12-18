package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "GetCredentialTransferCapabilitiesRequestCreator")
public final class GetCredentialTransferCapabilitiesRequest extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getRequestData", id = 1)
    private final Bundle requestData;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<GetCredentialTransferCapabilitiesRequest> CREATOR = new GetCredentialTransferCapabilitiesRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public GetCredentialTransferCapabilitiesRequest(@SafeParcelable.Param(id = 1) Bundle requestData) {
        k.f(requestData, "requestData");
        this.requestData = requestData;
    }

    public final Bundle getRequestData() {
        return this.requestData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        GetCredentialTransferCapabilitiesRequestCreator.writeToParcel(this, dest, i10);
    }
}
