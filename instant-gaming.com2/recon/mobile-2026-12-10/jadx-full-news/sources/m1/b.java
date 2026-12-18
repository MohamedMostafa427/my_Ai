package m1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.w;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.flow.l;
import l0.d;
import w1.f;
import w1.j;
import z7.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f.b f15591e;

    public b(Map initialState) {
        k.f(initialState, "initialState");
        this.f15587a = w.t(initialState);
        this.f15588b = new LinkedHashMap();
        this.f15589c = new LinkedHashMap();
        this.f15590d = new LinkedHashMap();
        this.f15591e = new f.b() { // from class: m1.a
            @Override // w1.f.b
            public final Bundle a() {
                return b.c(this.f15586a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle c(b bVar) {
        Pair[] pairArr;
        for (Map.Entry entry : w.r(bVar.f15590d).entrySet()) {
            bVar.d((String) entry.getKey(), ((l) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : w.r(bVar.f15588b).entrySet()) {
            bVar.d((String) entry2.getKey(), ((f.b) entry2.getValue()).a());
        }
        Map map = bVar.f15587a;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(g.a((String) entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        j.a(bundleA);
        return bundleA;
    }

    public final f.b b() {
        return this.f15591e;
    }

    public final void d(String key, Object obj) {
        k.f(key, "key");
        this.f15587a.put(key, obj);
        l lVar = (l) this.f15589c.get(key);
        if (lVar != null) {
            lVar.setValue(obj);
        }
        l lVar2 = (l) this.f15590d.get(key);
        if (lVar2 != null) {
            lVar2.setValue(obj);
        }
    }

    public /* synthetic */ b(Map map, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? w.h() : map);
    }
}
