package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class a extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f5191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f5192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5198k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f5192e.writeInt(-1);
        } else {
            this.f5192e.writeInt(bArr.length);
            this.f5192e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5192e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i10) {
        this.f5192e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f5192e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f5192e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i10 = this.f5196i;
        if (i10 >= 0) {
            int i11 = this.f5191d.get(i10);
            int iDataPosition = this.f5192e.dataPosition();
            this.f5192e.setDataPosition(i11);
            this.f5192e.writeInt(iDataPosition - i11);
            this.f5192e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f5192e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f5197j;
        if (i10 == this.f5193f) {
            i10 = this.f5194g;
        }
        return new a(parcel, iDataPosition, i10, this.f5195h + "  ", this.f5188a, this.f5189b, this.f5190c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f5192e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i10 = this.f5192e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f5192e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5192e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i10) {
        while (this.f5197j < this.f5194g) {
            int i11 = this.f5198k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f5192e.setDataPosition(this.f5197j);
            int i12 = this.f5192e.readInt();
            this.f5198k = this.f5192e.readInt();
            this.f5197j += i12;
        }
        return this.f5198k == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f5192e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Parcelable q() {
        return this.f5192e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f5192e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i10) {
        a();
        this.f5196i = i10;
        this.f5191d.put(i10, this.f5192e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z10) {
        this.f5192e.writeInt(z10 ? 1 : 0);
    }

    private a(Parcel parcel, int i10, int i11, String str, androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f5191d = new SparseIntArray();
        this.f5196i = -1;
        this.f5198k = -1;
        this.f5192e = parcel;
        this.f5193f = i10;
        this.f5194g = i11;
        this.f5197j = i10;
        this.f5195h = str;
    }
}
