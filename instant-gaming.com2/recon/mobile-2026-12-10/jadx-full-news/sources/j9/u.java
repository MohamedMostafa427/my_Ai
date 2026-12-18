package j9;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends g9.b implements i9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f14223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i9.a f14224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WriteMode f14225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i9.d[] f14226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k9.b f14227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i9.c f14228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f14230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14231i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14232a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14232a = iArr;
        }
    }

    public u(g composer, i9.a json, WriteMode mode, i9.d[] dVarArr) {
        kotlin.jvm.internal.k.f(composer, "composer");
        kotlin.jvm.internal.k.f(json, "json");
        kotlin.jvm.internal.k.f(mode, "mode");
        this.f14223a = composer;
        this.f14224b = json;
        this.f14225c = mode;
        this.f14226d = dVarArr;
        this.f14227e = l().d();
        this.f14228f = l().c();
        int iOrdinal = mode.ordinal();
        if (dVarArr != null) {
            i9.d dVar = dVarArr[iOrdinal];
            if (dVar == null && dVar == this) {
                return;
            }
            dVarArr[iOrdinal] = this;
        }
    }

    private final void u(String str, String str2) {
        this.f14223a.c();
        r(str);
        this.f14223a.e(':');
        this.f14223a.m();
        r(str2);
    }

    @Override // g9.f
    public g9.d a(f9.d descriptor) {
        i9.d dVar;
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        WriteMode writeModeB = z.b(l(), descriptor);
        char c10 = writeModeB.begin;
        if (c10 != 0) {
            this.f14223a.e(c10);
            this.f14223a.b();
        }
        String str = this.f14230h;
        if (str != null) {
            String strA = this.f14231i;
            if (strA == null) {
                strA = descriptor.a();
            }
            u(str, strA);
            this.f14230h = null;
            this.f14231i = null;
        }
        if (this.f14225c == writeModeB) {
            return this;
        }
        i9.d[] dVarArr = this.f14226d;
        return (dVarArr == null || (dVar = dVarArr[writeModeB.ordinal()]) == null) ? new u(this.f14223a, l(), writeModeB, this.f14226d) : dVar;
    }

    @Override // g9.d
    public void b(f9.d descriptor) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        if (this.f14225c.end != 0) {
            this.f14223a.n();
            this.f14223a.d();
            this.f14223a.e(this.f14225c.end);
        }
    }

    @Override // g9.f
    public void c() {
        this.f14223a.i("null");
    }

    @Override // g9.f
    public void e(double d10) {
        if (this.f14229g) {
            r(String.valueOf(d10));
        } else {
            this.f14223a.f(d10);
        }
        if (this.f14228f.b()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw m.a(Double.valueOf(d10), this.f14223a.f14197a.toString());
        }
    }

    @Override // g9.f
    public void f(boolean z10) {
        if (this.f14229g) {
            r(String.valueOf(z10));
        } else {
            this.f14223a.j(z10);
        }
    }

    @Override // g9.d
    public boolean j(f9.d descriptor, int i10) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        return this.f14228f.i();
    }

    @Override // i9.d
    public i9.a l() {
        return this.f14224b;
    }

    @Override // g9.b, g9.f
    public void m(int i10) {
        if (this.f14229g) {
            r(String.valueOf(i10));
        } else {
            this.f14223a.g(i10);
        }
    }

    @Override // g9.b, g9.d
    public void o(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        kotlin.jvm.internal.k.f(serializer, "serializer");
        if (obj != null || this.f14228f.j()) {
            super.o(descriptor, i10, serializer, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    @Override // g9.b, g9.f
    public void p(d9.c serializer, Object obj) {
        String strA;
        kotlin.jvm.internal.k.f(serializer, "serializer");
        if (l().c().p()) {
            serializer.serialize(this, obj);
            return;
        }
        int i10 = s.a.f14212a[l().c().f().ordinal()];
        if (i10 == 1 || i10 == 2) {
            strA = null;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f9.f fVarE = serializer.getDescriptor().e();
            if (kotlin.jvm.internal.k.a(fVarE, f9.g.a.f13408a) || kotlin.jvm.internal.k.a(fVarE, f9.g.d.f13411a)) {
                strA = s.a(serializer.getDescriptor(), l());
            } else {
                strA = null;
            }
        }
        if (strA != null) {
            String strA2 = serializer.getDescriptor().a();
            this.f14230h = strA;
            this.f14231i = strA2;
        }
        serializer.serialize(this, obj);
    }

    @Override // g9.b, g9.f
    public void q(long j10) {
        if (this.f14229g) {
            r(String.valueOf(j10));
        } else {
            this.f14223a.h(j10);
        }
    }

    @Override // g9.b, g9.f
    public void r(String value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f14223a.k(value);
    }

    @Override // g9.b
    public boolean s(f9.d descriptor, int i10) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        int i11 = a.f14232a[this.f14225c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f14223a.a()) {
                        this.f14223a.e(',');
                    }
                    this.f14223a.c();
                    r(o.g(descriptor, l(), i10));
                    this.f14223a.e(':');
                    this.f14223a.m();
                } else {
                    if (i10 == 0) {
                        this.f14229g = true;
                    }
                    if (i10 == 1) {
                        this.f14223a.e(',');
                        this.f14223a.m();
                        this.f14229g = false;
                    }
                }
            } else if (this.f14223a.a()) {
                this.f14229g = true;
                this.f14223a.c();
            } else {
                if (i10 % 2 == 0) {
                    this.f14223a.e(',');
                    this.f14223a.c();
                    z10 = true;
                } else {
                    this.f14223a.e(':');
                    this.f14223a.m();
                }
                this.f14229g = z10;
            }
        } else {
            if (!this.f14223a.a()) {
                this.f14223a.e(',');
            }
            this.f14223a.c();
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(l output, i9.a json, WriteMode mode, i9.d[] modeReuseCache) {
        this(i.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.k.f(output, "output");
        kotlin.jvm.internal.k.f(json, "json");
        kotlin.jvm.internal.k.f(mode, "mode");
        kotlin.jvm.internal.k.f(modeReuseCache, "modeReuseCache");
    }
}
