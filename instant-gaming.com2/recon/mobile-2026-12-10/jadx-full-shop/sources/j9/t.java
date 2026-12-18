package j9;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.json.internal.JsonElementMarker;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class t extends g9.a implements g9.e, g9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i9.a f14230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WriteMode f14231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j9.a f14232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k9.b f14233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f14235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i9.c f14236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JsonElementMarker f14237h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14238a;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14239a;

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
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14239a = iArr;
        }
    }

    public t(i9.a json, WriteMode mode, j9.a lexer, f9.d descriptor, a aVar) {
        kotlin.jvm.internal.j.f(json, "json");
        kotlin.jvm.internal.j.f(mode, "mode");
        kotlin.jvm.internal.j.f(lexer, "lexer");
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        this.f14230a = json;
        this.f14231b = mode;
        this.f14232c = lexer;
        this.f14233d = json.d();
        this.f14234e = -1;
        this.f14235f = aVar;
        i9.c cVarC = json.c();
        this.f14236g = cVarC;
        this.f14237h = cVarC.j() ? null : new JsonElementMarker(descriptor);
    }

    private final void A(f9.d dVar) {
        while (d(dVar) != -1) {
        }
    }

    private final boolean B(a aVar, String str) {
        return false;
    }

    private final void t() {
        if (this.f14232c.C() != 4) {
            return;
        }
        j9.a.v(this.f14232c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean u(f9.d dVar, int i10) {
        String strD;
        i9.a aVar = this.f14230a;
        boolean zJ = dVar.j(i10);
        f9.d dVarI = dVar.i(i10);
        if (zJ && !dVarI.c() && this.f14232c.K(true)) {
            return true;
        }
        if (!kotlin.jvm.internal.j.a(dVarI.e(), f9.f.b.f13424a) || ((dVarI.c() && this.f14232c.K(false)) || (strD = this.f14232c.D(this.f14236g.q())) == null)) {
            return false;
        }
        int iH = o.h(dVarI, aVar, strD);
        boolean z10 = !aVar.c().j() && dVarI.c();
        if (iH == -3 && (zJ || z10)) {
            this.f14232c.n();
            return true;
        }
        return false;
    }

    private final int v() {
        boolean zJ = this.f14232c.J();
        if (!this.f14232c.e()) {
            if (!zJ || this.f14230a.c().d()) {
                return -1;
            }
            m.e(this.f14232c, "array");
            throw new KotlinNothingValueException();
        }
        int i10 = this.f14234e;
        if (i10 != -1 && !zJ) {
            j9.a.v(this.f14232c, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = i10 + 1;
        this.f14234e = i11;
        return i11;
    }

    private final int w() {
        int i10 = this.f14234e;
        boolean zJ = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f14232c.k(':');
        } else if (i10 != -1) {
            zJ = this.f14232c.J();
        }
        if (!this.f14232c.e()) {
            if (!zJ || this.f14230a.c().d()) {
                return -1;
            }
            m.f(this.f14232c, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (this.f14234e == -1) {
                j9.a aVar = this.f14232c;
                int i11 = aVar.f14203a;
                if (zJ) {
                    j9.a.v(aVar, "Unexpected leading comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                j9.a aVar2 = this.f14232c;
                boolean z11 = zJ;
                int i12 = aVar2.f14203a;
                if (!z11) {
                    j9.a.v(aVar2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i13 = this.f14234e + 1;
        this.f14234e = i13;
        return i13;
    }

    private final int x(f9.d dVar) {
        boolean zJ;
        boolean zJ2 = this.f14232c.J();
        while (true) {
            boolean z10 = true;
            if (!this.f14232c.e()) {
                if (zJ2 && !this.f14230a.c().d()) {
                    m.f(this.f14232c, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                JsonElementMarker jsonElementMarker = this.f14237h;
                if (jsonElementMarker != null) {
                    return jsonElementMarker.d();
                }
                return -1;
            }
            String strY = y();
            this.f14232c.k(':');
            int iH = o.h(dVar, this.f14230a, strY);
            if (iH == -3) {
                zJ = false;
            } else {
                if (!this.f14236g.g() || !u(dVar, iH)) {
                    JsonElementMarker jsonElementMarker2 = this.f14237h;
                    if (jsonElementMarker2 != null) {
                        jsonElementMarker2.c(iH);
                    }
                    return iH;
                }
                zJ = this.f14232c.J();
                z10 = false;
            }
            zJ2 = z10 ? z(strY) : zJ;
        }
    }

    private final String y() {
        return this.f14236g.q() ? this.f14232c.q() : this.f14232c.i();
    }

    private final boolean z(String str) {
        if (this.f14236g.k() || B(this.f14235f, str)) {
            this.f14232c.F(this.f14236g.q());
        } else {
            this.f14232c.y(str);
        }
        return this.f14232c.J();
    }

    @Override // g9.e
    public g9.c a(f9.d descriptor) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        WriteMode writeModeB = z.b(this.f14230a, descriptor);
        this.f14232c.f14204b.c(descriptor);
        this.f14232c.k(writeModeB.begin);
        t();
        int i10 = b.f14239a[writeModeB.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new t(this.f14230a, writeModeB, this.f14232c, descriptor, this.f14235f);
        }
        return (this.f14231b == writeModeB && this.f14230a.c().j()) ? this : new t(this.f14230a, writeModeB, this.f14232c, descriptor, this.f14235f);
    }

    @Override // g9.c
    public void b(f9.d descriptor) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        if (this.f14230a.c().k() && descriptor.f() == 0) {
            A(descriptor);
        }
        if (this.f14232c.J() && !this.f14230a.c().d()) {
            m.e(this.f14232c, "");
            throw new KotlinNothingValueException();
        }
        this.f14232c.k(this.f14231b.end);
        this.f14232c.f14204b.b();
    }

    @Override // g9.e
    public boolean c() {
        return this.f14232c.g();
    }

    @Override // g9.c
    public int d(f9.d descriptor) {
        int iW;
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        int i10 = b.f14239a[this.f14231b.ordinal()];
        if (i10 != 2) {
            iW = i10 != 4 ? v() : x(descriptor);
        } else {
            iW = w();
        }
        if (this.f14231b != WriteMode.MAP) {
            this.f14232c.f14204b.g(iW);
        }
        return iW;
    }

    @Override // g9.a, g9.c
    public Object f(f9.d descriptor, int i10, d9.a deserializer, Object obj) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        kotlin.jvm.internal.j.f(deserializer, "deserializer");
        boolean z10 = this.f14231b == WriteMode.MAP && (i10 & 1) == 0;
        if (z10) {
            this.f14232c.f14204b.d();
        }
        Object objF = super.f(descriptor, i10, deserializer, obj);
        if (z10) {
            this.f14232c.f14204b.f(objF);
        }
        return objF;
    }

    @Override // g9.a, g9.e
    public int h() {
        long jL = this.f14232c.l();
        int i10 = (int) jL;
        if (jL == i10) {
            return i10;
        }
        j9.a.v(this.f14232c, "Failed to parse int for input '" + jL + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // g9.e
    public Void i() {
        return null;
    }

    @Override // g9.a, g9.e
    public String k() {
        return this.f14236g.q() ? this.f14232c.q() : this.f14232c.n();
    }

    @Override // g9.a, g9.e
    public long l() {
        return this.f14232c.l();
    }

    @Override // g9.e
    public boolean m() {
        JsonElementMarker jsonElementMarker = this.f14237h;
        return ((jsonElementMarker != null ? jsonElementMarker.b() : false) || j9.a.L(this.f14232c, false, 1, null)) ? false : true;
    }

    @Override // g9.a, g9.e
    public Object q(d9.a deserializer) {
        kotlin.jvm.internal.j.f(deserializer, "deserializer");
        try {
            return deserializer.deserialize(this);
        } catch (MissingFieldException e10) {
            String message = e10.getMessage();
            kotlin.jvm.internal.j.c(message);
            if (kotlin.text.f.R(message, "at path", false, 2, null)) {
                throw e10;
            }
            throw new MissingFieldException(e10.a(), e10.getMessage() + " at path: " + this.f14232c.f14204b.a(), e10);
        }
    }

    @Override // g9.e
    public double r() {
        j9.a aVar = this.f14232c;
        String strP = aVar.p();
        try {
            double d10 = Double.parseDouble(strP);
            if (this.f14230a.c().b()) {
                return d10;
            }
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            m.i(this.f14232c, Double.valueOf(d10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            j9.a.v(aVar, "Failed to parse type 'double' for input '" + strP + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
