package com.facebook.share.model;

import android.os.Parcel;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShareMessengerActionButton implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8779a;

    public ShareMessengerActionButton(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f8779a = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        dest.writeString(this.f8779a);
    }
}
