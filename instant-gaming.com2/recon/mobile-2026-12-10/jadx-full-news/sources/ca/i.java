package ca;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f6554d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f6555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f6556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f6557c;

    private i(Object obj, p pVar) {
        this.f6555a = obj;
        this.f6556b = pVar;
    }

    static i a(p pVar, Object obj) {
        List list = f6554d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new i(obj, pVar);
                }
                i iVar = (i) list.remove(size - 1);
                iVar.f6555a = obj;
                iVar.f6556b = pVar;
                iVar.f6557c = null;
                return iVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(i iVar) {
        iVar.f6555a = null;
        iVar.f6556b = null;
        iVar.f6557c = null;
        List list = f6554d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
