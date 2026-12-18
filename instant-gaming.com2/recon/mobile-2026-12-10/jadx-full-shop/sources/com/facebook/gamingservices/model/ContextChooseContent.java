package com.facebook.gamingservices.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ContextChooseContent implements ShareModel {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7893a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f7894c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f7895e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(f fVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContextChooseContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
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
        j.f(parcel, "parcel");
        this.f7893a = parcel.createStringArrayList();
        this.f7894c = Integer.valueOf(parcel.readInt());
        this.f7895e = Integer.valueOf(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        out.writeStringList(this.f7893a);
        Integer num = this.f7894c;
        out.writeInt(num != null ? num.intValue() : 0);
        Integer num2 = this.f7895e;
        out.writeInt(num2 != null ? num2.intValue() : 0);
    }
}
