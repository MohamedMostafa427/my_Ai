package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f5196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f5197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5203k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f5197e.writeInt(-1);
        } else {
            this.f5197e.writeInt(bArr.length);
            this.f5197e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5197e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i10) {
        this.f5197e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f5197e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f5197e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i10 = this.f5201i;
        if (i10 >= 0) {
            int i11 = this.f5196d.get(i10);
            int iDataPosition = this.f5197e.dataPosition();
            this.f5197e.setDataPosition(i11);
            this.f5197e.writeInt(iDataPosition - i11);
            this.f5197e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f5197e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f5202j;
        if (i10 == this.f5198f) {
            i10 = this.f5199g;
        }
        return new a(parcel, iDataPosition, i10, this.f5200h + "  ", this.f5193a, this.f5194b, this.f5195c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f5197e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i10 = this.f5197e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f5197e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5197e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i10) {
        while (this.f5202j < this.f5199g) {
            int i11 = this.f5203k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f5197e.setDataPosition(this.f5202j);
            int i12 = this.f5197e.readInt();
            this.f5203k = this.f5197e.readInt();
            this.f5202j += i12;
        }
        return this.f5203k == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f5197e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Parcelable q() {
        return this.f5197e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f5197e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i10) {
        a();
        this.f5201i = i10;
        this.f5196d.put(i10, this.f5197e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z10) {
        this.f5197e.writeInt(z10 ? 1 : 0);
    }

    private a(Parcel parcel, int i10, int i11, String str, androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f5196d = new SparseIntArray();
        this.f5201i = -1;
        this.f5203k = -1;
        this.f5197e = parcel;
        this.f5198f = i10;
        this.f5199g = i11;
        this.f5202j = i10;
        this.f5200h = str;
    }
}
