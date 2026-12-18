package h9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class t implements f9.d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f13625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f13628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List[] f13629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f13630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f13631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f13632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z7.f f13633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z7.f f13634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z7.f f13635l;

    public t(String serialName, f fVar, int i10) {
        kotlin.jvm.internal.j.f(serialName, "serialName");
        this.f13624a = serialName;
        this.f13625b = fVar;
        this.f13626c = i10;
        this.f13627d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f13628e = strArr;
        int i12 = this.f13626c;
        this.f13629f = new List[i12];
        this.f13631h = new boolean[i12];
        this.f13632i = kotlin.collections.w.h();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f13633j = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.q
            @Override // m8.a
            public final Object invoke() {
                return t.r(this.f13621a);
            }
        });
        this.f13634k = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.r
            @Override // m8.a
            public final Object invoke() {
                return t.w(this.f13622a);
            }
        });
        this.f13635l = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: h9.s
            @Override // m8.a
            public final Object invoke() {
                return Integer.valueOf(t.o(this.f13623a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(t tVar) {
        return u.a(tVar, tVar.t());
    }

    private final Map q() {
        HashMap map = new HashMap();
        int length = this.f13628e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f13628e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d9.b[] r(t tVar) {
        d9.b[] bVarArrChildSerializers;
        f fVar = tVar.f13625b;
        return (fVar == null || (bVarArrChildSerializers = fVar.childSerializers()) == null) ? v.f13636a : bVarArrChildSerializers;
    }

    private final d9.b[] s() {
        return (d9.b[]) this.f13633j.getValue();
    }

    private final int u() {
        return ((Number) this.f13635l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(t tVar, int i10) {
        return tVar.g(i10) + ": " + tVar.i(i10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f9.d[] w(t tVar) {
        ArrayList arrayList;
        d9.b[] bVarArrTypeParametersSerializers;
        f fVar = tVar.f13625b;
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
        return this.f13624a;
    }

    @Override // h9.c
    public Set b() {
        return this.f13632i.keySet();
    }

    @Override // f9.d
    public boolean c() {
        return f9.d.a.c(this);
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        Integer num = (Integer) this.f13632i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // f9.d
    public f9.f e() {
        return f9.g.a.f13425a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        f9.d dVar = (f9.d) obj;
        if (!kotlin.jvm.internal.j.a(a(), dVar.a()) || !Arrays.equals(t(), ((t) obj).t()) || f() != dVar.f()) {
            return false;
        }
        int iF = f();
        for (int i10 = 0; i10 < iF; i10++) {
            if (!kotlin.jvm.internal.j.a(i(i10).a(), dVar.i(i10).a()) || !kotlin.jvm.internal.j.a(i(i10).e(), dVar.i(i10).e())) {
                return false;
            }
        }
        return true;
    }

    @Override // f9.d
    public final int f() {
        return this.f13626c;
    }

    @Override // f9.d
    public String g(int i10) {
        return this.f13628e[i10];
    }

    @Override // f9.d
    public List getAnnotations() {
        List list = this.f13630g;
        return list == null ? kotlin.collections.k.l() : list;
    }

    @Override // f9.d
    public List h(int i10) {
        List list = this.f13629f[i10];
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
        return this.f13631h[i10];
    }

    public final void p(String name, boolean z10) {
        kotlin.jvm.internal.j.f(name, "name");
        String[] strArr = this.f13628e;
        int i10 = this.f13627d + 1;
        this.f13627d = i10;
        strArr[i10] = name;
        this.f13631h[i10] = z10;
        this.f13629f[i10] = null;
        if (i10 == this.f13626c - 1) {
            this.f13632i = q();
        }
    }

    public final f9.d[] t() {
        return (f9.d[]) this.f13634k.getValue();
    }

    public String toString() {
        return kotlin.collections.k.U(r8.g.k(0, this.f13626c), ", ", a() + '(', ")", 0, null, new m8.l() { // from class: h9.p
            @Override // m8.l
            public final Object invoke(Object obj) {
                return t.v(this.f13620a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
