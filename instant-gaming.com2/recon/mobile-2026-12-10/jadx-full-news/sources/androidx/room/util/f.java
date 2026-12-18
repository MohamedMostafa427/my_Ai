package androidx.room.util;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final boolean a(RoomDatabase.d dVar, int i10, int i11) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        Map mapD = dVar.d();
        if (!mapD.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        Map mapH = (Map) mapD.get(Integer.valueOf(i10));
        if (mapH == null) {
            mapH = w.h();
        }
        return mapH.containsKey(Integer.valueOf(i11));
    }

    public static final List b(RoomDatabase.d dVar, int i10, int i11) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        if (i10 == i11) {
            return kotlin.collections.k.l();
        }
        return c(dVar, new ArrayList(), i11 > i10, i10, i11);
    }

    private static final List c(RoomDatabase.d dVar, List list, boolean z10, int i10, int i11) {
        int iIntValue;
        boolean z11;
        while (true) {
            if (z10) {
                if (i10 >= i11) {
                    return list;
                }
            } else if (i10 <= i11) {
                return list;
            }
            Pair pairE = z10 ? dVar.e(i10) : dVar.f(i10);
            if (pairE == null) {
                return null;
            }
            Map map = (Map) pairE.a();
            Iterator it = ((Iterable) pairE.b()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = i10;
                    z11 = false;
                    break;
                }
                iIntValue = ((Number) it.next()).intValue();
                if (!z10) {
                    if (i11 <= iIntValue && iIntValue < i10) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        kotlin.jvm.internal.k.c(obj);
                        list.add(obj);
                        z11 = true;
                        break;
                    }
                } else if (i10 + 1 <= iIntValue && iIntValue <= i11) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    kotlin.jvm.internal.k.c(obj2);
                    list.add(obj2);
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                return null;
            }
            i10 = iIntValue;
        }
    }

    public static final boolean d(androidx.room.d dVar, int i10, int i11) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        if (i10 > i11 && dVar.f4663l) {
            return false;
        }
        Set setC = dVar.c();
        return dVar.f4662k && (setC == null || !setC.contains(Integer.valueOf(i10)));
    }
}
