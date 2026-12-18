package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppGroupCreationContent implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8733a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8734c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AppGroupPrivacy f8735e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f8732h = new b(null);
    public static final Parcelable.Creator<AppGroupCreationContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum AppGroupPrivacy {
        Open,
        Closed
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppGroupCreationContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new AppGroupCreationContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppGroupCreationContent[] newArray(int i10) {
            return new AppGroupCreationContent[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public AppGroupCreationContent(Parcel parcel) {
        j.f(parcel, "parcel");
        this.f8733a = parcel.readString();
        this.f8734c = parcel.readString();
        this.f8735e = (AppGroupPrivacy) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        out.writeString(this.f8733a);
        out.writeString(this.f8734c);
        out.writeSerializable(this.f8735e);
    }
}
