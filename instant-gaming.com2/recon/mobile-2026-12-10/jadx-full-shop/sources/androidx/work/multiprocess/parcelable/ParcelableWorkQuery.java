package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkInfo;
import androidx.work.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import n2.z1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkQuery implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkQuery> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f5971a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkQuery createFromParcel(Parcel parcel) {
            return new ParcelableWorkQuery(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkQuery[] newArray(int i10) {
            return new ParcelableWorkQuery[i10];
        }
    }

    protected ParcelableWorkQuery(Parcel parcel) {
        List arrayList = Collections.EMPTY_LIST;
        int i10 = parcel.readInt();
        if (i10 > 0) {
            arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(UUID.fromString(parcel.readString()));
            }
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
        List arrayList2 = Collections.EMPTY_LIST;
        int i12 = parcel.readInt();
        if (i12 > 0) {
            arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayList2.add(z1.g(parcel.readInt()));
            }
        }
        this.f5971a = i0.a.f(arrayList).d(arrayListCreateStringArrayList).c(arrayListCreateStringArrayList2).b(arrayList2).e();
    }

    public i0 a() {
        return this.f5971a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List listA = this.f5971a.a();
        parcel.writeInt(listA.size());
        if (!listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                parcel.writeString(((UUID) it.next()).toString());
            }
        }
        parcel.writeStringList(this.f5971a.d());
        parcel.writeStringList(this.f5971a.c());
        List listB = this.f5971a.b();
        parcel.writeInt(listB.size());
        if (listB.isEmpty()) {
            return;
        }
        Iterator it2 = listB.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(z1.k((WorkInfo.State) it2.next()));
        }
    }
}
