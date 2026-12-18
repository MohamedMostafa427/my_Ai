package com.facebook.appevents.ml;

import b4.h;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.c0;
import kotlin.collections.w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z7.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0113a f7801m = new C0113a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f7802n = w.j(g.a("embedding.weight", "embed.weight"), g.a("dense1.weight", "fc1.weight"), g.a("dense2.weight", "fc2.weight"), g.a("dense3.weight", "fc3.weight"), g.a("dense1.bias", "fc1.bias"), g.a("dense2.bias", "fc2.bias"), g.a("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4.a f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b4.a f7804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4.a f7805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b4.a f7806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b4.a f7807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b4.a f7808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b4.a f7809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b4.a f7810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b4.a f7811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b4.a f7812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b4.a f7813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f7814l;

    /* JADX INFO: renamed from: com.facebook.appevents.ml.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0113a {
        public /* synthetic */ C0113a(f fVar) {
            this();
        }

        private final Map b(File file) {
            Map mapC = h.c(file);
            if (mapC == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapA = a.a();
            for (Map.Entry entry : mapC.entrySet()) {
                String str = (String) entry.getKey();
                if (mapA.containsKey(entry.getKey()) && (str = (String) mapA.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(str, entry.getValue());
            }
            return map;
        }

        public final a a(File file) {
            j.f(file, "file");
            Map mapB = b(file);
            f fVar = null;
            if (mapB == null) {
                return null;
            }
            try {
                return new a(mapB, fVar);
            } catch (Exception unused) {
                return null;
            }
        }

        private C0113a() {
        }
    }

    public /* synthetic */ a(Map map, f fVar) {
        this(map);
    }

    public static final /* synthetic */ Map a() {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            return f7802n;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public final b4.a b(b4.a dense, String[] texts, String task) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(dense, "dense");
            j.f(texts, "texts");
            j.f(task, "task");
            b4.a aVarC = b4.g.c(b4.g.e(texts, 128, this.f7803a), this.f7804b);
            b4.g.a(aVarC, this.f7807e);
            b4.g.i(aVarC);
            b4.a aVarC2 = b4.g.c(aVarC, this.f7805c);
            b4.g.a(aVarC2, this.f7808f);
            b4.g.i(aVarC2);
            b4.a aVarG = b4.g.g(aVarC2, 2);
            b4.a aVarC3 = b4.g.c(aVarG, this.f7806d);
            b4.g.a(aVarC3, this.f7809g);
            b4.g.i(aVarC3);
            b4.a aVarG2 = b4.g.g(aVarC, aVarC.b(1));
            b4.a aVarG3 = b4.g.g(aVarG, aVarG.b(1));
            b4.a aVarG4 = b4.g.g(aVarC3, aVarC3.b(1));
            b4.g.f(aVarG2, 1);
            b4.g.f(aVarG3, 1);
            b4.g.f(aVarG4, 1);
            b4.a aVarD = b4.g.d(b4.g.b(new b4.a[]{aVarG2, aVarG3, aVarG4, dense}), this.f7810h, this.f7812j);
            b4.g.i(aVarD);
            b4.a aVarD2 = b4.g.d(aVarD, this.f7811i, this.f7813k);
            b4.g.i(aVarD2);
            b4.a aVar = (b4.a) this.f7814l.get(task + ".weight");
            b4.a aVar2 = (b4.a) this.f7814l.get(task + ".bias");
            if (aVar != null && aVar2 != null) {
                b4.a aVarD3 = b4.g.d(aVarD2, aVar, aVar2);
                b4.g.j(aVarD3);
                return aVarD3;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private a(Map map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7803a = (b4.a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7804b = b4.g.l((b4.a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7805c = b4.g.l((b4.a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7806d = b4.g.l((b4.a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7807e = (b4.a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7808f = (b4.a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7809g = (b4.a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7810h = b4.g.k((b4.a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7811i = b4.g.k((b4.a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7812j = (b4.a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7813k = (b4.a) obj11;
        this.f7814l = new HashMap();
        for (String str : c0.i(ModelManager.Task.MTML_INTEGRITY_DETECT.b(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.b())) {
            String str2 = str + ".weight";
            String str3 = str + ".bias";
            b4.a aVar = (b4.a) map.get(str2);
            b4.a aVar2 = (b4.a) map.get(str3);
            if (aVar != null) {
                this.f7814l.put(str2, b4.g.k(aVar));
            }
            if (aVar2 != null) {
                this.f7814l.put(str3, aVar2);
            }
        }
    }
}
