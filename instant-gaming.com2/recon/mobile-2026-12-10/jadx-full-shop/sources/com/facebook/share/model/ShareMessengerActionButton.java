package com.facebook.share.model;

import android.os.Parcel;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShareMessengerActionButton implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8793a;

    public ShareMessengerActionButton(Parcel parcel) {
        j.f(parcel, "parcel");
        this.f8793a = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        dest.writeString(this.f8793a);
    }
}
