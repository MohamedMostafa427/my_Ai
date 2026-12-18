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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    static final n A;
    static final com.google.gson.internal.bind.f B;
    static final d C;
    static final List D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Strictness f12220u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final c f12221v = c.f12215d;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f12222w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final b f12223x = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final j f12224y = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final j f12225z = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o f12226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LongSerializationPolicy f12227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f12228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f12229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f12230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List f12231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f12233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f12234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f12236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f12237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f12238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    c f12239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f12240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Strictness f12241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f12242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    j f12243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    j f12244s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ArrayDeque f12245t;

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
        this.f12226a = o.f12419k;
        this.f12227b = LongSerializationPolicy.DEFAULT;
        this.f12228c = f12223x;
        this.f12229d = new HashMap();
        this.f12230e = new ArrayList();
        this.f12231f = new ArrayList();
        this.f12232g = false;
        this.f12233h = f12222w;
        this.f12234i = 2;
        this.f12235j = 2;
        this.f12236k = false;
        this.f12237l = false;
        this.f12238m = true;
        this.f12239n = f12221v;
        this.f12240o = false;
        this.f12241p = f12220u;
        this.f12242q = true;
        this.f12243r = f12224y;
        this.f12244s = f12225z;
        this.f12245t = new ArrayDeque();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c A[PHI: r1
      0x002c: PHI (r1v3 com.google.gson.l) = (r1v2 com.google.gson.l), (r1v8 com.google.gson.l) binds: [B:15:0x003f, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    private void a(List list) {
        l lVarA;
        l lVarA2;
        boolean z10 = com.google.gson.internal.sql.d.f12447a;
        String str = this.f12233h;
        l lVarA3 = null;
        if (str == null || str.trim().isEmpty()) {
            int i10 = this.f12234i;
            if (i10 == 2 && this.f12235j == 2) {
                return;
            }
            lVarA = com.google.gson.internal.bind.c.b.f12277b.a(i10, this.f12235j);
            if (z10) {
                lVarA3 = com.google.gson.internal.sql.d.f12449c.a(this.f12234i, this.f12235j);
                lVarA2 = com.google.gson.internal.sql.d.f12448b.a(this.f12234i, this.f12235j);
            } else {
                lVarA2 = null;
            }
        } else {
            lVarA = com.google.gson.internal.bind.c.b.f12277b.b(this.f12233h);
            if (z10) {
                lVarA3 = com.google.gson.internal.sql.d.f12449c.b(this.f12233h);
                lVarA2 = com.google.gson.internal.sql.d.f12448b.b(this.f12233h);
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
        if (!this.f12230e.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f12230e);
            Collections.reverse(arrayList);
            list.addAll(arrayList);
        }
        if (this.f12231f.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f12231f);
        Collections.reverse(arrayList2);
        list.addAll(arrayList2);
    }

    private k d() {
        return this.f12237l ? p.f12390x : p.f12391y;
    }

    private k e() {
        return this.f12237l ? p.f12388v : p.f12389w;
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
        arrayList.add(p.f12368c0);
        arrayList.add(com.google.gson.internal.bind.l.e(this.f12243r));
        arrayList.add(this.f12226a);
        b(arrayList);
        a(arrayList);
        arrayList.add(p.I);
        arrayList.add(p.f12379m);
        arrayList.add(p.f12373g);
        arrayList.add(p.f12375i);
        arrayList.add(p.f12377k);
        k kVarB = this.f12227b.b();
        arrayList.add(p.h(Long.TYPE, Long.class, kVarB));
        arrayList.add(p.h(Double.TYPE, Double.class, d()));
        arrayList.add(p.h(Float.TYPE, Float.class, e()));
        arrayList.add(com.google.gson.internal.bind.k.e(this.f12244s));
        arrayList.add(p.f12381o);
        arrayList.add(p.f12383q);
        arrayList.add(p.g(AtomicLong.class, p.c(kVarB)));
        arrayList.add(p.g(AtomicLongArray.class, p.d(kVarB)));
        arrayList.add(p.f12385s);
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
        arrayList.add(p.f12364a0);
        arrayList.add(p.S);
        arrayList.add(p.f12369d);
        arrayList.add(com.google.gson.internal.bind.c.f12274c);
        arrayList.add(p.Y);
        l lVarF = p.f();
        if (lVarF != null) {
            arrayList.add(lVarF);
        }
        arrayList.addAll(com.google.gson.internal.sql.d.f12453g);
        arrayList.add(com.google.gson.internal.bind.a.f12268c);
        arrayList.add(p.f12365b);
        arrayList.add(new com.google.gson.internal.bind.b(nVar));
        arrayList.add(new com.google.gson.internal.bind.j(nVar, this.f12236k));
        arrayList.add(fVar);
        arrayList.add(p.f12370d0);
        arrayList.add(new m(nVar, this.f12228c, this.f12226a, fVar, f(this.f12245t)));
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }

    d(Gson gson) {
        this.f12226a = o.f12419k;
        this.f12227b = LongSerializationPolicy.DEFAULT;
        this.f12228c = f12223x;
        HashMap map = new HashMap();
        this.f12229d = map;
        ArrayList arrayList = new ArrayList();
        this.f12230e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f12231f = arrayList2;
        this.f12232g = false;
        this.f12233h = f12222w;
        this.f12234i = 2;
        this.f12235j = 2;
        this.f12236k = false;
        this.f12237l = false;
        this.f12238m = true;
        this.f12239n = f12221v;
        this.f12240o = false;
        this.f12241p = f12220u;
        this.f12242q = true;
        this.f12243r = f12224y;
        this.f12244s = f12225z;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12245t = arrayDeque;
        this.f12226a = gson.excluder;
        this.f12228c = gson.fieldNamingStrategy;
        map.putAll(gson.instanceCreators);
        this.f12232g = gson.serializeNulls;
        this.f12236k = gson.complexMapKeySerialization;
        this.f12240o = gson.generateNonExecutableJson;
        this.f12238m = gson.htmlSafe;
        this.f12239n = gson.formattingStyle;
        this.f12241p = gson.strictness;
        this.f12237l = gson.serializeSpecialFloatingPointValues;
        this.f12227b = gson.longSerializationPolicy;
        this.f12233h = gson.datePattern;
        this.f12234i = gson.dateStyle;
        this.f12235j = gson.timeStyle;
        arrayList.addAll(gson.builderFactories);
        arrayList2.addAll(gson.builderHierarchyFactories);
        this.f12242q = gson.useJdkUnsafe;
        this.f12243r = gson.objectToNumberStrategy;
        this.f12244s = gson.numberToNumberStrategy;
        arrayDeque.addAll(gson.reflectionFilters);
    }
}
