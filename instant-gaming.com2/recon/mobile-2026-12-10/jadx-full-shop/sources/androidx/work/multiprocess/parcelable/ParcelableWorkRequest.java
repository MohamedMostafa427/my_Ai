package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f5972a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f5972a = j0Var;
    }

    public j0 a() {
        return this.f5972a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5972a.b());
        parcel.writeStringList(new ArrayList(this.f5972a.c()));
        m0 m0VarD = this.f5972a.d();
        parcel.writeString(m0VarD.f15725c);
        parcel.writeString(m0VarD.f15726d);
        parcel.writeInt(z1.k(m0VarD.f15724b));
        new ParcelableData(m0VarD.f15727e).writeToParcel(parcel, i10);
        new ParcelableData(m0VarD.f15728f).writeToParcel(parcel, i10);
        parcel.writeLong(m0VarD.f15729g);
        parcel.writeLong(m0VarD.f15730h);
        parcel.writeLong(m0VarD.f15731i);
        parcel.writeInt(m0VarD.f15733k);
        parcel.writeParcelable(new ParcelableConstraints(m0VarD.f15732j), i10);
        parcel.writeInt(z1.a(m0VarD.f15734l));
        parcel.writeLong(m0VarD.f15735m);
        parcel.writeLong(m0VarD.f15737o);
        parcel.writeLong(m0VarD.f15738p);
        c.c(parcel, m0VarD.f15739q);
        parcel.writeInt(z1.i(m0VarD.f15740r));
        parcel.writeString(m0VarD.l());
    }

    protected ParcelableWorkRequest(Parcel parcel) {
        String string = parcel.readString();
        HashSet hashSet = new HashSet(parcel.createStringArrayList());
        m0 m0Var = new m0(string, parcel.readString());
        m0Var.f15726d = parcel.readString();
        m0Var.f15724b = z1.g(parcel.readInt());
        m0Var.f15727e = new ParcelableData(parcel).a();
        m0Var.f15728f = new ParcelableData(parcel).a();
        m0Var.f15729g = parcel.readLong();
        m0Var.f15730h = parcel.readLong();
        m0Var.f15731i = parcel.readLong();
        m0Var.f15733k = parcel.readInt();
        m0Var.f15732j = ((ParcelableConstraints) parcel.readParcelable(getClass().getClassLoader())).a();
        m0Var.f15734l = z1.d(parcel.readInt());
        m0Var.f15735m = parcel.readLong();
        m0Var.f15737o = parcel.readLong();
        m0Var.f15738p = parcel.readLong();
        m0Var.f15739q = c.a(parcel);
        m0Var.f15740r = z1.f(parcel.readInt());
        m0Var.r(parcel.readString());
        this.f5972a = new g1(UUID.fromString(string), m0Var, hashSet);
    }
}
