package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ShareMessengerURLActionButton extends ShareMessengerActionButton {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f8781c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f8782e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f8783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f8784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WebviewHeightRatio f8785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f8780k = new b(null);
    public static final Parcelable.Creator<ShareMessengerURLActionButton> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum WebviewHeightRatio {
        WebviewHeightRatioFull,
        WebviewHeightRatioTall,
        WebviewHeightRatioCompact
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ShareMessengerURLActionButton(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton[] newArray(int i10) {
            return new ShareMessengerURLActionButton[i10];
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessengerURLActionButton(Parcel parcel) {
        super(parcel);
        k.f(parcel, "parcel");
        this.f8781c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8783h = parcel.readByte() != 0;
        this.f8782e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8785j = (WebviewHeightRatio) parcel.readSerializable();
        this.f8784i = parcel.readByte() != 0;
    }

    @Override // com.facebook.share.model.ShareMessengerActionButton, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeParcelable(this.f8781c, 0);
        dest.writeByte(this.f8783h ? (byte) 1 : (byte) 0);
        dest.writeParcelable(this.f8782e, 0);
        dest.writeSerializable(this.f8785j);
        dest.writeByte(this.f8783h ? (byte) 1 : (byte) 0);
    }
}
