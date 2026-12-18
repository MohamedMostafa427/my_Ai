package k1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List a(List f10, List f11) {
        kotlin.jvm.internal.k.f(f10, "f1");
        kotlin.jvm.internal.k.f(f11, "f2");
        Iterator it = kotlin.collections.k.m(f11).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        a8.i iVar = (a8.i) it;
        int iNextInt = iVar.nextInt();
        if (it.hasNext()) {
            float fB = b(((s) f10.get(0)).a(), ((s) f11.get(iNextInt)).a());
            do {
                int iNextInt2 = iVar.nextInt();
                float fB2 = b(((s) f10.get(0)).a(), ((s) f11.get(iNextInt2)).a());
                if (Float.compare(fB, fB2) > 0) {
                    iNextInt = iNextInt2;
                    fB = fB2;
                }
            } while (it.hasNext());
        }
        int size = f10.size();
        int size2 = f11.size();
        List listR = kotlin.collections.k.r(f11.get(iNextInt));
        int i10 = iNextInt;
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = iNextInt - (size - i11);
            if (i12 <= i10) {
                i12 += size2;
            }
            Iterator it2 = new r8.f(i10 + 1, i12).iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            a8.i iVar2 = (a8.i) it2;
            int iNextInt3 = iVar2.nextInt();
            if (it2.hasNext()) {
                float fB3 = b(((s) f10.get(i11)).a(), ((s) f11.get(iNextInt3 % size2)).a());
                do {
                    int iNextInt4 = iVar2.nextInt();
                    float fB4 = b(((s) f10.get(i11)).a(), ((s) f11.get(iNextInt4 % size2)).a());
                    if (Float.compare(fB3, fB4) > 0) {
                        iNextInt3 = iNextInt4;
                        fB3 = fB4;
                    }
                } while (it2.hasNext());
            }
            i10 = iNextInt3;
            listR.add(f11.get(i10 % size2));
        }
        return listR;
    }

    public static final float b(g f10, g f11) {
        kotlin.jvm.internal.k.f(f10, "f1");
        kotlin.jvm.internal.k.f(f11, "f2");
        if ((f10 instanceof g.a) && (f11 instanceof g.a) && ((g.a) f10).c() != ((g.a) f11).c()) {
            return Float.MAX_VALUE;
        }
        float fB = (((d) kotlin.collections.k.M(f10.a())).b() + ((d) kotlin.collections.k.W(f10.a())).d()) / 2.0f;
        float fC = (((d) kotlin.collections.k.M(f10.a())).c() + ((d) kotlin.collections.k.W(f10.a())).e()) / 2.0f;
        float fB2 = fB - ((((d) kotlin.collections.k.M(f11.a())).b() + ((d) kotlin.collections.k.W(f11.a())).d()) / 2.0f);
        float fC2 = fC - ((((d) kotlin.collections.k.M(f11.a())).c() + ((d) kotlin.collections.k.W(f11.a())).e()) / 2.0f);
        return (fB2 * fB2) + (fC2 * fC2);
    }

    public static final f c(List features1, List features2) {
        kotlin.jvm.internal.k.f(features1, "features1");
        kotlin.jvm.internal.k.f(features2, "features2");
        List listC = kotlin.collections.k.c();
        int size = features1.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((s) features1.get(i10)).a() instanceof g.a) {
                listC.add(features1.get(i10));
            }
        }
        List listA = kotlin.collections.k.a(listC);
        List listC2 = kotlin.collections.k.c();
        int size2 = features2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (((s) features2.get(i11)).a() instanceof g.a) {
                listC2.add(features2.get(i11));
            }
        }
        List listA2 = kotlin.collections.k.a(listC2);
        Pair pairA = listA.size() > listA2.size() ? z7.g.a(a(listA2, listA), listA2) : z7.g.a(listA, a(listA, listA2));
        List list = (List) pairA.a();
        List list2 = (List) pairA.b();
        List listC3 = kotlin.collections.k.c();
        int size3 = list.size();
        for (int i12 = 0; i12 < size3 && i12 != list2.size(); i12++) {
            listC3.add(z7.g.a(Float.valueOf(((s) list.get(i12)).b()), Float.valueOf(((s) list2.get(i12)).b())));
        }
        Pair[] pairArr = (Pair[]) kotlin.collections.k.a(listC3).toArray(new Pair[0]);
        return new f((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
