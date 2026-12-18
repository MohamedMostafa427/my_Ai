package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f3532a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f3533c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int[] f3534e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int[] f3535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f3536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f3537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f3538k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f3539l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final CharSequence f3540m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f3541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final CharSequence f3542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final ArrayList f3543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList f3544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f3545r;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        int size = aVar.f3749c.size();
        this.f3532a = new int[size * 6];
        if (!aVar.f3755i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3533c = new ArrayList(size);
        this.f3534e = new int[size];
        this.f3535h = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            h0.a aVar2 = (h0.a) aVar.f3749c.get(i11);
            int i12 = i10 + 1;
            this.f3532a[i10] = aVar2.f3766a;
            ArrayList arrayList = this.f3533c;
            Fragment fragment = aVar2.f3767b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f3532a;
            iArr[i12] = aVar2.f3768c ? 1 : 0;
            iArr[i10 + 2] = aVar2.f3769d;
            iArr[i10 + 3] = aVar2.f3770e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar2.f3771f;
            i10 += 6;
            iArr[i13] = aVar2.f3772g;
            this.f3534e[i11] = aVar2.f3773h.ordinal();
            this.f3535h[i11] = aVar2.f3774i.ordinal();
        }
        this.f3536i = aVar.f3754h;
        this.f3537j = aVar.f3757k;
        this.f3538k = aVar.f3704v;
        this.f3539l = aVar.f3758l;
        this.f3540m = aVar.f3759m;
        this.f3541n = aVar.f3760n;
        this.f3542o = aVar.f3761o;
        this.f3543p = aVar.f3762p;
        this.f3544q = aVar.f3763q;
        this.f3545r = aVar.f3764r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f3532a.length) {
                aVar.f3754h = this.f3536i;
                aVar.f3757k = this.f3537j;
                aVar.f3755i = true;
                aVar.f3758l = this.f3539l;
                aVar.f3759m = this.f3540m;
                aVar.f3760n = this.f3541n;
                aVar.f3761o = this.f3542o;
                aVar.f3762p = this.f3543p;
                aVar.f3763q = this.f3544q;
                aVar.f3764r = this.f3545r;
                return;
            }
            h0.a aVar2 = new h0.a();
            int i12 = i10 + 1;
            aVar2.f3766a = this.f3532a[i10];
            if (FragmentManager.H0(2)) {
                Objects.toString(aVar);
                int i13 = this.f3532a[i12];
            }
            aVar2.f3773h = Lifecycle.State.values()[this.f3534e[i11]];
            aVar2.f3774i = Lifecycle.State.values()[this.f3535h[i11]];
            int[] iArr = this.f3532a;
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar2.f3768c = z10;
            int i15 = iArr[i14];
            aVar2.f3769d = i15;
            int i16 = iArr[i10 + 3];
            aVar2.f3770e = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            aVar2.f3771f = i18;
            i10 += 6;
            int i19 = iArr[i17];
            aVar2.f3772g = i19;
            aVar.f3750d = i15;
            aVar.f3751e = i16;
            aVar.f3752f = i18;
            aVar.f3753g = i19;
            aVar.e(aVar2);
            i11++;
        }
    }

    public androidx.fragment.app.a b(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f3704v = this.f3538k;
        for (int i10 = 0; i10 < this.f3533c.size(); i10++) {
            String str = (String) this.f3533c.get(i10);
            if (str != null) {
                ((h0.a) aVar.f3749c.get(i10)).f3767b = fragmentManager.e0(str);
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
        parcel.writeIntArray(this.f3532a);
        parcel.writeStringList(this.f3533c);
        parcel.writeIntArray(this.f3534e);
        parcel.writeIntArray(this.f3535h);
        parcel.writeInt(this.f3536i);
        parcel.writeString(this.f3537j);
        parcel.writeInt(this.f3538k);
        parcel.writeInt(this.f3539l);
        TextUtils.writeToParcel(this.f3540m, parcel, 0);
        parcel.writeInt(this.f3541n);
        TextUtils.writeToParcel(this.f3542o, parcel, 0);
        parcel.writeStringList(this.f3543p);
        parcel.writeStringList(this.f3544q);
        parcel.writeInt(this.f3545r ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f3532a = parcel.createIntArray();
        this.f3533c = parcel.createStringArrayList();
        this.f3534e = parcel.createIntArray();
        this.f3535h = parcel.createIntArray();
        this.f3536i = parcel.readInt();
        this.f3537j = parcel.readString();
        this.f3538k = parcel.readInt();
        this.f3539l = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3540m = (CharSequence) creator.createFromParcel(parcel);
        this.f3541n = parcel.readInt();
        this.f3542o = (CharSequence) creator.createFromParcel(parcel);
        this.f3543p = parcel.createStringArrayList();
        this.f3544q = parcel.createStringArrayList();
        this.f3545r = parcel.readInt() != 0;
    }
}
