package h9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class t implements f9.d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f13608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f13611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List[] f13612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f13613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f13614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f13615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z7.f f13616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z7.f f13617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z7.f f13618l;

    public t(String serialName, f fVar, int i10) {
        kotlin.jvm.internal.k.f(serialName, "serialName");
        this.f13607a = serialName;
        this.f13608b = fVar;
        this.f13609c = i10;
        this.f13610d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f13611e = strArr;
        int i12 = this.f13609c;
        this.f13612f = new List[i12];
        this.f13614h = new boolean[i12];
        this.f13615i = kotlin.collections.w.h();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f13616j = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.q
            @Override // m8.a
            public final Object invoke() {
                return t.r(this.f13604a);
            }
        });
        this.f13617k = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.r
            @Override // m8.a
            public final Object invoke() {
                return t.w(this.f13605a);
            }
        });
        this.f13618l = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.s
            @Override // m8.a
            public final Object invoke() {
                return Integer.valueOf(t.o(this.f13606a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(t tVar) {
        return u.a(tVar, tVar.t());
    }

    private final Map q() {
        HashMap map = new HashMap();
        int length = this.f13611e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f13611e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d9.b[] r(t tVar) {
        d9.b[] bVarArrChildSerializers;
        f fVar = tVar.f13608b;
        return (fVar == null || (bVarArrChildSerializers = fVar.childSerializers()) == null) ? v.f13619a : bVarArrChildSerializers;
    }

    private final d9.b[] s() {
        return (d9.b[]) this.f13616j.getValue();
    }

    private final int u() {
        return ((Number) this.f13618l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(t tVar, int i10) {
        return tVar.g(i10) + ": " + tVar.i(i10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f9.d[] w(t tVar) {
        ArrayList arrayList;
        d9.b[] bVarArrTypeParametersSerializers;
        f fVar = tVar.f13608b;
        if (fVar == null || (bVarArrTypeParametersSerializers = fVar.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
            for (d9.b bVar : bVarArrTypeParametersSerializers) {
                arrayList.add(bVar.getDescriptor());
            }
        }
        return n.b(arrayList);
    }

    @Override // f9.d
    public String a() {
        return this.f13607a;
    }

    @Override // h9.c
    public Set b() {
        return this.f13615i.keySet();
    }

    @Override // f9.d
    public boolean c() {
        return f9.d.a.c(this);
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.k.f(name, "name");
        Integer num = (Integer) this.f13615i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // f9.d
    public f9.f e() {
        return f9.g.a.f13408a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        f9.d dVar = (f9.d) obj;
        if (!kotlin.jvm.internal.k.a(a(), dVar.a()) || !Arrays.equals(t(), ((t) obj).t()) || f() != dVar.f()) {
            return false;
        }
        int iF = f();
        for (int i10 = 0; i10 < iF; i10++) {
            if (!kotlin.jvm.internal.k.a(i(i10).a(), dVar.i(i10).a()) || !kotlin.jvm.internal.k.a(i(i10).e(), dVar.i(i10).e())) {
                return false;
            }
        }
        return true;
    }

    @Override // f9.d
    public final int f() {
        return this.f13609c;
    }

    @Override // f9.d
    public String g(int i10) {
        return this.f13611e[i10];
    }

    @Override // f9.d
    public List getAnnotations() {
        List list = this.f13613g;
        return list == null ? kotlin.collections.k.l() : list;
    }

    @Override // f9.d
    public List h(int i10) {
        List list = this.f13612f[i10];
        return list == null ? kotlin.collections.k.l() : list;
    }

    public int hashCode() {
        return u();
    }

    @Override // f9.d
    public f9.d i(int i10) {
        return s()[i10].getDescriptor();
    }

    @Override // f9.d
    public boolean isInline() {
        return f9.d.a.b(this);
    }

    @Override // f9.d
    public boolean j(int i10) {
        return this.f13614h[i10];
    }

    public final void p(String name, boolean z10) {
        kotlin.jvm.internal.k.f(name, "name");
        String[] strArr = this.f13611e;
        int i10 = this.f13610d + 1;
        this.f13610d = i10;
        strArr[i10] = name;
        this.f13614h[i10] = z10;
        this.f13612f[i10] = null;
        if (i10 == this.f13609c - 1) {
            this.f13615i = q();
        }
    }

    public final f9.d[] t() {
        return (f9.d[]) this.f13617k.getValue();
    }

    public String toString() {
        return kotlin.collections.k.U(r8.g.k(0, this.f13609c), ", ", a() + '(', ")", 0, null, new m8.l() { // from class: h9.p
            @Override // m8.l
            public final Object invoke(Object obj) {
                return t.v(this.f13603a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
