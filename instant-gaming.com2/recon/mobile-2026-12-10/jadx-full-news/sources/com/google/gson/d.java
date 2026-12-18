package com.google.gson;

import com.google.gson.internal.bind.m;
import com.google.gson.internal.bind.p;
import com.google.gson.internal.n;
import com.google.gson.internal.o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    static final n A;
    static final com.google.gson.internal.bind.f B;
    static final d C;
    static final List D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Strictness f12206u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final c f12207v = c.f12201d;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f12208w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final b f12209x = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final j f12210y = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final j f12211z = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o f12212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LongSerializationPolicy f12213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f12214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f12215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f12216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List f12217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f12219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f12220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f12222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f12223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f12224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    c f12225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f12226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Strictness f12227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f12228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    j f12229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    j f12230s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ArrayDeque f12231t;

    static {
        n nVar = new n(Collections.EMPTY_MAP, true, Collections.EMPTY_LIST);
        A = nVar;
        com.google.gson.internal.bind.f fVar = new com.google.gson.internal.bind.f(nVar);
        B = fVar;
        d dVar = new d();
        C = dVar;
        D = dVar.c(nVar, fVar);
    }

    public d() {
        this.f12212a = o.f12405k;
        this.f12213b = LongSerializationPolicy.DEFAULT;
        this.f12214c = f12209x;
        this.f12215d = new HashMap();
        this.f12216e = new ArrayList();
        this.f12217f = new ArrayList();
        this.f12218g = false;
        this.f12219h = f12208w;
        this.f12220i = 2;
        this.f12221j = 2;
        this.f12222k = false;
        this.f12223l = false;
        this.f12224m = true;
        this.f12225n = f12207v;
        this.f12226o = false;
        this.f12227p = f12206u;
        this.f12228q = true;
        this.f12229r = f12210y;
        this.f12230s = f12211z;
        this.f12231t = new ArrayDeque();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c A[PHI: r1
      0x002c: PHI (r1v3 com.google.gson.l) = (r1v2 com.google.gson.l), (r1v8 com.google.gson.l) binds: [B:15:0x003f, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    private void a(List list) {
        l lVarA;
        l lVarA2;
        boolean z10 = com.google.gson.internal.sql.d.f12433a;
        String str = this.f12219h;
        l lVarA3 = null;
        if (str == null || str.trim().isEmpty()) {
            int i10 = this.f12220i;
            if (i10 == 2 && this.f12221j == 2) {
                return;
            }
            lVarA = com.google.gson.internal.bind.c.b.f12263b.a(i10, this.f12221j);
            if (z10) {
                lVarA3 = com.google.gson.internal.sql.d.f12435c.a(this.f12220i, this.f12221j);
                lVarA2 = com.google.gson.internal.sql.d.f12434b.a(this.f12220i, this.f12221j);
            } else {
                lVarA2 = null;
            }
        } else {
            lVarA = com.google.gson.internal.bind.c.b.f12263b.b(this.f12219h);
            if (z10) {
                lVarA3 = com.google.gson.internal.sql.d.f12435c.b(this.f12219h);
                lVarA2 = com.google.gson.internal.sql.d.f12434b.b(this.f12219h);
            } else {
                lVarA2 = null;
            }
        }
        list.add(lVarA);
        if (z10) {
            list.add(lVarA3);
            list.add(lVarA2);
        }
    }

    private void b(List list) {
        if (!this.f12216e.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f12216e);
            Collections.reverse(arrayList);
            list.addAll(arrayList);
        }
        if (this.f12217f.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f12217f);
        Collections.reverse(arrayList2);
        list.addAll(arrayList2);
    }

    private k d() {
        return this.f12223l ? p.f12376x : p.f12377y;
    }

    private k e() {
        return this.f12223l ? p.f12374v : p.f12375w;
    }

    static List f(Collection collection) {
        if (collection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        if (collection.size() == 1) {
            return Collections.singletonList(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        }
        return Collections.unmodifiableList(Arrays.asList(collection.toArray()));
    }

    List c(n nVar, com.google.gson.internal.bind.f fVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p.f12354c0);
        arrayList.add(com.google.gson.internal.bind.l.e(this.f12229r));
        arrayList.add(this.f12212a);
        b(arrayList);
        a(arrayList);
        arrayList.add(p.I);
        arrayList.add(p.f12365m);
        arrayList.add(p.f12359g);
        arrayList.add(p.f12361i);
        arrayList.add(p.f12363k);
        k kVarB = this.f12213b.b();
        arrayList.add(p.h(Long.TYPE, Long.class, kVarB));
        arrayList.add(p.h(Double.TYPE, Double.class, d()));
        arrayList.add(p.h(Float.TYPE, Float.class, e()));
        arrayList.add(com.google.gson.internal.bind.k.e(this.f12230s));
        arrayList.add(p.f12367o);
        arrayList.add(p.f12369q);
        arrayList.add(p.g(AtomicLong.class, p.c(kVarB)));
        arrayList.add(p.g(AtomicLongArray.class, p.d(kVarB)));
        arrayList.add(p.f12371s);
        arrayList.add(p.A);
        arrayList.add(p.K);
        arrayList.add(p.M);
        arrayList.add(p.D);
        arrayList.add(p.F);
        arrayList.add(p.H);
        arrayList.add(p.O);
        arrayList.add(p.Q);
        arrayList.add(p.U);
        arrayList.add(p.W);
        arrayList.add(p.f12350a0);
        arrayList.add(p.S);
        arrayList.add(p.f12355d);
        arrayList.add(com.google.gson.internal.bind.c.f12260c);
        arrayList.add(p.Y);
        l lVarF = p.f();
        if (lVarF != null) {
            arrayList.add(lVarF);
        }
        arrayList.addAll(com.google.gson.internal.sql.d.f12439g);
        arrayList.add(com.google.gson.internal.bind.a.f12254c);
        arrayList.add(p.f12351b);
        arrayList.add(new com.google.gson.internal.bind.b(nVar));
        arrayList.add(new com.google.gson.internal.bind.j(nVar, this.f12222k));
        arrayList.add(fVar);
        arrayList.add(p.f12356d0);
        arrayList.add(new m(nVar, this.f12214c, this.f12212a, fVar, f(this.f12231t)));
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }

    d(Gson gson) {
        this.f12212a = o.f12405k;
        this.f12213b = LongSerializationPolicy.DEFAULT;
        this.f12214c = f12209x;
        HashMap map = new HashMap();
        this.f12215d = map;
        ArrayList arrayList = new ArrayList();
        this.f12216e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f12217f = arrayList2;
        this.f12218g = false;
        this.f12219h = f12208w;
        this.f12220i = 2;
        this.f12221j = 2;
        this.f12222k = false;
        this.f12223l = false;
        this.f12224m = true;
        this.f12225n = f12207v;
        this.f12226o = false;
        this.f12227p = f12206u;
        this.f12228q = true;
        this.f12229r = f12210y;
        this.f12230s = f12211z;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12231t = arrayDeque;
        this.f12212a = gson.excluder;
        this.f12214c = gson.fieldNamingStrategy;
        map.putAll(gson.instanceCreators);
        this.f12218g = gson.serializeNulls;
        this.f12222k = gson.complexMapKeySerialization;
        this.f12226o = gson.generateNonExecutableJson;
        this.f12224m = gson.htmlSafe;
        this.f12225n = gson.formattingStyle;
        this.f12227p = gson.strictness;
        this.f12223l = gson.serializeSpecialFloatingPointValues;
        this.f12213b = gson.longSerializationPolicy;
        this.f12219h = gson.datePattern;
        this.f12220i = gson.dateStyle;
        this.f12221j = gson.timeStyle;
        arrayList.addAll(gson.builderFactories);
        arrayList2.addAll(gson.builderHierarchyFactories);
        this.f12228q = gson.useJdkUnsafe;
        this.f12229r = gson.objectToNumberStrategy;
        this.f12230s = gson.numberToNumberStrategy;
        arrayDeque.addAll(gson.reflectionFilters);
    }
}
