package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareMessengerURLActionButton extends ShareMessengerActionButton {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f8795c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f8796e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f8797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f8798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WebviewHeightRatio f8799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f8794k = new b(null);
    public static final Parcelable.Creator<ShareMessengerURLActionButton> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum WebviewHeightRatio {
        WebviewHeightRatioFull,
        WebviewHeightRatioTall,
        WebviewHeightRatioCompact
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ShareMessengerURLActionButton(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton[] newArray(int i10) {
            return new ShareMessengerURLActionButton[i10];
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessengerURLActionButton(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8795c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8797h = parcel.readByte() != 0;
        this.f8796e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8799j = (WebviewHeightRatio) parcel.readSerializable();
        this.f8798i = parcel.readByte() != 0;
    }

    @Override // com.facebook.share.model.ShareMessengerActionButton, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeParcelable(this.f8795c, 0);
        dest.writeByte(this.f8797h ? (byte) 1 : (byte) 0);
        dest.writeParcelable(this.f8796e, 0);
        dest.writeSerializable(this.f8799j);
        dest.writeByte(this.f8797h ? (byte) 1 : (byte) 0);
    }
}
