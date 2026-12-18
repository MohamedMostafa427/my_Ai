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
@SafeParcelable.Class(creator = "SignalCredentialStateRequestCreator")
public final class SignalCredentialStateRequest extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getOrigin", id = 2)
    private final String origin;

    @SafeParcelable.Field(getter = "getRequestData", id = 3)
    private final Bundle requestData;

    @SafeParcelable.Field(getter = "getType", id = 1)
    private final String type;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<SignalCredentialStateRequest> CREATOR = new SignalCredentialStateRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public SignalCredentialStateRequest(@SafeParcelable.Param(id = 1) String type, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) Bundle requestData) {
        k.f(type, "type");
        k.f(requestData, "requestData");
        this.type = type;
        this.origin = str;
        this.requestData = requestData;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final Bundle getRequestData() {
        return this.requestData;
    }

    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        SignalCredentialStateRequestCreator.writeToParcel(this, dest, i10);
    }
}
