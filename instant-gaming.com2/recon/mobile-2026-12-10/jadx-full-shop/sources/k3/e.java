package k3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14335a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14336b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f14337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f14338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final u2.e f14339c;

        public a(Class cls, Class cls2, u2.e eVar) {
            this.f14337a = cls;
            this.f14338b = cls2;
            this.f14339c = eVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f14337a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14338b);
        }
    }

    private synchronized List c(String str) {
        List arrayList;
        try {
            if (!this.f14335a.contains(str)) {
                this.f14335a.add(str);
            }
            arrayList = (List) this.f14336b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f14336b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void a(String str, u2.e eVar, Class cls, Class cls2) {
        c(str).add(new a(cls, cls2, eVar));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f14335a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f14336b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f14339c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f14335a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f14336b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f14338b)) {
                        arrayList.add(aVar.f14338b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List list) {
        try {
            ArrayList arrayList = new ArrayList(this.f14335a);
            this.f14335a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f14335a.add((String) it.next());
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.f14335a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
