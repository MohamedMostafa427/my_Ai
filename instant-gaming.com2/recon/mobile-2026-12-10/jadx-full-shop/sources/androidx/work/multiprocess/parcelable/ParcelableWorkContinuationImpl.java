package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.e0;
import androidx.work.impl.e1;
import androidx.work.impl.g1;
import androidx.work.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkContinuationImpl implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f5963a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ExistingWorkPolicy[] f5962c = ExistingWorkPolicy.values();
    public static final Parcelable.Creator<ParcelableWorkContinuationImpl> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkContinuationImpl createFromParcel(Parcel parcel) {
            return new ParcelableWorkContinuationImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkContinuationImpl[] newArray(int i10) {
            return new ParcelableWorkContinuationImpl[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ExistingWorkPolicy f5965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f5966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f5967d;

        public b(String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
            this.f5964a = str;
            this.f5965b = existingWorkPolicy;
            this.f5966c = list;
            this.f5967d = list2;
        }

        private static List e(e1 e1Var, List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                arrayList.add(new e0(e1Var, bVar.b(), bVar.a(), bVar.d(), e(e1Var, bVar.c())));
            }
            return arrayList;
        }

        public ExistingWorkPolicy a() {
            return this.f5965b;
        }

        public String b() {
            return this.f5964a;
        }

        public List c() {
            return this.f5967d;
        }

        public List d() {
            return this.f5966c;
        }

        public e0 f(e1 e1Var) {
            return new e0(e1Var, b(), a(), d(), e(e1Var, c()));
        }
    }

    public ParcelableWorkContinuationImpl(b bVar) {
        this.f5963a = bVar;
    }

    public b a() {
        return this.f5963a;
    }

    public e0 b(e1 e1Var) {
        return this.f5963a.f(e1Var);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        String strB = this.f5963a.b();
        boolean zIsEmpty = TextUtils.isEmpty(strB);
        c.c(parcel, !zIsEmpty);
        if (!zIsEmpty) {
            parcel.writeString(strB);
        }
        parcel.writeInt(this.f5963a.a().ordinal());
        List listD = this.f5963a.d();
        parcel.writeInt(listD.size());
        if (!listD.isEmpty()) {
            for (int i11 = 0; i11 < listD.size(); i11++) {
                parcel.writeParcelable(new ParcelableWorkRequest((j0) listD.get(i11)), i10);
            }
        }
        List listC = this.f5963a.c();
        boolean z10 = (listC == null || listC.isEmpty()) ? false : true;
        c.c(parcel, z10);
        if (z10) {
            parcel.writeInt(listC.size());
            for (int i12 = 0; i12 < listC.size(); i12++) {
                parcel.writeParcelable(new ParcelableWorkContinuationImpl((b) listC.get(i12)), i10);
            }
        }
    }

    protected ParcelableWorkContinuationImpl(Parcel parcel) {
        ArrayList arrayList = null;
        String string = c.a(parcel) ? parcel.readString() : null;
        ExistingWorkPolicy existingWorkPolicy = f5962c[parcel.readInt()];
        int i10 = parcel.readInt();
        ArrayList arrayList2 = new ArrayList(i10);
        ClassLoader classLoader = getClass().getClassLoader();
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList2.add((g1) ((ParcelableWorkRequest) parcel.readParcelable(classLoader)).a());
        }
        if (c.a(parcel)) {
            int i12 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayList3.add(((ParcelableWorkContinuationImpl) parcel.readParcelable(classLoader)).a());
            }
            arrayList = arrayList3;
        }
        this.f5963a = new b(string, existingWorkPolicy, arrayList2, arrayList);
    }
}
