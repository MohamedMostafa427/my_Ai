package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class GameRequestContent implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8746a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8747c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f8748e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ActionType f8751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Filters f8753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f8754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f8745n = new b(null);
    public static final Parcelable.Creator<GameRequestContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum ActionType {
        SEND,
        ASKFOR,
        TURN,
        INVITE
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum Filters {
        APP_USERS,
        APP_NON_USERS,
        EVERYBODY
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GameRequestContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new GameRequestContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GameRequestContent[] newArray(int i10) {
            return new GameRequestContent[i10];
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

    public GameRequestContent(Parcel parcel) {
        j.f(parcel, "parcel");
        this.f8746a = parcel.readString();
        this.f8747c = parcel.readString();
        this.f8748e = parcel.createStringArrayList();
        this.f8749h = parcel.readString();
        this.f8750i = parcel.readString();
        this.f8751j = (ActionType) parcel.readSerializable();
        this.f8752k = parcel.readString();
        this.f8753l = (Filters) parcel.readSerializable();
        this.f8754m = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        out.writeString(this.f8746a);
        out.writeString(this.f8747c);
        out.writeStringList(this.f8748e);
        out.writeString(this.f8749h);
        out.writeString(this.f8750i);
        out.writeSerializable(this.f8751j);
        out.writeString(this.f8752k);
        out.writeSerializable(this.f8753l);
        out.writeStringList(this.f8754m);
    }
}
