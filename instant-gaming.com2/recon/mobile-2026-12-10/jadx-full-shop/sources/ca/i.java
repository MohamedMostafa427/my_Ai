package ca;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f6567d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f6568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f6569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f6570c;

    private i(Object obj, p pVar) {
        this.f6568a = obj;
        this.f6569b = pVar;
    }

    static i a(p pVar, Object obj) {
        List list = f6567d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new i(obj, pVar);
                }
                i iVar = (i) list.remove(size - 1);
                iVar.f6568a = obj;
                iVar.f6569b = pVar;
                iVar.f6570c = null;
                return iVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(i iVar) {
        iVar.f6568a = null;
        iVar.f6569b = null;
        iVar.f6570c = null;
        List list = f6567d;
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
