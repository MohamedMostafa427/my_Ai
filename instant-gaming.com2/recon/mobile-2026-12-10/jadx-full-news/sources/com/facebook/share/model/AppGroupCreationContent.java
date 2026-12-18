package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AppGroupCreationContent implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8719a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8720c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AppGroupPrivacy f8721e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f8718h = new b(null);
    public static final Parcelable.Creator<AppGroupCreationContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum AppGroupPrivacy {
        Open,
        Closed
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppGroupCreationContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new AppGroupCreationContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppGroupCreationContent[] newArray(int i10) {
            return new AppGroupCreationContent[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public AppGroupCreationContent(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f8719a = parcel.readString();
        this.f8720c = parcel.readString();
        this.f8721e = (AppGroupPrivacy) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeString(this.f8719a);
        out.writeString(this.f8720c);
        out.writeSerializable(this.f8721e);
    }
}
