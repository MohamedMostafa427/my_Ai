package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.List;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableRuntimeExtras implements Parcelable {
    public static final Parcelable.Creator<ParcelableRuntimeExtras> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WorkerParameters.a f5959a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableRuntimeExtras createFromParcel(Parcel parcel) {
            return new ParcelableRuntimeExtras(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableRuntimeExtras[] newArray(int i10) {
            return new ParcelableRuntimeExtras[i10];
        }
    }

    public ParcelableRuntimeExtras(WorkerParameters.a aVar) {
        this.f5959a = aVar;
    }

    public WorkerParameters.a a() {
        return this.f5959a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        Network network = Build.VERSION.SDK_INT >= 28 ? this.f5959a.f5457c : null;
        boolean z10 = false;
        boolean z11 = network != null;
        c.c(parcel, z11);
        if (z11) {
            parcel.writeParcelable(b.a(network), i10);
        }
        WorkerParameters.a aVar = this.f5959a;
        List list = aVar.f5456b;
        List<String> list2 = aVar.f5455a;
        boolean z12 = (list == null || list.isEmpty()) ? false : true;
        c.c(parcel, z12);
        if (z12) {
            int size = list.size();
            Uri[] uriArr = new Uri[size];
            for (int i11 = 0; i11 < size; i11++) {
                uriArr[i11] = (Uri) list.get(i11);
            }
            parcel.writeParcelableArray(uriArr, i10);
        }
        if (list2 != null && !list2.isEmpty()) {
            z10 = true;
        }
        c.c(parcel, z10);
        if (z10) {
            parcel.writeStringList(list2);
        }
    }

    public ParcelableRuntimeExtras(Parcel parcel) {
        ArrayList arrayList;
        ClassLoader classLoader = getClass().getClassLoader();
        Network network = c.a(parcel) ? (Network) parcel.readParcelable(classLoader) : null;
        if (c.a(parcel)) {
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((Uri) parcelable);
            }
        } else {
            arrayList = null;
        }
        ArrayList<String> arrayListCreateStringArrayList = c.a(parcel) ? parcel.createStringArrayList() : null;
        WorkerParameters.a aVar = new WorkerParameters.a();
        this.f5959a = aVar;
        if (Build.VERSION.SDK_INT >= 28) {
            aVar.f5457c = network;
        }
        if (arrayList != null) {
            aVar.f5456b = arrayList;
        }
        if (arrayListCreateStringArrayList != null) {
            aVar.f5455a = arrayListCreateStringArrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {
        static Parcelable a(Network network) {
            return network;
        }
    }
}
