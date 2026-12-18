package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f3647a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f3648c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BackStackRecordState[] f3649e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f3650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f3651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ArrayList f3652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f3653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f3654l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }
    }

    public FragmentManagerState() {
        this.f3651i = null;
        this.f3652j = new ArrayList();
        this.f3653k = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f3647a);
        parcel.writeStringList(this.f3648c);
        parcel.writeTypedArray(this.f3649e, i10);
        parcel.writeInt(this.f3650h);
        parcel.writeString(this.f3651i);
        parcel.writeStringList(this.f3652j);
        parcel.writeTypedList(this.f3653k);
        parcel.writeTypedList(this.f3654l);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f3651i = null;
        this.f3652j = new ArrayList();
        this.f3653k = new ArrayList();
        this.f3647a = parcel.createStringArrayList();
        this.f3648c = parcel.createStringArrayList();
        this.f3649e = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f3650h = parcel.readInt();
        this.f3651i = parcel.readString();
        this.f3652j = parcel.createStringArrayList();
        this.f3653k = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f3654l = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
