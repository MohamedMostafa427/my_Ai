package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b0 f12596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f12597b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class f12598c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static List f(Object obj, long j10) {
            return (List) i1.G(obj, j10);
        }

        private static List g(Object obj, long j10, int i10) {
            List listA;
            List listF = f(obj, j10);
            if (listF.isEmpty()) {
                if (listF instanceof a0) {
                    listA = new z(i10);
                } else {
                    listA = ((listF instanceof t0) && (listF instanceof v.j)) ? ((v.j) listF).a(i10) : new ArrayList(i10);
                }
                i1.V(obj, j10, listA);
                return listA;
            }
            if (f12598c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i10);
                arrayList.addAll(listF);
                i1.V(obj, j10, arrayList);
                return arrayList;
            }
            if (listF instanceof h1) {
                z zVar = new z(listF.size() + i10);
                zVar.addAll((h1) listF);
                i1.V(obj, j10, zVar);
                return zVar;
            }
            if ((listF instanceof t0) && (listF instanceof v.j)) {
                v.j jVar = (v.j) listF;
                if (!jVar.d()) {
                    v.j jVarA = jVar.a(listF.size() + i10);
                    i1.V(obj, j10, jVarA);
                    return jVarA;
                }
            }
            return listF;
        }

        @Override // com.google.protobuf.b0
        void c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) i1.G(obj, j10);
            if (list instanceof a0) {
                objUnmodifiableList = ((a0) list).n();
            } else {
                if (f12598c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof t0) && (list instanceof v.j)) {
                    v.j jVar = (v.j) list;
                    if (jVar.d()) {
                        jVar.b();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            i1.V(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.protobuf.b0
        void d(Object obj, Object obj2, long j10) {
            List listF = f(obj2, j10);
            List listG = g(obj, j10, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            i1.V(obj, j10, listF);
        }

        @Override // com.google.protobuf.b0
        List e(Object obj, long j10) {
            return g(obj, j10, 10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends b0 {
        private c() {
            super();
        }

        static v.j f(Object obj, long j10) {
            return (v.j) i1.G(obj, j10);
        }

        @Override // com.google.protobuf.b0
        void c(Object obj, long j10) {
            f(obj, j10).b();
        }

        @Override // com.google.protobuf.b0
        void d(Object obj, Object obj2, long j10) {
            v.j jVarF = f(obj, j10);
            v.j jVarF2 = f(obj2, j10);
            int size = jVarF.size();
            int size2 = jVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!jVarF.d()) {
                    jVarF = jVarF.a(size2 + size);
                }
                jVarF.addAll(jVarF2);
            }
            if (size > 0) {
                jVarF2 = jVarF;
            }
            i1.V(obj, j10, jVarF2);
        }

        @Override // com.google.protobuf.b0
        List e(Object obj, long j10) {
            v.j jVarF = f(obj, j10);
            if (jVarF.d()) {
                return jVarF;
            }
            int size = jVarF.size();
            v.j jVarA = jVarF.a(size == 0 ? 10 : size * 2);
            i1.V(obj, j10, jVarA);
            return jVarA;
        }
    }

    static {
        f12596a = new b();
        f12597b = new c();
    }

    static b0 a() {
        return f12596a;
    }

    static b0 b() {
        return f12597b;
    }

    abstract void c(Object obj, long j10);

    abstract void d(Object obj, Object obj2, long j10);

    abstract List e(Object obj, long j10);

    private b0() {
    }
}
