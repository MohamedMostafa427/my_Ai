package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "ImportCredentialsResponseCreator")
public final class ImportCredentialsResponse extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getResponseJson", id = 1)
    private final String responseJson;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ImportCredentialsResponse> CREATOR = new ImportCredentialsResponseCreator();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public ImportCredentialsResponse(@SafeParcelable.Param(id = 1) String responseJson) {
        j.f(responseJson, "responseJson");
        this.responseJson = responseJson;
    }

    public final String getResponseJson() {
        return this.responseJson;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        ImportCredentialsResponseCreator.writeToParcel(this, dest, i10);
    }
}
