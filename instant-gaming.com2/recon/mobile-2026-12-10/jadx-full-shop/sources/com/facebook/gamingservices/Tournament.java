package com.facebook.gamingservices;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import g7.c;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class Tournament implements ShareModel {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("id")
    public final String f7877a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("tournament_title")
    public final String f7878c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("tournament_payload")
    public final String f7879e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("tournament_end_time")
    public String f7880h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(f fVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Tournament createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new Tournament(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tournament[] newArray(int i10) {
            return new Tournament[i10];
        }

        private a() {
        }
    }

    public Tournament(String identifier, String str, String str2, String str3) {
        j.f(identifier, "identifier");
        this.f7877a = identifier;
        this.f7880h = str;
        this.f7878c = str2;
        this.f7879e = str3;
        a(str != null ? h4.a.f13590a.a(str) : null);
    }

    private final void a(ZonedDateTime zonedDateTime) {
        if (zonedDateTime != null) {
            this.f7880h = zonedDateTime.format(DateTimeFormatter.ISO_DATE_TIME);
            a(zonedDateTime);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        out.writeString(this.f7877a);
        out.writeString(this.f7880h);
        out.writeString(this.f7878c);
        out.writeString(this.f7879e);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Tournament(Parcel parcel) {
        this(parcel.toString(), parcel.toString(), parcel.toString(), parcel.toString());
        j.f(parcel, "parcel");
    }
}
