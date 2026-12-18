package h3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13568a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f13569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f13570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f13571c;

        a(Class cls, Class cls2, e eVar) {
            this.f13569a = cls;
            this.f13570b = cls2;
            this.f13571c = eVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f13569a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f13570b);
        }
    }

    public synchronized e a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a aVar : this.f13568a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f13571c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f13568a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f13570b)) {
                arrayList.add(aVar.f13570b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, e eVar) {
        this.f13568a.add(new a(cls, cls2, eVar));
    }
}
