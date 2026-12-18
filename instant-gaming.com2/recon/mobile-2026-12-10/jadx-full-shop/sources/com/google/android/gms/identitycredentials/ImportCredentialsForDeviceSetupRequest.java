package com.google.android.gms.identitycredentials;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "ImportCredentialsForDeviceSetupRequestCreator")
public final class ImportCredentialsForDeviceSetupRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getRequestData", id = 3)
    private final Bundle requestData;

    @SafeParcelable.Field(getter = "getRequestJson", id = 1)
    private final String requestJson;

    @SafeParcelable.Field(getter = "getUri", id = 2)
    private final Uri uri;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ImportCredentialsForDeviceSetupRequest> CREATOR = new ImportCredentialsForDeviceSetupRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public ImportCredentialsForDeviceSetupRequest(@SafeParcelable.Param(id = 1) String requestJson, @SafeParcelable.Param(id = 2) Uri uri, @SafeParcelable.Param(id = 3) Bundle requestData) {
        j.f(requestJson, "requestJson");
        j.f(uri, "uri");
        j.f(requestData, "requestData");
        this.requestJson = requestJson;
        this.uri = uri;
        this.requestData = requestData;
    }

    public final Bundle getRequestData() {
        return this.requestData;
    }

    public final String getRequestJson() {
        return this.requestJson;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        ImportCredentialsForDeviceSetupRequestCreator.writeToParcel(this, dest, i10);
    }
}
