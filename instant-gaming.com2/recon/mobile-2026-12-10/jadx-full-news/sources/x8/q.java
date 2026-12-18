package x8;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlinx.coroutines.c2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f18579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c2 f18580b;

    static {
        q qVar = new q();
        f18579a = qVar;
        b0.f("kotlinx.coroutines.fast.service.loader", true);
        f18580b = qVar.a();
    }

    private q() {
    }

    private final c2 a() {
        Object next;
        c2 c2VarE;
        try {
            List listQ = t8.g.q(t8.g.b(ServiceLoader.load(p.class, p.class.getClassLoader()).iterator()));
            Iterator it = listQ.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((p) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((p) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            p pVar = (p) next;
            if (pVar != null && (c2VarE = r.e(pVar, listQ)) != null) {
                return c2VarE;
            }
            r.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            r.b(th, null, 2, null);
            return null;
        }
    }
}
