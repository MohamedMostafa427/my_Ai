package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements w1.f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w1.f f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f3907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z7.f f3908d;

    public i0(w1.f savedStateRegistry, final r0 viewModelStoreOwner) {
        kotlin.jvm.internal.k.f(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.k.f(viewModelStoreOwner, "viewModelStoreOwner");
        this.f3905a = savedStateRegistry;
        this.f3908d = kotlin.a.b(new m8.a() { // from class: androidx.lifecycle.h0
            @Override // m8.a
            public final Object invoke() {
                return i0.f(viewModelStoreOwner);
            }
        });
    }

    private final j0 d() {
        return (j0) this.f3908d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(r0 r0Var) {
        return g0.e(r0Var);
    }

    @Override // w1.f.b
    public Bundle a() {
        Pair[] pairArr;
        Map mapH = kotlin.collections.w.h();
        if (mapH.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapH.size());
            for (Map.Entry entry : mapH.entrySet()) {
                arrayList.add(z7.g.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = l0.d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA2 = w1.j.a(bundleA);
        Bundle bundle = this.f3907c;
        if (bundle != null) {
            w1.j.b(bundleA2, bundle);
        }
        for (Map.Entry entry2 : d().e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleA3 = ((d0) entry2.getValue()).a().a();
            if (!w1.c.f(w1.c.a(bundleA3))) {
                w1.j.c(bundleA2, str, bundleA3);
            }
        }
        this.f3906b = false;
        return bundleA;
    }

    public final Bundle c(String key) {
        Pair[] pairArr;
        kotlin.jvm.internal.k.f(key, "key");
        e();
        Bundle bundle = this.f3907c;
        if (bundle == null || !w1.c.b(w1.c.a(bundle), key)) {
            return null;
        }
        Bundle bundleD = w1.c.d(w1.c.a(bundle), key);
        if (bundleD == null) {
            Map mapH = kotlin.collections.w.h();
            if (mapH.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapH.size());
                for (Map.Entry entry : mapH.entrySet()) {
                    arrayList.add(z7.g.a((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            bundleD = l0.d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            w1.j.a(bundleD);
        }
        w1.j.e(w1.j.a(bundle), key);
        if (w1.c.f(w1.c.a(bundle))) {
            this.f3907c = null;
        }
        return bundleD;
    }

    public final void e() {
        Pair[] pairArr;
        if (this.f3906b) {
            return;
        }
        Bundle bundleA = this.f3905a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapH = kotlin.collections.w.h();
        if (mapH.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapH.size());
            for (Map.Entry entry : mapH.entrySet()) {
                arrayList.add(z7.g.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA2 = l0.d.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA3 = w1.j.a(bundleA2);
        Bundle bundle = this.f3907c;
        if (bundle != null) {
            w1.j.b(bundleA3, bundle);
        }
        if (bundleA != null) {
            w1.j.b(bundleA3, bundleA);
        }
        this.f3907c = bundleA2;
        this.f3906b = true;
        d();
    }
}
