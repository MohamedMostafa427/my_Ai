package androidx.coordinatorlayout.widget;

import androidx.collection.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p0.d;
import p0.e;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f2702a = new e(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f2703b = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f2704c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f2705d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f2703b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f2702a.b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void k(ArrayList arrayList) {
        arrayList.clear();
        this.f2702a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f2703b.containsKey(obj) || !this.f2703b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListF = (ArrayList) this.f2703b.get(obj);
        if (arrayListF == null) {
            arrayListF = f();
            this.f2703b.put(obj, arrayListF);
        }
        arrayListF.add(obj2);
    }

    public void b(Object obj) {
        if (this.f2703b.containsKey(obj)) {
            return;
        }
        this.f2703b.put(obj, null);
    }

    public void c() {
        int size = this.f2703b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f2703b.k(i10);
            if (arrayList != null) {
                k(arrayList);
            }
        }
        this.f2703b.clear();
    }

    public boolean d(Object obj) {
        return this.f2703b.containsKey(obj);
    }

    public List g(Object obj) {
        return (List) this.f2703b.get(obj);
    }

    public List h(Object obj) {
        int size = this.f2703b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f2703b.k(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2703b.g(i10));
            }
        }
        return arrayList;
    }

    public ArrayList i() {
        this.f2704c.clear();
        this.f2705d.clear();
        int size = this.f2703b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f2703b.g(i10), this.f2704c, this.f2705d);
        }
        return this.f2704c;
    }

    public boolean j(Object obj) {
        int size = this.f2703b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f2703b.k(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
