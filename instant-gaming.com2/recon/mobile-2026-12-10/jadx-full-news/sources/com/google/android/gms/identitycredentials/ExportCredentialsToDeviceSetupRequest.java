package com.google.android.gms.identitycredentials;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "ExportCredentialsToDeviceSetupRequestCreator")
public final class ExportCredentialsToDeviceSetupRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getRequestData", id = 2)
    private final Bundle requestData;

    @SafeParcelable.Field(getter = "getUri", id = 1)
    private final Uri uri;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ExportCredentialsToDeviceSetupRequest> CREATOR = new ExportCredentialsToDeviceSetupRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public ExportCredentialsToDeviceSetupRequest(@SafeParcelable.Param(id = 1) Uri uri, @SafeParcelable.Param(id = 2) Bundle requestData) {
        k.f(uri, "uri");
        k.f(requestData, "requestData");
        this.uri = uri;
        this.requestData = requestData;
    }

    public final Bundle getRequestData() {
        return this.requestData;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        ExportCredentialsToDeviceSetupRequestCreator.writeToParcel(this, dest, i10);
    }
}
