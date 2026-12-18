package androidx.datastore.preferences.protobuf;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.util.Constants;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f0 implements p0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f3214r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f3215s = y0.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f3216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f3217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c0 f3220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f3222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProtoSyntax f3223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f3224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f3225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f3226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final h0 f3228m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s f3229n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final v0 f3230o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l f3231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x f3232q;

    private f0(int[] iArr, Object[] objArr, int i10, int i11, c0 c0Var, ProtoSyntax protoSyntax, boolean z10, int[] iArr2, int i12, int i13, h0 h0Var, s sVar, v0 v0Var, l lVar, x xVar) {
        this.f3216a = iArr;
        this.f3217b = objArr;
        this.f3218c = i10;
        this.f3219d = i11;
        this.f3222g = c0Var instanceof GeneratedMessageLite;
        this.f3223h = protoSyntax;
        this.f3221f = lVar != null && lVar.e(c0Var);
        this.f3224i = z10;
        this.f3225j = iArr2;
        this.f3226k = i12;
        this.f3227l = i13;
        this.f3228m = h0Var;
        this.f3229n = sVar;
        this.f3230o = v0Var;
        this.f3231p = lVar;
        this.f3220e = c0Var;
        this.f3232q = xVar;
    }

    private boolean A(Object obj, int i10, int i11) {
        Map mapH = this.f3232q.h(y0.z(obj, R(i10)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.f3232q.c(r(i11)).f3313c.a() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        p0 p0VarC = null;
        for (Object obj2 : mapH.values()) {
            if (p0VarC == null) {
                p0VarC = l0.a().c(obj2.getClass());
            }
            if (!p0VarC.c(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).y();
        }
        return true;
    }

    private boolean C(Object obj, Object obj2, int i10) {
        long jY = Y(i10) & 1048575;
        return y0.w(obj, jY) == y0.w(obj2, jY);
    }

    private boolean D(Object obj, int i10, int i11) {
        return y0.w(obj, (long) (Y(i11) & 1048575)) == i10;
    }

    private static boolean E(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static long F(Object obj, long j10) {
        return y0.x(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:229:0x06d2 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #9 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:274:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:234:0x06df A[LOOP:2: B:232:0x06db->B:234:0x06df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x06f7 A[Catch: all -> 0x06f3, TRY_ENTER, TryCatch #9 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:274:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:246:0x070a A[LOOP:3: B:244:0x0706->B:246:0x070a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x072d A[LOOP:4: B:254:0x0729->B:256:0x072d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0740  */
    /* JADX WARN: Code duplicated, block: B:316:0x06d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0703 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    private void G(v0 v0Var, l lVar, Object obj, o0 o0Var, k kVar) throws Throwable {
        Object obj2;
        int i10;
        Object objO;
        v0 v0Var2;
        f0 f0Var;
        Object obj3;
        Object objF;
        v0 v0Var3;
        l lVar2;
        Object objB;
        v0 v0Var4;
        int i11;
        Object objO2;
        int i12;
        o0 o0Var2;
        f0 f0Var2;
        Object obj4;
        Object obj5;
        f0 f0Var3 = this;
        k kVar2 = kVar;
        o oVarD = null;
        Object objG = null;
        while (true) {
            try {
                int iW = o0Var.w();
                int iX = f0Var3.X(iW);
                if (iX >= 0) {
                    obj3 = obj;
                    kVar = kVar2;
                    objF = objG;
                    v0Var3 = v0Var;
                    o0 o0Var3 = o0Var;
                    try {
                        int iK0 = f0Var3.k0(iX);
                        try {
                            switch (j0(iK0)) {
                                case 0:
                                    y0.K(obj3, R(iK0), o0Var3.readDouble());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 1:
                                    y0.L(obj3, R(iK0), o0Var3.readFloat());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 2:
                                    y0.N(obj3, R(iK0), o0Var3.G());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 3:
                                    y0.N(obj3, R(iK0), o0Var3.c());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 4:
                                    y0.M(obj3, R(iK0), o0Var3.B());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 5:
                                    y0.N(obj3, R(iK0), o0Var3.d());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 6:
                                    y0.M(obj3, R(iK0), o0Var3.h());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 7:
                                    y0.E(obj3, R(iK0), o0Var3.i());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 8:
                                    f0Var3.b0(obj3, iK0, o0Var3);
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 9:
                                    c0 c0Var = (c0) f0Var3.L(obj3, iX);
                                    o0Var3.J(c0Var, f0Var3.s(iX), kVar);
                                    f0Var3.h0(obj3, iX, c0Var);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 10:
                                    y0.O(obj3, R(iK0), o0Var3.z());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 11:
                                    y0.M(obj3, R(iK0), o0Var3.l());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 12:
                                    int iQ = o0Var3.q();
                                    f0Var3.q(iX);
                                    y0.M(obj3, R(iK0), iQ);
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 13:
                                    y0.M(obj3, R(iK0), o0Var3.D());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 14:
                                    y0.N(obj3, R(iK0), o0Var3.j());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 15:
                                    y0.M(obj3, R(iK0), o0Var3.s());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 16:
                                    y0.N(obj3, R(iK0), o0Var3.t());
                                    f0Var3.e0(obj3, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 17:
                                    c0 c0Var2 = (c0) f0Var3.L(obj3, iX);
                                    o0Var3.L(c0Var2, f0Var3.s(iX), kVar);
                                    f0Var3.h0(obj3, iX, c0Var2);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 18:
                                    o0Var3.F(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 19:
                                    o0Var3.A(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 20:
                                    o0Var3.m(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 21:
                                    o0Var3.k(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 22:
                                    o0Var3.o(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 23:
                                    o0Var3.I(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 24:
                                    o0Var3.r(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 25:
                                    o0Var3.u(f0Var3.f3229n.c(obj3, R(iK0)));
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 26:
                                    f0Var3.c0(obj3, iK0, o0Var3);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 27:
                                    v0Var = v0Var3;
                                    obj2 = obj3;
                                    f0 f0Var4 = f0Var3;
                                    try {
                                        kVar = kVar;
                                        try {
                                            f0Var3.a0(obj2, iK0, o0Var3, f0Var4.s(iX), kVar);
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            objG = objF;
                                            try {
                                                if (v0Var.q(o0Var3)) {
                                                    if (objG == null) {
                                                        objG = v0Var.f(obj2);
                                                    }
                                                    if (!v0Var.m(objG, o0Var3, 0)) {
                                                        objO2 = objG;
                                                        for (i11 = f0Var3.f3226k; i11 < f0Var3.f3227l; i11++) {
                                                            objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                        }
                                                        if (objO2 == null) {
                                                            return;
                                                        }
                                                        v0Var.o(obj2, objO2);
                                                        return;
                                                    }
                                                } else if (!o0Var3.C()) {
                                                    objO2 = objG;
                                                    for (i12 = f0Var3.f3226k; i12 < f0Var3.f3227l; i12++) {
                                                        objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    v0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        kVar = kVar;
                                        f0Var3 = f0Var4;
                                        o0Var3 = o0Var3;
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 28:
                                    o0Var2 = o0Var3;
                                    f0Var2 = f0Var3;
                                    o0Var2.E(f0Var2.f3229n.c(obj3, R(iK0)));
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 29:
                                    o0Var2 = o0Var3;
                                    v0Var = v0Var3;
                                    obj2 = obj3;
                                    f0Var2 = f0Var3;
                                    try {
                                        try {
                                            o0Var2.g(f0Var2.f3229n.c(obj2, R(iK0)));
                                            f0Var3 = f0Var2;
                                            objG = objF;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            f0Var3 = f0Var2;
                                            objG = objF;
                                            i10 = f0Var3.f3226k;
                                            objO = objG;
                                            while (i10 < f0Var3.f3227l) {
                                                objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                                i10++;
                                                f0Var3 = this;
                                            }
                                            v0Var2 = v0Var;
                                            if (objO != null) {
                                                v0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                        o0Var3 = o0Var2;
                                        if (v0Var.q(o0Var3)) {
                                            if (objG == null) {
                                                objG = v0Var.f(obj2);
                                            }
                                            if (!v0Var.m(objG, o0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!o0Var3.C()) {
                                            objO2 = objG;
                                            while (i12 < f0Var3.f3227l) {
                                                objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            v0Var.o(obj2, objO2);
                                            return;
                                        }
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 30:
                                    f0Var2 = f0Var3;
                                    obj2 = obj3;
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    try {
                                        List listC = f0Var2.f3229n.c(obj2, R(iK0));
                                        o0Var2.p(listC);
                                        f0Var2.q(iX);
                                        obj4 = obj2;
                                        try {
                                            objG = r0.z(obj4, iW, listC, null, objG, v0Var);
                                            kVar = kVar;
                                            f0Var3 = f0Var2;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                            v0Var = v0Var;
                                            obj2 = obj4;
                                            f0Var3 = f0Var2;
                                            o0Var3 = o0Var2;
                                            if (v0Var.q(o0Var3)) {
                                                if (objG == null) {
                                                    objG = v0Var.f(obj2);
                                                }
                                                if (!v0Var.m(objG, o0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < f0Var3.f3227l) {
                                                        objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    v0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!o0Var3.C()) {
                                                objO2 = objG;
                                                while (i12 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = obj4;
                                            v0Var = v0Var;
                                            f0Var3 = f0Var2;
                                            i10 = f0Var3.f3226k;
                                            objO = objG;
                                            while (i10 < f0Var3.f3227l) {
                                                objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                                i10++;
                                                f0Var3 = this;
                                            }
                                            v0Var2 = v0Var;
                                            if (objO != null) {
                                                v0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                        break;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                        f0Var3 = f0Var2;
                                        o0Var3 = o0Var2;
                                        if (v0Var.q(o0Var3)) {
                                            if (objG == null) {
                                                objG = v0Var.f(obj2);
                                            }
                                            if (!v0Var.m(objG, o0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!o0Var3.C()) {
                                            objO2 = objG;
                                            while (i12 < f0Var3.f3227l) {
                                                objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            v0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        v0Var = v0Var;
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 31:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.e(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 32:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.n(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 33:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.b(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 34:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.f(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 35:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.F(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 36:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.A(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 37:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.m(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 38:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.k(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 39:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.o(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 40:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.I(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 41:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.r(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 42:
                                    o0Var2 = o0Var3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    o0Var2.u(f0Var2.f3229n.c(obj3, R(iK0)));
                                    objF = objG;
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 43:
                                    o0Var2 = o0Var3;
                                    obj2 = obj3;
                                    objG = objF;
                                    f0Var2 = f0Var3;
                                    try {
                                        o0Var2.g(f0Var2.f3229n.c(obj2, R(iK0)));
                                        objF = objG;
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        f0Var3 = f0Var2;
                                        o0Var3 = o0Var2;
                                        if (v0Var.q(o0Var3)) {
                                            if (objG == null) {
                                                objG = v0Var.f(obj2);
                                            }
                                            if (!v0Var.m(objG, o0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!o0Var3.C()) {
                                            objO2 = objG;
                                            while (i12 < f0Var3.f3227l) {
                                                objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            v0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        v0Var = v0Var;
                                        f0Var3 = f0Var2;
                                        i10 = f0Var3.f3226k;
                                        objO = objG;
                                        while (i10 < f0Var3.f3227l) {
                                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                            i10++;
                                            f0Var3 = this;
                                        }
                                        v0Var2 = v0Var;
                                        if (objO != null) {
                                            v0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 44:
                                    f0Var2 = f0Var3;
                                    obj4 = obj3;
                                    o0Var2 = o0Var3;
                                    try {
                                        List listC2 = f0Var2.f3229n.c(obj4, R(iK0));
                                        o0Var2.p(listC2);
                                        f0Var2.q(iX);
                                        objG = objF;
                                        try {
                                            objG = r0.z(obj4, iW, listC2, null, objG, v0Var3);
                                            kVar = kVar;
                                            f0Var3 = f0Var2;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            v0Var = v0Var;
                                            obj2 = obj4;
                                            f0Var3 = f0Var2;
                                            o0Var3 = o0Var2;
                                            if (v0Var.q(o0Var3)) {
                                                if (objG == null) {
                                                    objG = v0Var.f(obj2);
                                                }
                                                if (!v0Var.m(objG, o0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < f0Var3.f3227l) {
                                                        objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    v0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!o0Var3.C()) {
                                                objO2 = objG;
                                                while (i12 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            v0Var = v0Var;
                                            f0Var3 = f0Var2;
                                            i10 = f0Var3.f3226k;
                                            objO = objG;
                                            while (i10 < f0Var3.f3227l) {
                                                objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                                i10++;
                                                f0Var3 = this;
                                            }
                                            v0Var2 = v0Var;
                                            if (objO != null) {
                                                v0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                        objG = objF;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj2 = obj4;
                                        objG = objF;
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 45:
                                    f0Var2 = f0Var3;
                                    obj5 = obj3;
                                    o0Var2 = o0Var3;
                                    o0Var2.e(f0Var2.f3229n.c(obj5, R(iK0)));
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 46:
                                    f0Var2 = f0Var3;
                                    obj5 = obj3;
                                    o0Var2 = o0Var3;
                                    o0Var2.n(f0Var2.f3229n.c(obj5, R(iK0)));
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 47:
                                    f0Var2 = f0Var3;
                                    obj5 = obj3;
                                    o0Var2 = o0Var3;
                                    o0Var2.b(f0Var2.f3229n.c(obj5, R(iK0)));
                                    f0Var3 = f0Var2;
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 48:
                                    f0Var2 = f0Var3;
                                    obj5 = obj3;
                                    o0Var2 = o0Var3;
                                    v0Var = v0Var3;
                                    try {
                                        o0Var2.f(f0Var2.f3229n.c(obj5, R(iK0)));
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                        obj2 = obj5;
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                        o0Var3 = o0Var2;
                                        if (v0Var.q(o0Var3)) {
                                            if (objG == null) {
                                                objG = v0Var.f(obj2);
                                            }
                                            if (!v0Var.m(objG, o0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!o0Var3.C()) {
                                            objO2 = objG;
                                            while (i12 < f0Var3.f3227l) {
                                                objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            v0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj5;
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                        i10 = f0Var3.f3226k;
                                        objO = objG;
                                        while (i10 < f0Var3.f3227l) {
                                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                            i10++;
                                            f0Var3 = this;
                                        }
                                        v0Var2 = v0Var;
                                        if (objO != null) {
                                            v0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    kVar2 = kVar;
                                    break;
                                case 49:
                                    v0Var = v0Var3;
                                    try {
                                        obj2 = obj;
                                        try {
                                            f0Var3.Z(obj2, R(iK0), o0Var, f0Var3.s(iX), kVar);
                                            f0Var2 = f0Var3;
                                            obj5 = obj2;
                                            o0Var2 = o0Var;
                                            f0Var3 = f0Var2;
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                            kVar = kVar;
                                            o0Var3 = o0Var;
                                            objG = objF;
                                            if (v0Var.q(o0Var3)) {
                                                if (objG == null) {
                                                    objG = v0Var.f(obj2);
                                                }
                                                if (!v0Var.m(objG, o0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < f0Var3.f3227l) {
                                                        objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    v0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!o0Var3.C()) {
                                                objO2 = objG;
                                                while (i12 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            f0Var2 = f0Var3;
                                            f0Var3 = f0Var2;
                                            objG = objF;
                                            i10 = f0Var3.f3226k;
                                            objO = objG;
                                            while (i10 < f0Var3.f3227l) {
                                                objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                                i10++;
                                                f0Var3 = this;
                                            }
                                            v0Var2 = v0Var;
                                            if (objO != null) {
                                                v0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                        kVar2 = kVar;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        f0Var2 = f0Var3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        f0Var3 = f0Var2;
                                        objG = objF;
                                        i10 = f0Var3.f3226k;
                                        objO = objG;
                                        while (i10 < f0Var3.f3227l) {
                                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                            i10++;
                                            f0Var3 = this;
                                        }
                                        v0Var2 = v0Var;
                                        if (objO != null) {
                                            v0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    v0Var = v0Var3;
                                    try {
                                        try {
                                            f0Var3.H(obj3, iX, f0Var3.r(iX), kVar, o0Var);
                                            kVar = kVar;
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                            obj2 = obj;
                                            o0Var3 = o0Var;
                                            kVar = kVar;
                                            objG = objF;
                                            if (v0Var.q(o0Var3)) {
                                                if (objG == null) {
                                                    objG = v0Var.f(obj2);
                                                }
                                                if (!v0Var.m(objG, o0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < f0Var3.f3227l) {
                                                        objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    v0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!o0Var3.C()) {
                                                objO2 = objG;
                                                while (i12 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        }
                                        kVar2 = kVar;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        obj2 = obj;
                                    }
                                    break;
                                case 51:
                                    y0.O(obj3, R(iK0), Double.valueOf(o0Var3.readDouble()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 52:
                                    y0.O(obj3, R(iK0), Float.valueOf(o0Var3.readFloat()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 53:
                                    y0.O(obj3, R(iK0), Long.valueOf(o0Var3.G()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 54:
                                    y0.O(obj3, R(iK0), Long.valueOf(o0Var3.c()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 55:
                                    y0.O(obj3, R(iK0), Integer.valueOf(o0Var3.B()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 56:
                                    y0.O(obj3, R(iK0), Long.valueOf(o0Var3.d()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 57:
                                    y0.O(obj3, R(iK0), Integer.valueOf(o0Var3.h()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 58:
                                    y0.O(obj3, R(iK0), Boolean.valueOf(o0Var3.i()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 59:
                                    f0Var3.b0(obj3, iK0, o0Var3);
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 60:
                                    c0 c0Var3 = (c0) f0Var3.M(obj3, iW, iX);
                                    o0Var3.J(c0Var3, f0Var3.s(iX), kVar);
                                    f0Var3.i0(obj3, iW, iX, c0Var3);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 61:
                                    y0.O(obj3, R(iK0), o0Var3.z());
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 62:
                                    y0.O(obj3, R(iK0), Integer.valueOf(o0Var3.l()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 63:
                                    int iQ2 = o0Var3.q();
                                    f0Var3.q(iX);
                                    y0.O(obj3, R(iK0), Integer.valueOf(iQ2));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 64:
                                    y0.O(obj3, R(iK0), Integer.valueOf(o0Var3.D()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 65:
                                    y0.O(obj3, R(iK0), Long.valueOf(o0Var3.j()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 66:
                                    y0.O(obj3, R(iK0), Integer.valueOf(o0Var3.s()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 67:
                                    y0.O(obj3, R(iK0), Long.valueOf(o0Var3.t()));
                                    f0Var3.f0(obj3, iW, iX);
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                case 68:
                                    v0Var = v0Var3;
                                    try {
                                        c0 c0Var4 = (c0) f0Var3.M(obj3, iW, iX);
                                        o0Var3.L(c0Var4, f0Var3.s(iX), kVar);
                                        f0Var3.i0(obj3, iW, iX, c0Var4);
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                        obj2 = obj3;
                                        objG = objF;
                                        if (v0Var.q(o0Var3)) {
                                            if (objG == null) {
                                                objG = v0Var.f(obj2);
                                            }
                                            if (!v0Var.m(objG, o0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < f0Var3.f3227l) {
                                                    objO2 = f0Var3.o(obj2, f0Var3.f3225j[i11], objO2, v0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                v0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!o0Var3.C()) {
                                            objO2 = objG;
                                            while (i12 < f0Var3.f3227l) {
                                                objO2 = f0Var3.o(obj2, f0Var3.f3225j[i12], objO2, v0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            v0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj3;
                                        objG = objF;
                                        i10 = f0Var3.f3226k;
                                        objO = objG;
                                        while (i10 < f0Var3.f3227l) {
                                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                            i10++;
                                            f0Var3 = this;
                                        }
                                        v0Var2 = v0Var;
                                        if (objO != null) {
                                            v0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    kVar2 = kVar;
                                    break;
                                default:
                                    if (objF == null) {
                                        objF = v0Var3.f(obj3);
                                    }
                                    if (!v0Var3.m(objF, o0Var3, 0)) {
                                        Object objO3 = objF;
                                        for (int i13 = f0Var3.f3226k; i13 < f0Var3.f3227l; i13++) {
                                            objO3 = f0Var3.o(obj3, f0Var3.f3225j[i13], objO3, v0Var3, obj);
                                        }
                                        if (objO3 != null) {
                                            v0Var3.o(obj3, objO3);
                                            return;
                                        }
                                        return;
                                    }
                                    objG = objF;
                                    kVar2 = kVar;
                                    break;
                                    break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                            v0Var = v0Var3;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        v0Var = v0Var3;
                        obj2 = obj3;
                        objG = objF;
                        i10 = f0Var3.f3226k;
                        objO = objG;
                        while (i10 < f0Var3.f3227l) {
                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                            i10++;
                            f0Var3 = this;
                        }
                        v0Var2 = v0Var;
                        if (objO != null) {
                            v0Var2.o(obj2, objO);
                        }
                        throw th;
                    }
                } else {
                    if (iW == Integer.MAX_VALUE) {
                        int i14 = f0Var3.f3226k;
                        Object objO4 = objG;
                        while (i14 < f0Var3.f3227l) {
                            objO4 = f0Var3.o(obj, f0Var3.f3225j[i14], objO4, v0Var, obj);
                            i14++;
                            f0Var3 = f0Var3;
                        }
                        if (objO4 != null) {
                            v0Var.o(obj, objO4);
                        }
                        return;
                    }
                    f0Var = f0Var3;
                    try {
                        if (f0Var.f3221f) {
                            lVar2 = lVar;
                            objB = lVar2.b(kVar2, f0Var.f3220e, iW);
                        } else {
                            lVar2 = lVar;
                            objB = null;
                        }
                        if (objB != null) {
                            if (oVarD == null) {
                                try {
                                    oVarD = lVar.d(obj);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj;
                                    v0Var = v0Var;
                                    f0Var3 = f0Var;
                                }
                            }
                            Object obj6 = objG;
                            o oVar = oVarD;
                            try {
                                oVarD = oVar;
                                objG = lVar2.g(obj, o0Var, objB, kVar2, oVar, obj6, v0Var);
                                kVar2 = kVar2;
                                f0Var3 = f0Var;
                            } catch (Throwable th16) {
                                th = th16;
                                obj2 = obj;
                                objF = obj6;
                                v0Var4 = v0Var;
                                v0Var = v0Var4;
                                f0Var3 = f0Var;
                                objG = objF;
                                i10 = f0Var3.f3226k;
                                objO = objG;
                                while (i10 < f0Var3.f3227l) {
                                    objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                    i10++;
                                    f0Var3 = this;
                                }
                                v0Var2 = v0Var;
                                if (objO != null) {
                                    v0Var2.o(obj2, objO);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objF = objG;
                            v0Var4 = v0Var;
                            k kVar3 = kVar2;
                            try {
                                if (v0Var4.q(o0Var)) {
                                    try {
                                        if (!o0Var.C()) {
                                        }
                                        kVar2 = kVar3;
                                        f0Var3 = f0Var;
                                        objG = objF;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        v0Var = v0Var4;
                                        f0Var3 = f0Var;
                                        objG = objF;
                                        i10 = f0Var3.f3226k;
                                        objO = objG;
                                        while (i10 < f0Var3.f3227l) {
                                            objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                                            i10++;
                                            f0Var3 = this;
                                        }
                                        v0Var2 = v0Var;
                                        if (objO != null) {
                                            v0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objF == null) {
                                        objF = v0Var4.f(obj2);
                                    }
                                    if (!v0Var4.m(objF, o0Var, 0)) {
                                    }
                                    kVar2 = kVar3;
                                    f0Var3 = f0Var;
                                    objG = objF;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                f0Var3 = f0Var;
                                v0Var = v0Var4;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj3 = obj;
                        objF = objG;
                        v0Var3 = v0Var;
                        f0Var3 = f0Var;
                        v0Var = v0Var3;
                        obj2 = obj3;
                    }
                }
                objG = objF;
            } catch (Throwable th20) {
                th = th20;
                v0Var = v0Var;
                obj2 = obj;
            }
            i10 = f0Var3.f3226k;
            objO = objG;
            while (i10 < f0Var3.f3227l) {
                objO = f0Var3.o(obj2, f0Var3.f3225j[i10], objO, v0Var, obj);
                i10++;
                f0Var3 = this;
            }
            v0Var2 = v0Var;
            if (objO != null) {
                v0Var2.o(obj2, objO);
            }
            throw th;
        }
        Object objO5 = objF;
        for (int i15 = f0Var.f3226k; i15 < f0Var.f3227l; i15++) {
            objO5 = f0Var.o(obj2, f0Var.f3225j[i15], objO5, v0Var4, obj);
        }
        if (objO5 != null) {
            v0Var4.o(obj2, objO5);
        }
    }

    private final void H(Object obj, int i10, Object obj2, k kVar, o0 o0Var) {
        long jR = R(k0(i10));
        Object objZ = y0.z(obj, jR);
        if (objZ == null) {
            objZ = this.f3232q.e(obj2);
            y0.O(obj, jR, objZ);
        } else if (this.f3232q.g(objZ)) {
            Object objE = this.f3232q.e(obj2);
            this.f3232q.a(objE, objZ);
            y0.O(obj, jR, objE);
            objZ = objE;
        }
        o0Var.K(this.f3232q.d(objZ), this.f3232q.c(obj2), kVar);
    }

    private void I(Object obj, Object obj2, int i10) {
        if (w(obj2, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f3215s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            p0 p0VarS = s(i10);
            if (!w(obj, i10)) {
                if (B(object)) {
                    Object objF = p0VarS.f();
                    p0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                e0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = p0VarS.f();
                p0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            p0VarS.a(object2, object);
        }
    }

    private void J(Object obj, Object obj2, int i10) {
        int iQ = Q(i10);
        if (D(obj2, iQ, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f3215s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            p0 p0VarS = s(i10);
            if (!D(obj, iQ, i10)) {
                if (B(object)) {
                    Object objF = p0VarS.f();
                    p0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                f0(obj, iQ, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = p0VarS.f();
                p0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            p0VarS.a(object2, object);
        }
    }

    private void K(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        int iQ = Q(i10);
        switch (j0(iK0)) {
            case 0:
                if (w(obj2, i10)) {
                    y0.K(obj, jR, y0.u(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 1:
                if (w(obj2, i10)) {
                    y0.L(obj, jR, y0.v(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 2:
                if (w(obj2, i10)) {
                    y0.N(obj, jR, y0.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 3:
                if (w(obj2, i10)) {
                    y0.N(obj, jR, y0.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 4:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 5:
                if (w(obj2, i10)) {
                    y0.N(obj, jR, y0.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 6:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 7:
                if (w(obj2, i10)) {
                    y0.E(obj, jR, y0.p(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 8:
                if (w(obj2, i10)) {
                    y0.O(obj, jR, y0.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 9:
                I(obj, obj2, i10);
                break;
            case 10:
                if (w(obj2, i10)) {
                    y0.O(obj, jR, y0.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 11:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 12:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 13:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 14:
                if (w(obj2, i10)) {
                    y0.N(obj, jR, y0.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 15:
                if (w(obj2, i10)) {
                    y0.M(obj, jR, y0.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 16:
                if (w(obj2, i10)) {
                    y0.N(obj, jR, y0.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 17:
                I(obj, obj2, i10);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f3229n.a(obj, obj2, jR);
                break;
            case 50:
                r0.E(this.f3232q, obj, obj2, jR);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (D(obj2, iQ, i10)) {
                    y0.O(obj, jR, y0.z(obj2, jR));
                    f0(obj, iQ, i10);
                }
                break;
            case 60:
                J(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (D(obj2, iQ, i10)) {
                    y0.O(obj, jR, y0.z(obj2, jR));
                    f0(obj, iQ, i10);
                }
                break;
            case 68:
                J(obj, obj2, i10);
                break;
        }
    }

    private Object L(Object obj, int i10) {
        p0 p0VarS = s(i10);
        long jR = R(k0(i10));
        if (!w(obj, i10)) {
            return p0VarS.f();
        }
        Object object = f3215s.getObject(obj, jR);
        if (B(object)) {
            return object;
        }
        Object objF = p0VarS.f();
        if (object != null) {
            p0VarS.a(objF, object);
        }
        return objF;
    }

    private Object M(Object obj, int i10, int i11) {
        p0 p0VarS = s(i11);
        if (!D(obj, i10, i11)) {
            return p0VarS.f();
        }
        Object object = f3215s.getObject(obj, R(k0(i11)));
        if (B(object)) {
            return object;
        }
        Object objF = p0VarS.f();
        if (object != null) {
            p0VarS.a(objF, object);
        }
        return objF;
    }

    static f0 N(Class cls, a0 a0Var, h0 h0Var, s sVar, v0 v0Var, l lVar, x xVar) {
        if (a0Var instanceof n0) {
            return P((n0) a0Var, h0Var, sVar, v0Var, lVar, xVar);
        }
        android.support.v4.media.a.a(a0Var);
        return O(null, h0Var, sVar, v0Var, lVar, xVar);
    }

    static f0 O(t0 t0Var, h0 h0Var, s sVar, v0 v0Var, l lVar, x xVar) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static f0 P(n0 n0Var, h0 h0Var, s sVar, v0 v0Var, l lVar, x xVar) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        int i31;
        Field fieldD0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldD1;
        int i35;
        Object obj2;
        Field fieldD2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strE = n0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strE.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strE.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strE.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = f3214r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strE.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strE.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = strE.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strE.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strE.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strE.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strE.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strE.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = strE.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strE.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = strE.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strE.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strE.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strE.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strE.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strE.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i12 = iCharAt5;
            i13 = i68;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i41 = i65;
            i16 = iCharAt6;
        }
        Unsafe unsafe = f3215s;
        Object[] objArrD = n0Var.d();
        Class<?> cls = n0Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strE.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strE.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i25 = i38;
            } else {
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt11 = strE.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strE.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i37;
            } else {
                i26 = i78;
            }
            int i82 = iCharAt11 & Constants.MAX_HOST_LENGTH;
            int i83 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = strE.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strE.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i36;
                }
                int i87 = i82 - 51;
                int i88 = i84;
                if (i87 == 9 || i87 == 17) {
                    i33 = i11 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i87 == 12 && (n0Var.c().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrD[i34];
                    if (obj instanceof Field) {
                        fieldD1 = (Field) obj;
                    } else {
                        fieldD1 = d0(cls, (String) obj);
                        objArrD[i34] = fieldD1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldD1);
                    i35 = i34 + 1;
                    obj2 = objArrD[i35];
                    if (obj2 instanceof Field) {
                        fieldD2 = (Field) obj2;
                    } else {
                        fieldD2 = d0(cls, (String) obj2);
                        objArrD[i35] = fieldD2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrD[i34];
                if (obj instanceof Field) {
                    fieldD1 = (Field) obj;
                } else {
                    fieldD1 = d0(cls, (String) obj);
                    objArrD[i34] = fieldD1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldD1);
                i35 = i34 + 1;
                obj2 = objArrD[i35];
                if (obj2 instanceof Field) {
                    fieldD2 = (Field) obj2;
                } else {
                    fieldD2 = d0(cls, (String) obj2);
                    objArrD[i35] = fieldD2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldD3 = d0(cls, (String) objArrD[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldD3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (n0Var.c() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                        if ((iCharAt11 & BlockstoreClient.MAX_SIZE) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strE.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strE.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i29;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i29 = i90;
                            }
                            int i93 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i93];
                            if (obj3 instanceof Field) {
                                fieldD0 = (Field) obj3;
                            } else {
                                fieldD0 = d0(cls, (String) obj3);
                                objArrD[i93] = fieldD0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD0);
                            i30 = iCharAt13 % 32;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i94;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    } else {
                        if (i82 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i11 + 2;
                            objArr[i96] = objArrD[i89];
                            if ((iCharAt11 & 2048) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrD[i97];
                                i27 = iCharAt10;
                                i71 = i95;
                            } else {
                                i28 = i97;
                                i71 = i95;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                        if ((iCharAt11 & BlockstoreClient.MAX_SIZE) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        int i98 = iObjectFieldOffset2;
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i98;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                    if ((iCharAt11 & BlockstoreClient.MAX_SIZE) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    int i99 = iObjectFieldOffset2;
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    iObjectFieldOffset3 = i99;
                    i31 = iObjectFieldOffset;
                    i11 = i28;
                    i41 = i29;
                }
                i28 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                if ((iCharAt11 & BlockstoreClient.MAX_SIZE) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                int i910 = iObjectFieldOffset2;
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                iObjectFieldOffset3 = i910;
                i31 = iObjectFieldOffset;
                i11 = i28;
                i41 = i29;
            }
            int i100 = i73 + 1;
            iArr4[i73] = i27;
            int i101 = i73 + 2;
            int i102 = iObjectFieldOffset3;
            iArr4[i100] = ((iCharAt11 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 536870912 : 0) | ((iCharAt11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? RecyclerView.UNDEFINED_DURATION : 0) | (i82 << 20) | i31;
            i73 += 3;
            iArr4[i101] = (i30 << 20) | i102;
            length = i83;
            iArr3 = iArr4;
            strE = strE;
            c10 = 55296;
        }
        return new f0(iArr3, objArr, i12, i16, n0Var.b(), n0Var.c(), false, iArr, i15, i69, h0Var, sVar, v0Var, lVar, xVar);
    }

    private int Q(int i10) {
        return this.f3216a[i10];
    }

    private static long R(int i10) {
        return i10 & 1048575;
    }

    private static boolean S(Object obj, long j10) {
        return ((Boolean) y0.z(obj, j10)).booleanValue();
    }

    private static double T(Object obj, long j10) {
        return ((Double) y0.z(obj, j10)).doubleValue();
    }

    private static float U(Object obj, long j10) {
        return ((Float) y0.z(obj, j10)).floatValue();
    }

    private static int V(Object obj, long j10) {
        return ((Integer) y0.z(obj, j10)).intValue();
    }

    private static long W(Object obj, long j10) {
        return ((Long) y0.z(obj, j10)).longValue();
    }

    private int X(int i10) {
        if (i10 < this.f3218c || i10 > this.f3219d) {
            return -1;
        }
        return g0(i10, 0);
    }

    private int Y(int i10) {
        return this.f3216a[i10 + 2];
    }

    private void Z(Object obj, long j10, o0 o0Var, p0 p0Var, k kVar) {
        o0Var.M(this.f3229n.c(obj, j10), p0Var, kVar);
    }

    private void a0(Object obj, int i10, o0 o0Var, p0 p0Var, k kVar) {
        o0Var.N(this.f3229n.c(obj, R(i10)), p0Var, kVar);
    }

    private void b0(Object obj, int i10, o0 o0Var) {
        if (v(i10)) {
            y0.O(obj, R(i10), o0Var.H());
        } else if (this.f3222g) {
            y0.O(obj, R(i10), o0Var.v());
        } else {
            y0.O(obj, R(i10), o0Var.z());
        }
    }

    private void c0(Object obj, int i10, o0 o0Var) {
        if (v(i10)) {
            o0Var.y(this.f3229n.c(obj, R(i10)));
        } else {
            o0Var.x(this.f3229n.c(obj, R(i10)));
        }
    }

    private static Field d0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(Object obj, int i10) {
        int iY = Y(i10);
        long j10 = 1048575 & iY;
        if (j10 == 1048575) {
            return;
        }
        y0.M(obj, j10, (1 << (iY >>> 20)) | y0.w(obj, j10));
    }

    private void f0(Object obj, int i10, int i11) {
        y0.M(obj, Y(i11) & 1048575, i10);
    }

    private int g0(int i10, int i11) {
        int length = (this.f3216a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iQ = Q(i13);
            if (i10 == iQ) {
                return i13;
            }
            if (i10 < iQ) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private void h0(Object obj, int i10, Object obj2) {
        f3215s.putObject(obj, R(k0(i10)), obj2);
        e0(obj, i10);
    }

    private void i0(Object obj, int i10, int i11, Object obj2) {
        f3215s.putObject(obj, R(k0(i11)), obj2);
        f0(obj, i10, i11);
    }

    private boolean j(Object obj, Object obj2, int i10) {
        return w(obj, i10) == w(obj2, i10);
    }

    private static int j0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private static boolean k(Object obj, long j10) {
        return y0.p(obj, j10);
    }

    private int k0(int i10) {
        return this.f3216a[i10 + 1];
    }

    private static void l(Object obj) {
        if (B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void l0(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        f0 f0Var = this;
        if (f0Var.f3221f) {
            o oVarC = f0Var.f3231p.c(obj);
            if (oVarC.j()) {
                entry = null;
                it = null;
            } else {
                Iterator itN = oVarC.n();
                entry = (Map.Entry) itN.next();
                it = itN;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = f0Var.f3216a.length;
        Unsafe unsafe = f3215s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iK0 = f0Var.k0(i14);
            int iQ = f0Var.Q(i14);
            int iJ0 = j0(iK0);
            if (iJ0 <= 17) {
                int i16 = f0Var.f3216a[i14 + 2];
                z10 = true;
                int i17 = i16 & 1048575;
                if (i17 != i13) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && f0Var.f3231p.a(entry) <= iQ) {
                f0Var.f3231p.j(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jR = R(iK0);
            switch (iJ0) {
                case 0:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.e(iQ, m(obj, jR));
                    }
                    break;
                case 1:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.A(iQ, p(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 2:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.n(iQ, unsafe.getLong(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 3:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.l(iQ, unsafe.getLong(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 4:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.r(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 5:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.h(iQ, unsafe.getLong(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 6:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.d(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 7:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.o(iQ, k(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 8:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        f0Var.o0(iQ, unsafe.getObject(obj, jR), writer);
                    }
                    break;
                case 9:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.M(iQ, unsafe.getObject(obj, jR), f0Var.s(i14));
                    }
                    break;
                case 10:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.L(iQ, (ByteString) unsafe.getObject(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 11:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.b(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 12:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.D(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 13:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.p(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 14:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.u(iQ, unsafe.getLong(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 15:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.H(iQ, unsafe.getInt(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 16:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.z(iQ, unsafe.getLong(obj, jR));
                    }
                    f0Var = this;
                    break;
                case 17:
                    if (f0Var.x(obj, i14, i10, i11, i12)) {
                        writer.O(iQ, unsafe.getObject(obj, jR), f0Var.s(i14));
                    }
                    break;
                case 18:
                    r0.N(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 19:
                    r0.R(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 20:
                    r0.U(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 21:
                    r0.c0(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 22:
                    r0.T(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 23:
                    r0.Q(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 24:
                    r0.P(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 25:
                    r0.L(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 26:
                    r0.a0(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer);
                    break;
                case 27:
                    r0.V(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, f0Var.s(i14));
                    break;
                case 28:
                    r0.M(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer);
                    break;
                case 29:
                    z11 = false;
                    r0.b0(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 30:
                    z11 = false;
                    r0.O(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 31:
                    z11 = false;
                    r0.W(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 32:
                    z11 = false;
                    r0.X(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 33:
                    z11 = false;
                    r0.Y(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 34:
                    z11 = false;
                    r0.Z(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, false);
                    break;
                case 35:
                    r0.N(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 36:
                    r0.R(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 37:
                    r0.U(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 38:
                    r0.c0(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 39:
                    r0.T(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 40:
                    r0.Q(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 41:
                    r0.P(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 42:
                    r0.L(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 43:
                    r0.b0(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 44:
                    r0.O(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 45:
                    r0.W(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 46:
                    r0.X(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 47:
                    r0.Y(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 48:
                    r0.Z(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, z10);
                    break;
                case 49:
                    r0.S(f0Var.Q(i14), (List) unsafe.getObject(obj, jR), writer, f0Var.s(i14));
                    break;
                case 50:
                    f0Var.n0(writer, iQ, unsafe.getObject(obj, jR), i14);
                    break;
                case 51:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.e(iQ, T(obj, jR));
                    }
                    break;
                case 52:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.A(iQ, U(obj, jR));
                    }
                    break;
                case 53:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.n(iQ, W(obj, jR));
                    }
                    break;
                case 54:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.l(iQ, W(obj, jR));
                    }
                    break;
                case 55:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.r(iQ, V(obj, jR));
                    }
                    break;
                case 56:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.h(iQ, W(obj, jR));
                    }
                    break;
                case 57:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.d(iQ, V(obj, jR));
                    }
                    break;
                case 58:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.o(iQ, S(obj, jR));
                    }
                    break;
                case 59:
                    if (f0Var.D(obj, iQ, i14)) {
                        f0Var.o0(iQ, unsafe.getObject(obj, jR), writer);
                    }
                    break;
                case 60:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.M(iQ, unsafe.getObject(obj, jR), f0Var.s(i14));
                    }
                    break;
                case 61:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.L(iQ, (ByteString) unsafe.getObject(obj, jR));
                    }
                    break;
                case 62:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.b(iQ, V(obj, jR));
                    }
                    break;
                case 63:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.D(iQ, V(obj, jR));
                    }
                    break;
                case 64:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.p(iQ, V(obj, jR));
                    }
                    break;
                case 65:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.u(iQ, W(obj, jR));
                    }
                    break;
                case 66:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.H(iQ, V(obj, jR));
                    }
                    break;
                case 67:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.z(iQ, W(obj, jR));
                    }
                    break;
                case 68:
                    if (f0Var.D(obj, iQ, i14)) {
                        writer.O(iQ, unsafe.getObject(obj, jR), f0Var.s(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            f0Var.f3231p.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        f0Var.p0(f0Var.f3230o, obj, writer);
    }

    private static double m(Object obj, long j10) {
        return y0.u(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void m0(Object obj, Writer writer) {
        Iterator itE;
        Map.Entry entry;
        p0(this.f3230o, obj, writer);
        if (this.f3221f) {
            o oVarC = this.f3231p.c(obj);
            if (oVarC.j()) {
                itE = null;
                entry = null;
            } else {
                itE = oVarC.e();
                entry = (Map.Entry) itE.next();
            }
        } else {
            itE = null;
            entry = null;
        }
        for (int length = this.f3216a.length - 3; length >= 0; length -= 3) {
            int iK0 = k0(length);
            int iQ = Q(length);
            while (entry != null && this.f3231p.a(entry) > iQ) {
                this.f3231p.j(writer, entry);
                entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
            }
            switch (j0(iK0)) {
                case 0:
                    if (w(obj, length)) {
                        writer.e(iQ, m(obj, R(iK0)));
                    }
                    break;
                case 1:
                    if (w(obj, length)) {
                        writer.A(iQ, p(obj, R(iK0)));
                    }
                    break;
                case 2:
                    if (w(obj, length)) {
                        writer.n(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 3:
                    if (w(obj, length)) {
                        writer.l(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 4:
                    if (w(obj, length)) {
                        writer.r(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 5:
                    if (w(obj, length)) {
                        writer.h(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 6:
                    if (w(obj, length)) {
                        writer.d(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 7:
                    if (w(obj, length)) {
                        writer.o(iQ, k(obj, R(iK0)));
                    }
                    break;
                case 8:
                    if (w(obj, length)) {
                        o0(iQ, y0.z(obj, R(iK0)), writer);
                    }
                    break;
                case 9:
                    if (w(obj, length)) {
                        writer.M(iQ, y0.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 10:
                    if (w(obj, length)) {
                        writer.L(iQ, (ByteString) y0.z(obj, R(iK0)));
                    }
                    break;
                case 11:
                    if (w(obj, length)) {
                        writer.b(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 12:
                    if (w(obj, length)) {
                        writer.D(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 13:
                    if (w(obj, length)) {
                        writer.p(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 14:
                    if (w(obj, length)) {
                        writer.u(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 15:
                    if (w(obj, length)) {
                        writer.H(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 16:
                    if (w(obj, length)) {
                        writer.z(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 17:
                    if (w(obj, length)) {
                        writer.O(iQ, y0.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 18:
                    r0.N(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 19:
                    r0.R(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 20:
                    r0.U(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 21:
                    r0.c0(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 22:
                    r0.T(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 23:
                    r0.Q(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 24:
                    r0.P(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 25:
                    r0.L(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 26:
                    r0.a0(Q(length), (List) y0.z(obj, R(iK0)), writer);
                    break;
                case 27:
                    r0.V(Q(length), (List) y0.z(obj, R(iK0)), writer, s(length));
                    break;
                case 28:
                    r0.M(Q(length), (List) y0.z(obj, R(iK0)), writer);
                    break;
                case 29:
                    r0.b0(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 30:
                    r0.O(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 31:
                    r0.W(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 32:
                    r0.X(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 33:
                    r0.Y(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 34:
                    r0.Z(Q(length), (List) y0.z(obj, R(iK0)), writer, false);
                    break;
                case 35:
                    r0.N(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 36:
                    r0.R(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 37:
                    r0.U(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 38:
                    r0.c0(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 39:
                    r0.T(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 40:
                    r0.Q(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 41:
                    r0.P(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 42:
                    r0.L(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 43:
                    r0.b0(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 44:
                    r0.O(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 45:
                    r0.W(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 46:
                    r0.X(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 47:
                    r0.Y(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 48:
                    r0.Z(Q(length), (List) y0.z(obj, R(iK0)), writer, true);
                    break;
                case 49:
                    r0.S(Q(length), (List) y0.z(obj, R(iK0)), writer, s(length));
                    break;
                case 50:
                    n0(writer, iQ, y0.z(obj, R(iK0)), length);
                    break;
                case 51:
                    if (D(obj, iQ, length)) {
                        writer.e(iQ, T(obj, R(iK0)));
                    }
                    break;
                case 52:
                    if (D(obj, iQ, length)) {
                        writer.A(iQ, U(obj, R(iK0)));
                    }
                    break;
                case 53:
                    if (D(obj, iQ, length)) {
                        writer.n(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 54:
                    if (D(obj, iQ, length)) {
                        writer.l(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 55:
                    if (D(obj, iQ, length)) {
                        writer.r(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 56:
                    if (D(obj, iQ, length)) {
                        writer.h(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 57:
                    if (D(obj, iQ, length)) {
                        writer.d(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 58:
                    if (D(obj, iQ, length)) {
                        writer.o(iQ, S(obj, R(iK0)));
                    }
                    break;
                case 59:
                    if (D(obj, iQ, length)) {
                        o0(iQ, y0.z(obj, R(iK0)), writer);
                    }
                    break;
                case 60:
                    if (D(obj, iQ, length)) {
                        writer.M(iQ, y0.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 61:
                    if (D(obj, iQ, length)) {
                        writer.L(iQ, (ByteString) y0.z(obj, R(iK0)));
                    }
                    break;
                case 62:
                    if (D(obj, iQ, length)) {
                        writer.b(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 63:
                    if (D(obj, iQ, length)) {
                        writer.D(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 64:
                    if (D(obj, iQ, length)) {
                        writer.p(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 65:
                    if (D(obj, iQ, length)) {
                        writer.u(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 66:
                    if (D(obj, iQ, length)) {
                        writer.H(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 67:
                    if (D(obj, iQ, length)) {
                        writer.z(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 68:
                    if (D(obj, iQ, length)) {
                        writer.O(iQ, y0.z(obj, R(iK0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f3231p.j(writer, entry);
            entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
        }
    }

    private boolean n(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return j(obj, obj2, i10) && Double.doubleToLongBits(y0.u(obj, jR)) == Double.doubleToLongBits(y0.u(obj2, jR));
            case 1:
                return j(obj, obj2, i10) && Float.floatToIntBits(y0.v(obj, jR)) == Float.floatToIntBits(y0.v(obj2, jR));
            case 2:
                return j(obj, obj2, i10) && y0.x(obj, jR) == y0.x(obj2, jR);
            case 3:
                return j(obj, obj2, i10) && y0.x(obj, jR) == y0.x(obj2, jR);
            case 4:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 5:
                return j(obj, obj2, i10) && y0.x(obj, jR) == y0.x(obj2, jR);
            case 6:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 7:
                return j(obj, obj2, i10) && y0.p(obj, jR) == y0.p(obj2, jR);
            case 8:
                return j(obj, obj2, i10) && r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 9:
                return j(obj, obj2, i10) && r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 10:
                return j(obj, obj2, i10) && r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 11:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 12:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 13:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 14:
                return j(obj, obj2, i10) && y0.x(obj, jR) == y0.x(obj2, jR);
            case 15:
                return j(obj, obj2, i10) && y0.w(obj, jR) == y0.w(obj2, jR);
            case 16:
                return j(obj, obj2, i10) && y0.x(obj, jR) == y0.x(obj2, jR);
            case 17:
                return j(obj, obj2, i10) && r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 50:
                return r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return C(obj, obj2, i10) && r0.H(y0.z(obj, jR), y0.z(obj2, jR));
            default:
                return true;
        }
    }

    private void n0(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            writer.N(i10, this.f3232q.c(r(i11)), this.f3232q.h(obj));
        }
    }

    private Object o(Object obj, int i10, Object obj2, v0 v0Var, Object obj3) {
        Q(i10);
        if (y0.z(obj, R(k0(i10))) == null) {
            return obj2;
        }
        q(i10);
        return obj2;
    }

    private void o0(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.k(i10, (String) obj);
        } else {
            writer.L(i10, (ByteString) obj);
        }
    }

    private static float p(Object obj, long j10) {
        return y0.v(obj, j10);
    }

    private void p0(v0 v0Var, Object obj, Writer writer) {
        v0Var.t(v0Var.g(obj), writer);
    }

    private q.a q(int i10) {
        android.support.v4.media.a.a(this.f3217b[((i10 / 3) * 2) + 1]);
        return null;
    }

    private Object r(int i10) {
        return this.f3217b[(i10 / 3) * 2];
    }

    private p0 s(int i10) {
        int i11 = (i10 / 3) * 2;
        p0 p0Var = (p0) this.f3217b[i11];
        if (p0Var != null) {
            return p0Var;
        }
        p0 p0VarC = l0.a().c((Class) this.f3217b[i11 + 1]);
        this.f3217b[i11] = p0VarC;
        return p0VarC;
    }

    private int t(v0 v0Var, Object obj) {
        return v0Var.h(v0Var.g(obj));
    }

    private static int u(Object obj, long j10) {
        return y0.w(obj, j10);
    }

    private static boolean v(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean w(Object obj, int i10) {
        boolean zEquals;
        int iY = Y(i10);
        long j10 = 1048575 & iY;
        if (j10 != 1048575) {
            return (y0.w(obj, j10) & (1 << (iY >>> 20))) != 0;
        }
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return Double.doubleToRawLongBits(y0.u(obj, jR)) != 0;
            case 1:
                return Float.floatToRawIntBits(y0.v(obj, jR)) != 0;
            case 2:
                return y0.x(obj, jR) != 0;
            case 3:
                return y0.x(obj, jR) != 0;
            case 4:
                return y0.w(obj, jR) != 0;
            case 5:
                return y0.x(obj, jR) != 0;
            case 6:
                return y0.w(obj, jR) != 0;
            case 7:
                return y0.p(obj, jR);
            case 8:
                Object objZ = y0.z(obj, jR);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                } else {
                    if (!(objZ instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.f3071a.equals(objZ);
                }
                break;
            case 9:
                return y0.z(obj, jR) != null;
            case 10:
                zEquals = ByteString.f3071a.equals(y0.z(obj, jR));
                break;
            case 11:
                return y0.w(obj, jR) != 0;
            case 12:
                return y0.w(obj, jR) != 0;
            case 13:
                return y0.w(obj, jR) != 0;
            case 14:
                return y0.x(obj, jR) != 0;
            case 15:
                return y0.w(obj, jR) != 0;
            case 16:
                return y0.x(obj, jR) != 0;
            case 17:
                return y0.z(obj, jR) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean x(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return w(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean y(Object obj, int i10, p0 p0Var) {
        return p0Var.c(y0.z(obj, R(i10)));
    }

    private boolean z(Object obj, int i10, int i11) {
        List list = (List) y0.z(obj, R(i10));
        if (list.isEmpty()) {
            return true;
        }
        p0 p0VarS = s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!p0VarS.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f3216a.length; i10 += 3) {
            K(obj, obj2, i10);
        }
        r0.F(this.f3230o, obj, obj2);
        if (this.f3221f) {
            r0.D(this.f3231p, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.p0
    public void b(Object obj) {
        if (B(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.i();
                generatedMessageLite.h();
                generatedMessageLite.A();
            }
            int length = this.f3216a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iK0 = k0(i10);
                long jR = R(iK0);
                int iJ0 = j0(iK0);
                if (iJ0 != 9) {
                    if (iJ0 != 60 && iJ0 != 68) {
                        switch (iJ0) {
                            case 17:
                                if (w(obj, i10)) {
                                    s(i10).b(f3215s.getObject(obj, jR));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f3229n.b(obj, jR);
                                break;
                            case 50:
                                Unsafe unsafe = f3215s;
                                Object object = unsafe.getObject(obj, jR);
                                if (object != null) {
                                    unsafe.putObject(obj, jR, this.f3232q.b(object));
                                }
                                break;
                        }
                    } else if (D(obj, Q(i10), i10)) {
                        s(i10).b(f3215s.getObject(obj, jR));
                    }
                } else if (w(obj, i10)) {
                    s(i10).b(f3215s.getObject(obj, jR));
                }
            }
            this.f3230o.j(obj);
            if (this.f3221f) {
                this.f3231p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f3226k) {
            int i15 = this.f3225j[i13];
            int iQ = Q(i15);
            int iK0 = k0(i15);
            int i16 = this.f3216a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f3215s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            Object obj2 = obj;
            if (E(iK0) && !x(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iJ0 = j0(iK0);
            if (iJ0 == 9 || iJ0 == 17) {
                if (x(obj2, i15, i10, i11, i18) && !y(obj2, iK0, s(i15))) {
                    return false;
                }
            } else if (iJ0 == 27) {
                if (!z(obj2, iK0, i15)) {
                    return false;
                }
            } else if (iJ0 == 60 || iJ0 == 68) {
                if (D(obj2, iQ, i15) && !y(obj2, iK0, s(i15))) {
                    return false;
                }
            } else if (iJ0 != 49) {
                if (iJ0 == 50 && !A(obj2, iK0, i15)) {
                    return false;
                }
            } else if (!z(obj2, iK0, i15)) {
                return false;
            }
            i13++;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        return !this.f3221f || this.f3231p.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public boolean d(Object obj, Object obj2) {
        int length = this.f3216a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f3230o.g(obj).equals(this.f3230o.g(obj2))) {
            return false;
        }
        if (this.f3221f) {
            return this.f3231p.c(obj).equals(this.f3231p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
      0x0552: PHI (r0v2 androidx.datastore.preferences.protobuf.f0) = 
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v24 androidx.datastore.preferences.protobuf.f0)
      (r0v30 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
      (r0v1 androidx.datastore.preferences.protobuf.f0)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x0552: PHI (r1v4 java.lang.Object) = 
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v5 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.p0
    public int e(Object obj) {
        int i10;
        int iH;
        int iP;
        int iW;
        int i11;
        int iO;
        int iQ;
        f0 f0Var = this;
        Object obj2 = obj;
        Unsafe unsafe = f3215s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        while (i13 < f0Var.f3216a.length) {
            int iK0 = f0Var.k0(i13);
            int iJ0 = j0(iK0);
            int iQ2 = f0Var.Q(i13);
            int i17 = f0Var.f3216a[i13 + 2];
            int i18 = i17 & i12;
            if (iJ0 <= 17) {
                if (i18 != i16) {
                    i14 = i18 == i12 ? 0 : unsafe.getInt(obj2, i18);
                    i16 = i18;
                }
                i10 = 1 << (i17 >>> 20);
            } else {
                i10 = 0;
            }
            int i19 = i15;
            long jR = R(iK0);
            if (iJ0 < FieldType.N.a() || iJ0 > FieldType.f3087a0.a()) {
                i18 = 0;
            }
            switch (iJ0) {
                case 0:
                    if (!f0Var.x(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.h(iQ2, 0.0d);
                        i15 = i19 + iH;
                    }
                    break;
                case 1:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.p(iQ2, 0.0f);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 2:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.w(iQ2, unsafe.getLong(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 3:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.R(iQ2, unsafe.getLong(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 4:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.u(iQ2, unsafe.getInt(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 5:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.n(iQ2, 0L);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 6:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.l(iQ2, 0);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 7:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.c(iQ2, true);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 8:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        Object object = unsafe.getObject(obj2, jR);
                        iW = object instanceof ByteString ? CodedOutputStream.f(iQ2, (ByteString) object) : CodedOutputStream.M(iQ2, (String) object);
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 9:
                    if (!f0Var.x(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iH = r0.o(iQ2, unsafe.getObject(obj2, jR), f0Var.s(i13));
                        i15 = i19 + iH;
                    }
                    break;
                case 10:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.f(iQ2, (ByteString) unsafe.getObject(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 11:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.P(iQ2, unsafe.getInt(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 12:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.j(iQ2, unsafe.getInt(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 13:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.E(iQ2, 0);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 14:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iP = CodedOutputStream.G(iQ2, 0L);
                        i15 = i19 + iP;
                        f0Var = this;
                        obj2 = obj;
                    }
                    f0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 15:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.I(iQ2, unsafe.getInt(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 16:
                    if (f0Var.x(obj2, i13, i16, i14, i10)) {
                        iW = CodedOutputStream.K(iQ2, unsafe.getLong(obj2, jR));
                        i15 = i19 + iW;
                        f0Var = this;
                    }
                    f0Var = this;
                    i15 = i19;
                    break;
                case 17:
                    if (!f0Var.x(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.r(iQ2, (c0) unsafe.getObject(obj2, jR), f0Var.s(i13));
                        i15 = i19 + iH;
                    }
                    break;
                case 18:
                    iH = r0.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 19:
                    iH = r0.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 20:
                    iH = r0.m(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 21:
                    iH = r0.x(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 22:
                    iH = r0.k(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 23:
                    iH = r0.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 24:
                    iH = r0.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 25:
                    iH = r0.a(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 26:
                    iH = r0.u(iQ2, (List) unsafe.getObject(obj2, jR));
                    i15 = i19 + iH;
                    break;
                case 27:
                    iH = r0.p(iQ2, (List) unsafe.getObject(obj2, jR), f0Var.s(i13));
                    i15 = i19 + iH;
                    break;
                case 28:
                    iH = r0.c(iQ2, (List) unsafe.getObject(obj2, jR));
                    i15 = i19 + iH;
                    break;
                case 29:
                    iH = r0.v(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 30:
                    iH = r0.d(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 31:
                    iH = r0.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 32:
                    iH = r0.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 33:
                    iH = r0.q(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 34:
                    iH = r0.s(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i15 = i19 + iH;
                    break;
                case 35:
                    i11 = r0.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 36:
                    i11 = r0.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 37:
                    i11 = r0.n((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 38:
                    i11 = r0.y((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 39:
                    i11 = r0.l((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 40:
                    i11 = r0.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 41:
                    i11 = r0.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 42:
                    i11 = r0.b((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 43:
                    i11 = r0.w((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 44:
                    i11 = r0.e((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 45:
                    i11 = r0.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 46:
                    i11 = r0.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 47:
                    i11 = r0.r((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 48:
                    i11 = r0.t((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (f0Var.f3224i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i11);
                        i15 = i19 + iO + iQ + i11;
                    }
                    break;
                case 49:
                    iH = r0.j(iQ2, (List) unsafe.getObject(obj2, jR), f0Var.s(i13));
                    i15 = i19 + iH;
                    break;
                case 50:
                    iH = f0Var.f3232q.f(iQ2, unsafe.getObject(obj2, jR), f0Var.r(i13));
                    i15 = i19 + iH;
                    break;
                case 51:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.h(iQ2, 0.0d);
                        i15 = i19 + iH;
                    }
                    break;
                case 52:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.p(iQ2, 0.0f);
                        i15 = i19 + iH;
                    }
                    break;
                case 53:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.w(iQ2, W(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 54:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.R(iQ2, W(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 55:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.u(iQ2, V(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 56:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.n(iQ2, 0L);
                        i15 = i19 + iH;
                    }
                    break;
                case 57:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.l(iQ2, 0);
                        i15 = i19 + iH;
                    }
                    break;
                case 58:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.c(iQ2, true);
                        i15 = i19 + iH;
                    }
                    break;
                case 59:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jR);
                        iH = object2 instanceof ByteString ? CodedOutputStream.f(iQ2, (ByteString) object2) : CodedOutputStream.M(iQ2, (String) object2);
                        i15 = i19 + iH;
                    }
                    break;
                case 60:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = r0.o(iQ2, unsafe.getObject(obj2, jR), f0Var.s(i13));
                        i15 = i19 + iH;
                    }
                    break;
                case 61:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.f(iQ2, (ByteString) unsafe.getObject(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 62:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.P(iQ2, V(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 63:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.j(iQ2, V(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 64:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.E(iQ2, 0);
                        i15 = i19 + iH;
                    }
                    break;
                case 65:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.G(iQ2, 0L);
                        i15 = i19 + iH;
                    }
                    break;
                case 66:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.I(iQ2, V(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 67:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.K(iQ2, W(obj2, jR));
                        i15 = i19 + iH;
                    }
                    break;
                case 68:
                    if (!f0Var.D(obj2, iQ2, i13)) {
                        i15 = i19;
                    } else {
                        iH = CodedOutputStream.r(iQ2, (c0) unsafe.getObject(obj2, jR), f0Var.s(i13));
                        i15 = i19 + iH;
                    }
                    break;
                default:
                    i15 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iT = i15 + f0Var.t(f0Var.f3230o, obj2);
        return f0Var.f3221f ? iT + f0Var.f3231p.c(obj2).h() : iT;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public Object f() {
        return this.f3228m.a(this.f3220e);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f3216a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iK0 = k0(i12);
            int iQ = Q(i12);
            long jR = R(iK0);
            int iHashCode = 37;
            switch (j0(iK0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = q.f(Double.doubleToLongBits(y0.u(obj, jR)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(y0.v(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = q.f(y0.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = q.f(y0.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = q.f(y0.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = q.c(y0.p(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) y0.z(obj, jR)).hashCode();
                    i11 = i10 + iF;
                    break;
                case 9:
                    Object objZ = y0.z(obj, jR);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iF = y0.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = q.f(y0.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = y0.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = q.f(y0.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objZ2 = y0.z(obj, jR);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iF = y0.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = y0.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(Double.doubleToLongBits(T(obj, jR)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(U(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.c(S(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) y0.z(obj, jR)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = y0.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = y0.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = q.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = y0.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f3230o.g(obj).hashCode();
        return this.f3221f ? (iHashCode2 * 53) + this.f3231p.c(obj).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void h(Object obj, o0 o0Var, k kVar) throws Throwable {
        kVar.getClass();
        l(obj);
        G(this.f3230o, this.f3231p, obj, o0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void i(Object obj, Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            m0(obj, writer);
        } else {
            l0(obj, writer);
        }
    }
}
