package j9;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.json.internal.JsonElementMarker;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class t extends g9.a implements g9.e, g9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i9.a f14213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WriteMode f14214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j9.a f14215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k9.b f14216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f14218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i9.c f14219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JsonElementMarker f14220h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14221a;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14222a;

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
            f14222a = iArr;
        }
    }

    public t(i9.a json, WriteMode mode, j9.a lexer, f9.d descriptor, a aVar) {
        kotlin.jvm.internal.k.f(json, "json");
        kotlin.jvm.internal.k.f(mode, "mode");
        kotlin.jvm.internal.k.f(lexer, "lexer");
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        this.f14213a = json;
        this.f14214b = mode;
        this.f14215c = lexer;
        this.f14216d = json.d();
        this.f14217e = -1;
        this.f14218f = aVar;
        i9.c cVarC = json.c();
        this.f14219g = cVarC;
        this.f14220h = cVarC.j() ? null : new JsonElementMarker(descriptor);
    }

    private final void A(f9.d dVar) {
        while (d(dVar) != -1) {
        }
    }

    private final boolean B(a aVar, String str) {
        return false;
    }

    private final void t() {
        if (this.f14215c.C() != 4) {
            return;
        }
        j9.a.v(this.f14215c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean u(f9.d dVar, int i10) {
        String strD;
        i9.a aVar = this.f14213a;
        boolean zJ = dVar.j(i10);
        f9.d dVarI = dVar.i(i10);
        if (zJ && !dVarI.c() && this.f14215c.K(true)) {
            return true;
        }
        if (!kotlin.jvm.internal.k.a(dVarI.e(), f9.f.b.f13407a) || ((dVarI.c() && this.f14215c.K(false)) || (strD = this.f14215c.D(this.f14219g.q())) == null)) {
            return false;
        }
        int iH = o.h(dVarI, aVar, strD);
        boolean z10 = !aVar.c().j() && dVarI.c();
        if (iH == -3 && (zJ || z10)) {
            this.f14215c.n();
            return true;
        }
        return false;
    }

    private final int v() {
        boolean zJ = this.f14215c.J();
        if (!this.f14215c.e()) {
            if (!zJ || this.f14213a.c().d()) {
                return -1;
            }
            m.e(this.f14215c, "array");
            throw new KotlinNothingValueException();
        }
        int i10 = this.f14217e;
        if (i10 != -1 && !zJ) {
            j9.a.v(this.f14215c, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = i10 + 1;
        this.f14217e = i11;
        return i11;
    }

    private final int w() {
        int i10 = this.f14217e;
        boolean zJ = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f14215c.k(':');
        } else if (i10 != -1) {
            zJ = this.f14215c.J();
        }
        if (!this.f14215c.e()) {
            if (!zJ || this.f14213a.c().d()) {
                return -1;
            }
            m.f(this.f14215c, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (this.f14217e == -1) {
                j9.a aVar = this.f14215c;
                int i11 = aVar.f14186a;
                if (zJ) {
                    j9.a.v(aVar, "Unexpected leading comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                j9.a aVar2 = this.f14215c;
                boolean z11 = zJ;
                int i12 = aVar2.f14186a;
                if (!z11) {
                    j9.a.v(aVar2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i13 = this.f14217e + 1;
        this.f14217e = i13;
        return i13;
    }

    private final int x(f9.d dVar) {
        boolean zJ;
        boolean zJ2 = this.f14215c.J();
        while (true) {
            boolean z10 = true;
            if (!this.f14215c.e()) {
                if (zJ2 && !this.f14213a.c().d()) {
                    m.f(this.f14215c, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                JsonElementMarker jsonElementMarker = this.f14220h;
                if (jsonElementMarker != null) {
                    return jsonElementMarker.d();
                }
                return -1;
            }
            String strY = y();
            this.f14215c.k(':');
            int iH = o.h(dVar, this.f14213a, strY);
            if (iH == -3) {
                zJ = false;
            } else {
                if (!this.f14219g.g() || !u(dVar, iH)) {
                    JsonElementMarker jsonElementMarker2 = this.f14220h;
                    if (jsonElementMarker2 != null) {
                        jsonElementMarker2.c(iH);
                    }
                    return iH;
                }
                zJ = this.f14215c.J();
                z10 = false;
            }
            zJ2 = z10 ? z(strY) : zJ;
        }
    }

    private final String y() {
        return this.f14219g.q() ? this.f14215c.q() : this.f14215c.i();
    }

    private final boolean z(String str) {
        if (this.f14219g.k() || B(this.f14218f, str)) {
            this.f14215c.F(this.f14219g.q());
        } else {
            this.f14215c.y(str);
        }
        return this.f14215c.J();
    }

    @Override // g9.e
    public g9.c a(f9.d descriptor) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        WriteMode writeModeB = z.b(this.f14213a, descriptor);
        this.f14215c.f14187b.c(descriptor);
        this.f14215c.k(writeModeB.begin);
        t();
        int i10 = b.f14222a[writeModeB.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new t(this.f14213a, writeModeB, this.f14215c, descriptor, this.f14218f);
        }
        return (this.f14214b == writeModeB && this.f14213a.c().j()) ? this : new t(this.f14213a, writeModeB, this.f14215c, descriptor, this.f14218f);
    }

    @Override // g9.c
    public void b(f9.d descriptor) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        if (this.f14213a.c().k() && descriptor.f() == 0) {
            A(descriptor);
        }
        if (this.f14215c.J() && !this.f14213a.c().d()) {
            m.e(this.f14215c, "");
            throw new KotlinNothingValueException();
        }
        this.f14215c.k(this.f14214b.end);
        this.f14215c.f14187b.b();
    }

    @Override // g9.e
    public boolean c() {
        return this.f14215c.g();
    }

    @Override // g9.c
    public int d(f9.d descriptor) {
        int iW;
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        int i10 = b.f14222a[this.f14214b.ordinal()];
        if (i10 != 2) {
            iW = i10 != 4 ? v() : x(descriptor);
        } else {
            iW = w();
        }
        if (this.f14214b != WriteMode.MAP) {
            this.f14215c.f14187b.g(iW);
        }
        return iW;
    }

    @Override // g9.a, g9.c
    public Object f(f9.d descriptor, int i10, d9.a deserializer, Object obj) {
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        kotlin.jvm.internal.k.f(deserializer, "deserializer");
        boolean z10 = this.f14214b == WriteMode.MAP && (i10 & 1) == 0;
        if (z10) {
            this.f14215c.f14187b.d();
        }
        Object objF = super.f(descriptor, i10, deserializer, obj);
        if (z10) {
            this.f14215c.f14187b.f(objF);
        }
        return objF;
    }

    @Override // g9.a, g9.e
    public int h() {
        long jL = this.f14215c.l();
        int i10 = (int) jL;
        if (jL == i10) {
            return i10;
        }
        j9.a.v(this.f14215c, "Failed to parse int for input '" + jL + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // g9.e
    public Void i() {
        return null;
    }

    @Override // g9.a, g9.e
    public String k() {
        return this.f14219g.q() ? this.f14215c.q() : this.f14215c.n();
    }

    @Override // g9.a, g9.e
    public long l() {
        return this.f14215c.l();
    }

    @Override // g9.e
    public boolean m() {
        JsonElementMarker jsonElementMarker = this.f14220h;
        return ((jsonElementMarker != null ? jsonElementMarker.b() : false) || j9.a.L(this.f14215c, false, 1, null)) ? false : true;
    }

    @Override // g9.a, g9.e
    public Object q(d9.a deserializer) {
        kotlin.jvm.internal.k.f(deserializer, "deserializer");
        try {
            return deserializer.deserialize(this);
        } catch (MissingFieldException e10) {
            String message = e10.getMessage();
            kotlin.jvm.internal.k.c(message);
            if (kotlin.text.f.R(message, "at path", false, 2, null)) {
                throw e10;
            }
            throw new MissingFieldException(e10.a(), e10.getMessage() + " at path: " + this.f14215c.f14187b.a(), e10);
        }
    }

    @Override // g9.e
    public double r() {
        j9.a aVar = this.f14215c;
        String strP = aVar.p();
        try {
            double d10 = Double.parseDouble(strP);
            if (this.f14213a.c().b()) {
                return d10;
            }
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            m.i(this.f14215c, Double.valueOf(d10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            j9.a.v(aVar, "Failed to parse type 'double' for input '" + strP + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
