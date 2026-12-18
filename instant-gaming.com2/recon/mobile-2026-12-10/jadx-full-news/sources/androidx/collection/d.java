package androidx.collection;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(b bVar, int i10) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        bVar.m(new int[i10]);
        bVar.l(new Object[i10]);
    }

    public static final int b(b bVar, int i10) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        try {
            return u.a.a(bVar.g(), bVar.i(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(b bVar, Object obj, int i10) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        int i11 = bVar.i();
        if (i11 == 0) {
            return -1;
        }
        int iB = b(bVar, i10);
        if (iB < 0 || kotlin.jvm.internal.k.a(obj, bVar.f()[iB])) {
            return iB;
        }
        int i12 = iB + 1;
        while (i12 < i11 && bVar.g()[i12] == i10) {
            if (kotlin.jvm.internal.k.a(obj, bVar.f()[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iB - 1; i13 >= 0 && bVar.g()[i13] == i10; i13--) {
            if (kotlin.jvm.internal.k.a(obj, bVar.f()[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    public static final int d(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
