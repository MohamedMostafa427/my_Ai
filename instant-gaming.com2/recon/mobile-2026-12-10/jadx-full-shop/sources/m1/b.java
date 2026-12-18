package m1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.flow.l;
import l0.d;
import w1.f;
import z7.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f.b f15607e;

    public b(Map initialState) {
        j.f(initialState, "initialState");
        this.f15603a = w.t(initialState);
        this.f15604b = new LinkedHashMap();
        this.f15605c = new LinkedHashMap();
        this.f15606d = new LinkedHashMap();
        this.f15607e = new f.b() { // from class: m1.a
            @Override // w1.f.b
            public final Bundle a() {
                return b.c(this.f15602a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle c(b bVar) {
        Pair[] pairArr;
        for (Map.Entry entry : w.r(bVar.f15606d).entrySet()) {
            bVar.d((String) entry.getKey(), ((l) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : w.r(bVar.f15604b).entrySet()) {
            bVar.d((String) entry2.getKey(), ((f.b) entry2.getValue()).a());
        }
        Map map = bVar.f15603a;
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
        w1.j.a(bundleA);
        return bundleA;
    }

    public final f.b b() {
        return this.f15607e;
    }

    public final void d(String key, Object obj) {
        j.f(key, "key");
        this.f15603a.put(key, obj);
        l lVar = (l) this.f15605c.get(key);
        if (lVar != null) {
            lVar.setValue(obj);
        }
        l lVar2 = (l) this.f15606d.get(key);
        if (lVar2 != null) {
            lVar2.setValue(obj);
        }
    }

    public /* synthetic */ b(Map map, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? w.h() : map);
    }
}
