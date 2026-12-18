package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f3527a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f3528c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int[] f3529e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int[] f3530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f3531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f3532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f3533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f3534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final CharSequence f3535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f3536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final CharSequence f3537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final ArrayList f3538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList f3539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f3540r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }
    }

    BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.f3744c.size();
        this.f3527a = new int[size * 6];
        if (!aVar.f3750i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3528c = new ArrayList(size);
        this.f3529e = new int[size];
        this.f3530h = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            h0.a aVar2 = (h0.a) aVar.f3744c.get(i11);
            int i12 = i10 + 1;
            this.f3527a[i10] = aVar2.f3761a;
            ArrayList arrayList = this.f3528c;
            Fragment fragment = aVar2.f3762b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f3527a;
            iArr[i12] = aVar2.f3763c ? 1 : 0;
            iArr[i10 + 2] = aVar2.f3764d;
            iArr[i10 + 3] = aVar2.f3765e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar2.f3766f;
            i10 += 6;
            iArr[i13] = aVar2.f3767g;
            this.f3529e[i11] = aVar2.f3768h.ordinal();
            this.f3530h[i11] = aVar2.f3769i.ordinal();
        }
        this.f3531i = aVar.f3749h;
        this.f3532j = aVar.f3752k;
        this.f3533k = aVar.f3699v;
        this.f3534l = aVar.f3753l;
        this.f3535m = aVar.f3754m;
        this.f3536n = aVar.f3755n;
        this.f3537o = aVar.f3756o;
        this.f3538p = aVar.f3757p;
        this.f3539q = aVar.f3758q;
        this.f3540r = aVar.f3759r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f3527a.length) {
                aVar.f3749h = this.f3531i;
                aVar.f3752k = this.f3532j;
                aVar.f3750i = true;
                aVar.f3753l = this.f3534l;
                aVar.f3754m = this.f3535m;
                aVar.f3755n = this.f3536n;
                aVar.f3756o = this.f3537o;
                aVar.f3757p = this.f3538p;
                aVar.f3758q = this.f3539q;
                aVar.f3759r = this.f3540r;
                return;
            }
            h0.a aVar2 = new h0.a();
            int i12 = i10 + 1;
            aVar2.f3761a = this.f3527a[i10];
            if (FragmentManager.H0(2)) {
                Objects.toString(aVar);
                int i13 = this.f3527a[i12];
            }
            aVar2.f3768h = Lifecycle.State.values()[this.f3529e[i11]];
            aVar2.f3769i = Lifecycle.State.values()[this.f3530h[i11]];
            int[] iArr = this.f3527a;
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar2.f3763c = z10;
            int i15 = iArr[i14];
            aVar2.f3764d = i15;
            int i16 = iArr[i10 + 3];
            aVar2.f3765e = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            aVar2.f3766f = i18;
            i10 += 6;
            int i19 = iArr[i17];
            aVar2.f3767g = i19;
            aVar.f3745d = i15;
            aVar.f3746e = i16;
            aVar.f3747f = i18;
            aVar.f3748g = i19;
            aVar.e(aVar2);
            i11++;
        }
    }

    public androidx.fragment.app.a b(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f3699v = this.f3533k;
        for (int i10 = 0; i10 < this.f3528c.size(); i10++) {
            String str = (String) this.f3528c.get(i10);
            if (str != null) {
                ((h0.a) aVar.f3744c.get(i10)).f3762b = fragmentManager.e0(str);
            }
        }
        aVar.r(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f3527a);
        parcel.writeStringList(this.f3528c);
        parcel.writeIntArray(this.f3529e);
        parcel.writeIntArray(this.f3530h);
        parcel.writeInt(this.f3531i);
        parcel.writeString(this.f3532j);
        parcel.writeInt(this.f3533k);
        parcel.writeInt(this.f3534l);
        TextUtils.writeToParcel(this.f3535m, parcel, 0);
        parcel.writeInt(this.f3536n);
        TextUtils.writeToParcel(this.f3537o, parcel, 0);
        parcel.writeStringList(this.f3538p);
        parcel.writeStringList(this.f3539q);
        parcel.writeInt(this.f3540r ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f3527a = parcel.createIntArray();
        this.f3528c = parcel.createStringArrayList();
        this.f3529e = parcel.createIntArray();
        this.f3530h = parcel.createIntArray();
        this.f3531i = parcel.readInt();
        this.f3532j = parcel.readString();
        this.f3533k = parcel.readInt();
        this.f3534l = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3535m = (CharSequence) creator.createFromParcel(parcel);
        this.f3536n = parcel.readInt();
        this.f3537o = (CharSequence) creator.createFromParcel(parcel);
        this.f3538p = parcel.createStringArrayList();
        this.f3539q = parcel.createStringArrayList();
        this.f3540r = parcel.readInt() != 0;
    }
}
