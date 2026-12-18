package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10651a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10652c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f10653e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f10654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f10655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f10656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f10657k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10654h = i10;
        this.f10655i = i11;
        this.f10656j = i12;
        this.f10653e = i13;
        this.f10657k = c(i10);
        this.f10651a = new b(59);
        this.f10652c = new b(i13 == 1 ? 23 : 12);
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
        return this.f10654h == timeModel.f10654h && this.f10655i == timeModel.f10655i && this.f10653e == timeModel.f10653e && this.f10656j == timeModel.f10656j;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10653e), Integer.valueOf(this.f10654h), Integer.valueOf(this.f10655i), Integer.valueOf(this.f10656j)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10654h);
        parcel.writeInt(this.f10655i);
        parcel.writeInt(this.f10656j);
        parcel.writeInt(this.f10653e);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
