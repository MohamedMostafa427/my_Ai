package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentSender f515a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f516c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f517e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f514i = new c(null);
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntentSender f519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f522d;

        public a(IntentSender intentSender) {
            k.f(intentSender, "intentSender");
            this.f519a = intentSender;
        }

        public final IntentSenderRequest a() {
            return new IntentSenderRequest(this.f519a, this.f520b, this.f521c, this.f522d);
        }

        public final a b(Intent intent) {
            this.f520b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f522d = i10;
            this.f521c = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel inParcel) {
            k.f(inParcel, "inParcel");
            return new IntentSenderRequest(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i10) {
            return new IntentSenderRequest[i10];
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

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i10, int i11) {
        k.f(intentSender, "intentSender");
        this.f515a = intentSender;
        this.f516c = intent;
        this.f517e = i10;
        this.f518h = i11;
    }

    public final Intent a() {
        return this.f516c;
    }

    public final int b() {
        return this.f517e;
    }

    public final int c() {
        return this.f518h;
    }

    public final IntentSender d() {
        return this.f515a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        dest.writeParcelable(this.f515a, i10);
        dest.writeParcelable(this.f516c, i10);
        dest.writeInt(this.f517e);
        dest.writeInt(this.f518h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IntentSenderRequest(Parcel parcel) {
        k.f(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        k.c(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
