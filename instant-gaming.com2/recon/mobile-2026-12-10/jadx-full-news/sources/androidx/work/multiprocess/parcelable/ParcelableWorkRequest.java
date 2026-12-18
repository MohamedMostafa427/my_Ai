package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.impl.g1;
import androidx.work.j0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import n2.m0;
import n2.z1;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableWorkRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f5977a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkRequest createFromParcel(Parcel parcel) {
            return new ParcelableWorkRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkRequest[] newArray(int i10) {
            return new ParcelableWorkRequest[i10];
        }
    }

    public ParcelableWorkRequest(j0 j0Var) {
        this.f5977a = j0Var;
    }

    public j0 a() {
        return this.f5977a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5977a.b());
        parcel.writeStringList(new ArrayList(this.f5977a.c()));
        m0 m0VarD = this.f5977a.d();
        parcel.writeString(m0VarD.f15709c);
        parcel.writeString(m0VarD.f15710d);
        parcel.writeInt(z1.k(m0VarD.f15708b));
        new ParcelableData(m0VarD.f15711e).writeToParcel(parcel, i10);
        new ParcelableData(m0VarD.f15712f).writeToParcel(parcel, i10);
        parcel.writeLong(m0VarD.f15713g);
        parcel.writeLong(m0VarD.f15714h);
        parcel.writeLong(m0VarD.f15715i);
        parcel.writeInt(m0VarD.f15717k);
        parcel.writeParcelable(new ParcelableConstraints(m0VarD.f15716j), i10);
        parcel.writeInt(z1.a(m0VarD.f15718l));
        parcel.writeLong(m0VarD.f15719m);
        parcel.writeLong(m0VarD.f15721o);
        parcel.writeLong(m0VarD.f15722p);
        c.c(parcel, m0VarD.f15723q);
        parcel.writeInt(z1.i(m0VarD.f15724r));
        parcel.writeString(m0VarD.l());
    }

    protected ParcelableWorkRequest(Parcel parcel) {
        String string = parcel.readString();
        HashSet hashSet = new HashSet(parcel.createStringArrayList());
        m0 m0Var = new m0(string, parcel.readString());
        m0Var.f15710d = parcel.readString();
        m0Var.f15708b = z1.g(parcel.readInt());
        m0Var.f15711e = new ParcelableData(parcel).a();
        m0Var.f15712f = new ParcelableData(parcel).a();
        m0Var.f15713g = parcel.readLong();
        m0Var.f15714h = parcel.readLong();
        m0Var.f15715i = parcel.readLong();
        m0Var.f15717k = parcel.readInt();
        m0Var.f15716j = ((ParcelableConstraints) parcel.readParcelable(getClass().getClassLoader())).a();
        m0Var.f15718l = z1.d(parcel.readInt());
        m0Var.f15719m = parcel.readLong();
        m0Var.f15721o = parcel.readLong();
        m0Var.f15722p = parcel.readLong();
        m0Var.f15723q = c.a(parcel);
        m0Var.f15724r = z1.f(parcel.readInt());
        m0Var.r(parcel.readString());
        this.f5977a = new g1(UUID.fromString(string), m0Var, hashSet);
    }
}
