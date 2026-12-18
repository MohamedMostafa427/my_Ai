package androidx.coordinatorlayout.widget;

import androidx.collection.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p0.d;
import p0.e;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f2697a = new e(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f2698b = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f2699c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f2700d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f2698b.get(obj);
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
        ArrayList arrayList = (ArrayList) this.f2697a.b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void k(ArrayList arrayList) {
        arrayList.clear();
        this.f2697a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f2698b.containsKey(obj) || !this.f2698b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListF = (ArrayList) this.f2698b.get(obj);
        if (arrayListF == null) {
            arrayListF = f();
            this.f2698b.put(obj, arrayListF);
        }
        arrayListF.add(obj2);
    }

    public void b(Object obj) {
        if (this.f2698b.containsKey(obj)) {
            return;
        }
        this.f2698b.put(obj, null);
    }

    public void c() {
        int size = this.f2698b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f2698b.k(i10);
            if (arrayList != null) {
                k(arrayList);
            }
        }
        this.f2698b.clear();
    }

    public boolean d(Object obj) {
        return this.f2698b.containsKey(obj);
    }

    public List g(Object obj) {
        return (List) this.f2698b.get(obj);
    }

    public List h(Object obj) {
        int size = this.f2698b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f2698b.k(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2698b.g(i10));
            }
        }
        return arrayList;
    }

    public ArrayList i() {
        this.f2699c.clear();
        this.f2700d.clear();
        int size = this.f2698b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f2698b.g(i10), this.f2699c, this.f2700d);
        }
        return this.f2699c;
    }

    public boolean j(Object obj) {
        int size = this.f2698b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f2698b.k(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
