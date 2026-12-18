package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class GameRequestContent implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8732a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8733c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f8734e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ActionType f8737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Filters f8739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f8740m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f8731n = new b(null);
    public static final Parcelable.Creator<GameRequestContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum ActionType {
        SEND,
        ASKFOR,
        TURN,
        INVITE
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Filters {
        APP_USERS,
        APP_NON_USERS,
        EVERYBODY
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GameRequestContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new GameRequestContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GameRequestContent[] newArray(int i10) {
            return new GameRequestContent[i10];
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

    public GameRequestContent(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f8732a = parcel.readString();
        this.f8733c = parcel.readString();
        this.f8734e = parcel.createStringArrayList();
        this.f8735h = parcel.readString();
        this.f8736i = parcel.readString();
        this.f8737j = (ActionType) parcel.readSerializable();
        this.f8738k = parcel.readString();
        this.f8739l = (Filters) parcel.readSerializable();
        this.f8740m = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeString(this.f8732a);
        out.writeString(this.f8733c);
        out.writeStringList(this.f8734e);
        out.writeString(this.f8735h);
        out.writeString(this.f8736i);
        out.writeSerializable(this.f8737j);
        out.writeString(this.f8738k);
        out.writeSerializable(this.f8739l);
        out.writeStringList(this.f8740m);
    }
}
