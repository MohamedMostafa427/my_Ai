package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareCameraEffectContent extends ShareContent<ShareCameraEffectContent, Object> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CameraEffectArguments f8766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CameraEffectTextures f8767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f8764n = new b(null);
    public static final Parcelable.Creator<ShareCameraEffectContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareCameraEffectContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ShareCameraEffectContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareCameraEffectContent[] newArray(int i10) {
            return new ShareCameraEffectContent[i10];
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
    public ShareCameraEffectContent(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8765k = parcel.readString();
        this.f8766l = new CameraEffectArguments.a().c(parcel).a();
        this.f8767m = new CameraEffectTextures.a().c(parcel).a();
    }

    public final CameraEffectArguments h() {
        return this.f8766l;
    }

    public final String i() {
        return this.f8765k;
    }

    public final CameraEffectTextures j() {
        return this.f8767m;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f8765k);
        out.writeParcelable(this.f8766l, 0);
        out.writeParcelable(this.f8767m, 0);
    }
}
