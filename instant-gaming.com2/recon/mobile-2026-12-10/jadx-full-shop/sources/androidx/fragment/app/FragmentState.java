package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f3650a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f3651c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f3652e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f3653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f3654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f3655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f3656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f3657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f3658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f3659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final int f3660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final String f3661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f3662q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f3663r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }
    }

    FragmentState(Fragment fragment) {
        this.f3650a = fragment.getClass().getName();
        this.f3651c = fragment.mWho;
        this.f3652e = fragment.mFromLayout;
        this.f3653h = fragment.mFragmentId;
        this.f3654i = fragment.mContainerId;
        this.f3655j = fragment.mTag;
        this.f3656k = fragment.mRetainInstance;
        this.f3657l = fragment.mRemoving;
        this.f3658m = fragment.mDetached;
        this.f3659n = fragment.mHidden;
        this.f3660o = fragment.mMaxState.ordinal();
        this.f3661p = fragment.mTargetWho;
        this.f3662q = fragment.mTargetRequestCode;
        this.f3663r = fragment.mUserVisibleHint;
    }

    Fragment a(t tVar, ClassLoader classLoader) {
        Fragment fragmentA = tVar.a(classLoader, this.f3650a);
        fragmentA.mWho = this.f3651c;
        fragmentA.mFromLayout = this.f3652e;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f3653h;
        fragmentA.mContainerId = this.f3654i;
        fragmentA.mTag = this.f3655j;
        fragmentA.mRetainInstance = this.f3656k;
        fragmentA.mRemoving = this.f3657l;
        fragmentA.mDetached = this.f3658m;
        fragmentA.mHidden = this.f3659n;
        fragmentA.mMaxState = Lifecycle.State.values()[this.f3660o];
        fragmentA.mTargetWho = this.f3661p;
        fragmentA.mTargetRequestCode = this.f3662q;
        fragmentA.mUserVisibleHint = this.f3663r;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3650a);
        sb.append(" (");
        sb.append(this.f3651c);
        sb.append(")}:");
        if (this.f3652e) {
            sb.append(" fromLayout");
        }
        if (this.f3654i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3654i));
        }
        String str = this.f3655j;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3655j);
        }
        if (this.f3656k) {
            sb.append(" retainInstance");
        }
        if (this.f3657l) {
            sb.append(" removing");
        }
        if (this.f3658m) {
            sb.append(" detached");
        }
        if (this.f3659n) {
            sb.append(" hidden");
        }
        if (this.f3661p != null) {
            sb.append(" targetWho=");
            sb.append(this.f3661p);
            sb.append(" targetRequestCode=");
            sb.append(this.f3662q);
        }
        if (this.f3663r) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3650a);
        parcel.writeString(this.f3651c);
        parcel.writeInt(this.f3652e ? 1 : 0);
        parcel.writeInt(this.f3653h);
        parcel.writeInt(this.f3654i);
        parcel.writeString(this.f3655j);
        parcel.writeInt(this.f3656k ? 1 : 0);
        parcel.writeInt(this.f3657l ? 1 : 0);
        parcel.writeInt(this.f3658m ? 1 : 0);
        parcel.writeInt(this.f3659n ? 1 : 0);
        parcel.writeInt(this.f3660o);
        parcel.writeString(this.f3661p);
        parcel.writeInt(this.f3662q);
        parcel.writeInt(this.f3663r ? 1 : 0);
    }

    FragmentState(Parcel parcel) {
        this.f3650a = parcel.readString();
        this.f3651c = parcel.readString();
        this.f3652e = parcel.readInt() != 0;
        this.f3653h = parcel.readInt();
        this.f3654i = parcel.readInt();
        this.f3655j = parcel.readString();
        this.f3656k = parcel.readInt() != 0;
        this.f3657l = parcel.readInt() != 0;
        this.f3658m = parcel.readInt() != 0;
        this.f3659n = parcel.readInt() != 0;
        this.f3660o = parcel.readInt();
        this.f3661p = parcel.readString();
        this.f3662q = parcel.readInt();
        this.f3663r = parcel.readInt() != 0;
    }
}
