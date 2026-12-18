package j9;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends g9.b implements i9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f14240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i9.a f14241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WriteMode f14242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i9.d[] f14243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k9.b f14244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i9.c f14245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f14247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14248i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14249a;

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
            f14249a = iArr;
        }
    }

    public u(g composer, i9.a json, WriteMode mode, i9.d[] dVarArr) {
        kotlin.jvm.internal.j.f(composer, "composer");
        kotlin.jvm.internal.j.f(json, "json");
        kotlin.jvm.internal.j.f(mode, "mode");
        this.f14240a = composer;
        this.f14241b = json;
        this.f14242c = mode;
        this.f14243d = dVarArr;
        this.f14244e = l().d();
        this.f14245f = l().c();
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
        this.f14240a.c();
        r(str);
        this.f14240a.e(':');
        this.f14240a.m();
        r(str2);
    }

    @Override // g9.f
    public g9.d a(f9.d descriptor) {
        i9.d dVar;
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        WriteMode writeModeB = z.b(l(), descriptor);
        char c10 = writeModeB.begin;
        if (c10 != 0) {
            this.f14240a.e(c10);
            this.f14240a.b();
        }
        String str = this.f14247h;
        if (str != null) {
            String strA = this.f14248i;
            if (strA == null) {
                strA = descriptor.a();
            }
            u(str, strA);
            this.f14247h = null;
            this.f14248i = null;
        }
        if (this.f14242c == writeModeB) {
            return this;
        }
        i9.d[] dVarArr = this.f14243d;
        return (dVarArr == null || (dVar = dVarArr[writeModeB.ordinal()]) == null) ? new u(this.f14240a, l(), writeModeB, this.f14243d) : dVar;
    }

    @Override // g9.d
    public void b(f9.d descriptor) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        if (this.f14242c.end != 0) {
            this.f14240a.n();
            this.f14240a.d();
            this.f14240a.e(this.f14242c.end);
        }
    }

    @Override // g9.f
    public void c() {
        this.f14240a.i("null");
    }

    @Override // g9.f
    public void e(double d10) {
        if (this.f14246g) {
            r(String.valueOf(d10));
        } else {
            this.f14240a.f(d10);
        }
        if (this.f14245f.b()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw m.a(Double.valueOf(d10), this.f14240a.f14214a.toString());
        }
    }

    @Override // g9.f
    public void f(boolean z10) {
        if (this.f14246g) {
            r(String.valueOf(z10));
        } else {
            this.f14240a.j(z10);
        }
    }

    @Override // g9.d
    public boolean j(f9.d descriptor, int i10) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        return this.f14245f.i();
    }

    @Override // i9.d
    public i9.a l() {
        return this.f14241b;
    }

    @Override // g9.b, g9.f
    public void m(int i10) {
        if (this.f14246g) {
            r(String.valueOf(i10));
        } else {
            this.f14240a.g(i10);
        }
    }

    @Override // g9.b, g9.d
    public void o(f9.d descriptor, int i10, d9.c serializer, Object obj) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        kotlin.jvm.internal.j.f(serializer, "serializer");
        if (obj != null || this.f14245f.j()) {
            super.o(descriptor, i10, serializer, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    @Override // g9.b, g9.f
    public void p(d9.c serializer, Object obj) {
        String strA;
        kotlin.jvm.internal.j.f(serializer, "serializer");
        if (l().c().p()) {
            serializer.serialize(this, obj);
            return;
        }
        int i10 = s.a.f14229a[l().c().f().ordinal()];
        if (i10 == 1 || i10 == 2) {
            strA = null;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f9.f fVarE = serializer.getDescriptor().e();
            if (kotlin.jvm.internal.j.a(fVarE, f9.g.a.f13425a) || kotlin.jvm.internal.j.a(fVarE, f9.g.d.f13428a)) {
                strA = s.a(serializer.getDescriptor(), l());
            } else {
                strA = null;
            }
        }
        if (strA != null) {
            String strA2 = serializer.getDescriptor().a();
            this.f14247h = strA;
            this.f14248i = strA2;
        }
        serializer.serialize(this, obj);
    }

    @Override // g9.b, g9.f
    public void q(long j10) {
        if (this.f14246g) {
            r(String.valueOf(j10));
        } else {
            this.f14240a.h(j10);
        }
    }

    @Override // g9.b, g9.f
    public void r(String value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.f14240a.k(value);
    }

    @Override // g9.b
    public boolean s(f9.d descriptor, int i10) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        int i11 = a.f14249a[this.f14242c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f14240a.a()) {
                        this.f14240a.e(',');
                    }
                    this.f14240a.c();
                    r(o.g(descriptor, l(), i10));
                    this.f14240a.e(':');
                    this.f14240a.m();
                } else {
                    if (i10 == 0) {
                        this.f14246g = true;
                    }
                    if (i10 == 1) {
                        this.f14240a.e(',');
                        this.f14240a.m();
                        this.f14246g = false;
                    }
                }
            } else if (this.f14240a.a()) {
                this.f14246g = true;
                this.f14240a.c();
            } else {
                if (i10 % 2 == 0) {
                    this.f14240a.e(',');
                    this.f14240a.c();
                    z10 = true;
                } else {
                    this.f14240a.e(':');
                    this.f14240a.m();
                }
                this.f14246g = z10;
            }
        } else {
            if (!this.f14240a.a()) {
                this.f14240a.e(',');
            }
            this.f14240a.c();
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(l output, i9.a json, WriteMode mode, i9.d[] modeReuseCache) {
        this(i.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.j.f(output, "output");
        kotlin.jvm.internal.j.f(json, "json");
        kotlin.jvm.internal.j.f(mode, "mode");
        kotlin.jvm.internal.j.f(modeReuseCache, "modeReuseCache");
    }
}
