package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.collections.c0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CameraEffectArguments implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f8726a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f8725c = new c(null);
    public static final Parcelable.Creator<CameraEffectArguments> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f8727a = new Bundle();

        public CameraEffectArguments a() {
            return new CameraEffectArguments(this, null);
        }

        public final Bundle b() {
            return this.f8727a;
        }

        public final a c(Parcel parcel) {
            k.f(parcel, "parcel");
            return d((CameraEffectArguments) parcel.readParcelable(CameraEffectArguments.class.getClassLoader()));
        }

        public a d(CameraEffectArguments cameraEffectArguments) {
            if (cameraEffectArguments != null) {
                this.f8727a.putAll(cameraEffectArguments.f8726a);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CameraEffectArguments createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new CameraEffectArguments(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraEffectArguments[] newArray(int i10) {
            return new CameraEffectArguments[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(f fVar) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ CameraEffectArguments(a aVar, f fVar) {
        this(aVar);
    }

    public final Object b(String str) {
        Bundle bundle = this.f8726a;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    public final Set c() {
        Bundle bundle = this.f8726a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        return setKeySet == null ? c0.e() : setKeySet;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeBundle(this.f8726a);
    }

    private CameraEffectArguments(a aVar) {
        this.f8726a = aVar.b();
    }

    public CameraEffectArguments(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f8726a = parcel.readBundle(CameraEffectArguments.class.getClassLoader());
    }
}
