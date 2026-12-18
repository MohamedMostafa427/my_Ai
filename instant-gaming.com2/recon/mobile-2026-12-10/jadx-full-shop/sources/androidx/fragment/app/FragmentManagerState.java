package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f3642a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f3643c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BackStackRecordState[] f3644e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f3645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f3646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ArrayList f3647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f3648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f3649l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f3646i = null;
        this.f3647j = new ArrayList();
        this.f3648k = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f3642a);
        parcel.writeStringList(this.f3643c);
        parcel.writeTypedArray(this.f3644e, i10);
        parcel.writeInt(this.f3645h);
        parcel.writeString(this.f3646i);
        parcel.writeStringList(this.f3647j);
        parcel.writeTypedList(this.f3648k);
        parcel.writeTypedList(this.f3649l);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f3646i = null;
        this.f3647j = new ArrayList();
        this.f3648k = new ArrayList();
        this.f3642a = parcel.createStringArrayList();
        this.f3643c = parcel.createStringArrayList();
        this.f3644e = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f3645h = parcel.readInt();
        this.f3646i = parcel.readString();
        this.f3647j = parcel.createStringArrayList();
        this.f3648k = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f3649l = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
