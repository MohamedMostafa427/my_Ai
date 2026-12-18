package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f11827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f11828b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class f11829c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static List f(Object obj, long j10) {
            return (List) e1.C(obj, j10);
        }

        private static List g(Object obj, long j10, int i10) {
            List listA;
            List listF = f(obj, j10);
            if (listF.isEmpty()) {
                if (listF instanceof x) {
                    listA = new w(i10);
                } else {
                    listA = ((listF instanceof q0) && (listF instanceof v.d)) ? ((v.d) listF).a(i10) : new ArrayList(i10);
                }
                e1.R(obj, j10, listA);
                return listA;
            }
            if (f11829c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i10);
                arrayList.addAll(listF);
                e1.R(obj, j10, arrayList);
                return arrayList;
            }
            if (listF instanceof d1) {
                w wVar = new w(listF.size() + i10);
                wVar.addAll((d1) listF);
                e1.R(obj, j10, wVar);
                return wVar;
            }
            if ((listF instanceof q0) && (listF instanceof v.d)) {
                v.d dVar = (v.d) listF;
                if (!dVar.d()) {
                    v.d dVarA = dVar.a(listF.size() + i10);
                    e1.R(obj, j10, dVarA);
                    return dVarA;
                }
            }
            return listF;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
        void c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) e1.C(obj, j10);
            if (list instanceof x) {
                objUnmodifiableList = ((x) list).n();
            } else {
                if (f11829c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof q0) && (list instanceof v.d)) {
                    v.d dVar = (v.d) list;
                    if (dVar.d()) {
                        dVar.b();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            e1.R(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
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
            e1.R(obj, j10, listF);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
        List e(Object obj, long j10) {
            return g(obj, j10, 10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends y {
        private c() {
            super();
        }

        static v.d f(Object obj, long j10) {
            return (v.d) e1.C(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
        void c(Object obj, long j10) {
            f(obj, j10).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
        void d(Object obj, Object obj2, long j10) {
            v.d dVarF = f(obj, j10);
            v.d dVarF2 = f(obj2, j10);
            int size = dVarF.size();
            int size2 = dVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!dVarF.d()) {
                    dVarF = dVarF.a(size2 + size);
                }
                dVarF.addAll(dVarF2);
            }
            if (size > 0) {
                dVarF2 = dVarF;
            }
            e1.R(obj, j10, dVarF2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y
        List e(Object obj, long j10) {
            v.d dVarF = f(obj, j10);
            if (dVarF.d()) {
                return dVarF;
            }
            int size = dVarF.size();
            v.d dVarA = dVarF.a(size == 0 ? 10 : size * 2);
            e1.R(obj, j10, dVarA);
            return dVarA;
        }
    }

    static {
        f11827a = new b();
        f11828b = new c();
    }

    static y a() {
        return f11827a;
    }

    static y b() {
        return f11828b;
    }

    abstract void c(Object obj, long j10);

    abstract void d(Object obj, Object obj2, long j10);

    abstract List e(Object obj, long j10);

    private y() {
    }
}
