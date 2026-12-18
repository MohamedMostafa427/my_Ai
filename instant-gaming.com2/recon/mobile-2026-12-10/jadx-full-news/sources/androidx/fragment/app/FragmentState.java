package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f3655a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f3656c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f3657e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f3658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f3659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f3660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f3661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f3662l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f3663m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f3664n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final int f3665o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final String f3666p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f3667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f3668r;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        this.f3655a = fragment.getClass().getName();
        this.f3656c = fragment.mWho;
        this.f3657e = fragment.mFromLayout;
        this.f3658h = fragment.mFragmentId;
        this.f3659i = fragment.mContainerId;
        this.f3660j = fragment.mTag;
        this.f3661k = fragment.mRetainInstance;
        this.f3662l = fragment.mRemoving;
        this.f3663m = fragment.mDetached;
        this.f3664n = fragment.mHidden;
        this.f3665o = fragment.mMaxState.ordinal();
        this.f3666p = fragment.mTargetWho;
        this.f3667q = fragment.mTargetRequestCode;
        this.f3668r = fragment.mUserVisibleHint;
    }

    Fragment a(t tVar, ClassLoader classLoader) {
        Fragment fragmentA = tVar.a(classLoader, this.f3655a);
        fragmentA.mWho = this.f3656c;
        fragmentA.mFromLayout = this.f3657e;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f3658h;
        fragmentA.mContainerId = this.f3659i;
        fragmentA.mTag = this.f3660j;
        fragmentA.mRetainInstance = this.f3661k;
        fragmentA.mRemoving = this.f3662l;
        fragmentA.mDetached = this.f3663m;
        fragmentA.mHidden = this.f3664n;
        fragmentA.mMaxState = Lifecycle.State.values()[this.f3665o];
        fragmentA.mTargetWho = this.f3666p;
        fragmentA.mTargetRequestCode = this.f3667q;
        fragmentA.mUserVisibleHint = this.f3668r;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3655a);
        sb.append(" (");
        sb.append(this.f3656c);
        sb.append(")}:");
        if (this.f3657e) {
            sb.append(" fromLayout");
        }
        if (this.f3659i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3659i));
        }
        String str = this.f3660j;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3660j);
        }
        if (this.f3661k) {
            sb.append(" retainInstance");
        }
        if (this.f3662l) {
            sb.append(" removing");
        }
        if (this.f3663m) {
            sb.append(" detached");
        }
        if (this.f3664n) {
            sb.append(" hidden");
        }
        if (this.f3666p != null) {
            sb.append(" targetWho=");
            sb.append(this.f3666p);
            sb.append(" targetRequestCode=");
            sb.append(this.f3667q);
        }
        if (this.f3668r) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3655a);
        parcel.writeString(this.f3656c);
        parcel.writeInt(this.f3657e ? 1 : 0);
        parcel.writeInt(this.f3658h);
        parcel.writeInt(this.f3659i);
        parcel.writeString(this.f3660j);
        parcel.writeInt(this.f3661k ? 1 : 0);
        parcel.writeInt(this.f3662l ? 1 : 0);
        parcel.writeInt(this.f3663m ? 1 : 0);
        parcel.writeInt(this.f3664n ? 1 : 0);
        parcel.writeInt(this.f3665o);
        parcel.writeString(this.f3666p);
        parcel.writeInt(this.f3667q);
        parcel.writeInt(this.f3668r ? 1 : 0);
    }

    FragmentState(Parcel parcel) {
        this.f3655a = parcel.readString();
        this.f3656c = parcel.readString();
        this.f3657e = parcel.readInt() != 0;
        this.f3658h = parcel.readInt();
        this.f3659i = parcel.readInt();
        this.f3660j = parcel.readString();
        this.f3661k = parcel.readInt() != 0;
        this.f3662l = parcel.readInt() != 0;
        this.f3663m = parcel.readInt() != 0;
        this.f3664n = parcel.readInt() != 0;
        this.f3665o = parcel.readInt();
        this.f3666p = parcel.readString();
        this.f3667q = parcel.readInt();
        this.f3668r = parcel.readInt() != 0;
    }
}
