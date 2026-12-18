package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10637a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10638c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f10639e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f10640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f10641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f10642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f10643k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i10) {
            return new TimeModel[i10];
        }
    }

    public TimeModel(int i10, int i11, int i12, int i13) {
        this.f10640h = i10;
        this.f10641i = i11;
        this.f10642j = i12;
        this.f10639e = i13;
        this.f10643k = c(i10);
        this.f10637a = new b(59);
        this.f10638c = new b(i13 == 1 ? 23 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f10640h == timeModel.f10640h && this.f10641i == timeModel.f10641i && this.f10639e == timeModel.f10639e && this.f10642j == timeModel.f10642j;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10639e), Integer.valueOf(this.f10640h), Integer.valueOf(this.f10641i), Integer.valueOf(this.f10642j)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10640h);
        parcel.writeInt(this.f10641i);
        parcel.writeInt(this.f10642j);
        parcel.writeInt(this.f10639e);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
