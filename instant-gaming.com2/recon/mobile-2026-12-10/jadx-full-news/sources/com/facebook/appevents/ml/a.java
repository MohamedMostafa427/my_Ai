package com.facebook.appevents.ml;

import b4.h;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.c0;
import kotlin.collections.w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import z7.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0113a f7788m = new C0113a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f7789n = w.j(g.a("embedding.weight", "embed.weight"), g.a("dense1.weight", "fc1.weight"), g.a("dense2.weight", "fc2.weight"), g.a("dense3.weight", "fc3.weight"), g.a("dense1.bias", "fc1.bias"), g.a("dense2.bias", "fc2.bias"), g.a("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4.a f7790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b4.a f7791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4.a f7792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b4.a f7793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b4.a f7794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b4.a f7795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b4.a f7796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b4.a f7797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b4.a f7798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b4.a f7799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b4.a f7800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f7801l;

    /* JADX INFO: renamed from: com.facebook.appevents.ml.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            k.f(file, "file");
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
            return f7789n;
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
            k.f(dense, "dense");
            k.f(texts, "texts");
            k.f(task, "task");
            b4.a aVarC = b4.g.c(b4.g.e(texts, 128, this.f7790a), this.f7791b);
            b4.g.a(aVarC, this.f7794e);
            b4.g.i(aVarC);
            b4.a aVarC2 = b4.g.c(aVarC, this.f7792c);
            b4.g.a(aVarC2, this.f7795f);
            b4.g.i(aVarC2);
            b4.a aVarG = b4.g.g(aVarC2, 2);
            b4.a aVarC3 = b4.g.c(aVarG, this.f7793d);
            b4.g.a(aVarC3, this.f7796g);
            b4.g.i(aVarC3);
            b4.a aVarG2 = b4.g.g(aVarC, aVarC.b(1));
            b4.a aVarG3 = b4.g.g(aVarG, aVarG.b(1));
            b4.a aVarG4 = b4.g.g(aVarC3, aVarC3.b(1));
            b4.g.f(aVarG2, 1);
            b4.g.f(aVarG3, 1);
            b4.g.f(aVarG4, 1);
            b4.a aVarD = b4.g.d(b4.g.b(new b4.a[]{aVarG2, aVarG3, aVarG4, dense}), this.f7797h, this.f7799j);
            b4.g.i(aVarD);
            b4.a aVarD2 = b4.g.d(aVarD, this.f7798i, this.f7800k);
            b4.g.i(aVarD2);
            b4.a aVar = (b4.a) this.f7801l.get(task + ".weight");
            b4.a aVar2 = (b4.a) this.f7801l.get(task + ".bias");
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
        this.f7790a = (b4.a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7791b = b4.g.l((b4.a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7792c = b4.g.l((b4.a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7793d = b4.g.l((b4.a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7794e = (b4.a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7795f = (b4.a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7796g = (b4.a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7797h = b4.g.k((b4.a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7798i = b4.g.k((b4.a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7799j = (b4.a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7800k = (b4.a) obj11;
        this.f7801l = new HashMap();
        for (String str : c0.i(ModelManager.Task.MTML_INTEGRITY_DETECT.b(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.b())) {
            String str2 = str + ".weight";
            String str3 = str + ".bias";
            b4.a aVar = (b4.a) map.get(str2);
            b4.a aVar2 = (b4.a) map.get(str3);
            if (aVar != null) {
                this.f7801l.put(str2, b4.g.k(aVar));
            }
            if (aVar2 != null) {
                this.f7801l.put(str3, aVar2);
            }
        }
    }
}
