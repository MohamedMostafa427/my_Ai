package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public SignalCredentialStateRequest(@SafeParcelable.Param(id = 1) String type, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) Bundle requestData) {
        j.f(type, "type");
        j.f(requestData, "requestData");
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
        j.f(dest, "dest");
        SignalCredentialStateRequestCreator.writeToParcel(this, dest, i10);
    }
}
