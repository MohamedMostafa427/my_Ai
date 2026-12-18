package com.facebook.gamingservices;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import g7.c;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class Tournament implements ShareModel {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("id")
    public final String f7864a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("tournament_title")
    public final String f7865c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("tournament_payload")
    public final String f7866e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("tournament_end_time")
    public String f7867h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(f fVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Tournament createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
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
        k.f(identifier, "identifier");
        this.f7864a = identifier;
        this.f7867h = str;
        this.f7865c = str2;
        this.f7866e = str3;
        a(str != null ? h4.a.f13573a.a(str) : null);
    }

    private final void a(ZonedDateTime zonedDateTime) {
        if (zonedDateTime != null) {
            this.f7867h = zonedDateTime.format(DateTimeFormatter.ISO_DATE_TIME);
            a(zonedDateTime);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeString(this.f7864a);
        out.writeString(this.f7867h);
        out.writeString(this.f7865c);
        out.writeString(this.f7866e);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Tournament(Parcel parcel) {
        this(parcel.toString(), parcel.toString(), parcel.toString(), parcel.toString());
        k.f(parcel, "parcel");
    }
}
