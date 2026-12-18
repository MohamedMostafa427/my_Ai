package com.facebook.gamingservices.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ContextChooseContent implements ShareModel {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7880a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f7881c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f7882e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(f fVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContextChooseContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ContextChooseContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContextChooseContent[] newArray(int i10) {
            return new ContextChooseContent[i10];
        }

        private a() {
        }
    }

    public ContextChooseContent(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f7880a = parcel.createStringArrayList();
        this.f7881c = Integer.valueOf(parcel.readInt());
        this.f7882e = Integer.valueOf(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeStringList(this.f7880a);
        Integer num = this.f7881c;
        out.writeInt(num != null ? num.intValue() : 0);
        Integer num2 = this.f7882e;
        out.writeInt(num2 != null ? num2.intValue() : 0);
    }
}
