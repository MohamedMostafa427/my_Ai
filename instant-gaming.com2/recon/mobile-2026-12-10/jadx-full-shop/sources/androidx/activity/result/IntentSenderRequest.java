package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentSender f510a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f511c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f512e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f509i = new c(null);
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntentSender f514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f517d;

        public a(IntentSender intentSender) {
            j.f(intentSender, "intentSender");
            this.f514a = intentSender;
        }

        public final IntentSenderRequest a() {
            return new IntentSenderRequest(this.f514a, this.f515b, this.f516c, this.f517d);
        }

        public final a b(Intent intent) {
            this.f515b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f517d = i10;
            this.f516c = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel inParcel) {
            j.f(inParcel, "inParcel");
            return new IntentSenderRequest(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i10) {
            return new IntentSenderRequest[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(f fVar) {
            this();
        }

        private c() {
        }
    }

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i10, int i11) {
        j.f(intentSender, "intentSender");
        this.f510a = intentSender;
        this.f511c = intent;
        this.f512e = i10;
        this.f513h = i11;
    }

    public final Intent a() {
        return this.f511c;
    }

    public final int b() {
        return this.f512e;
    }

    public final int c() {
        return this.f513h;
    }

    public final IntentSender d() {
        return this.f510a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        dest.writeParcelable(this.f510a, i10);
        dest.writeParcelable(this.f511c, i10);
        dest.writeInt(this.f512e);
        dest.writeInt(this.f513h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IntentSenderRequest(Parcel parcel) {
        j.f(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        j.c(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
