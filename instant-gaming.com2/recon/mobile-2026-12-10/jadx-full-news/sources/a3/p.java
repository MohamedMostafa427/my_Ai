package a3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f185b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f186a = new HashMap();

        /* JADX INFO: renamed from: a3.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class C0011a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f187a;

            public C0011a(List list) {
                this.f187a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f186a.clear();
        }

        public List b(Class cls) {
            C0011a c0011a = (C0011a) this.f186a.get(cls);
            if (c0011a == null) {
                return null;
            }
            return c0011a.f187a;
        }

        public void c(Class cls, List list) {
            if (((C0011a) this.f186a.put(cls, new C0011a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(p0.d dVar) {
        this(new r(dVar));
    }

    private static Class b(Object obj) {
        return obj.getClass();
    }

    private synchronized List e(Class cls) {
        List listB;
        listB = this.f185b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f184a.e(cls));
            this.f185b.c(cls, listB);
        }
        return listB;
    }

    public synchronized void a(Class cls, Class cls2, o oVar) {
        this.f184a.b(cls, cls2, oVar);
        this.f185b.a();
    }

    public synchronized List c(Class cls) {
        return this.f184a.g(cls);
    }

    public List d(Object obj) {
        List listE = e(b(obj));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(obj);
        }
        int size = listE.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) listE.get(i10);
            if (nVar.a(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i10);
                    z10 = false;
                }
                arrayList.add(nVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(obj, listE);
        }
        return arrayList;
    }

    private p(r rVar) {
        this.f185b = new a();
        this.f184a = rVar;
    }
}
