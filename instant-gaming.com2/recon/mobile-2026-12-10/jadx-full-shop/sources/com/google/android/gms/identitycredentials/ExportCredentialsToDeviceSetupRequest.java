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
@SafeParcelable.Class(creator = "ExportCredentialsToDeviceSetupRequestCreator")
public final class ExportCredentialsToDeviceSetupRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getRequestData", id = 2)
    private final Bundle requestData;

    @SafeParcelable.Field(getter = "getUri", id = 1)
    private final Uri uri;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ExportCredentialsToDeviceSetupRequest> CREATOR = new ExportCredentialsToDeviceSetupRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public ExportCredentialsToDeviceSetupRequest(@SafeParcelable.Param(id = 1) Uri uri, @SafeParcelable.Param(id = 2) Bundle requestData) {
        j.f(uri, "uri");
        j.f(requestData, "requestData");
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
        j.f(dest, "dest");
        ExportCredentialsToDeviceSetupRequestCreator.writeToParcel(this, dest, i10);
    }
}
