package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: loaded from: classes2.dex */
final class k0 implements v0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f11769r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f11770s = e1.D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f11771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f11772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h0 f11775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f11778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f11779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f11780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f11781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m0 f11783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y f11784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a1 f11785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o f11786p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c0 f11787q;

    private k0(int[] iArr, Object[] objArr, int i10, int i11, h0 h0Var, boolean z10, boolean z11, int[] iArr2, int i12, int i13, m0 m0Var, y yVar, a1 a1Var, o oVar, c0 c0Var) {
        this.f11771a = iArr;
        this.f11772b = objArr;
        this.f11773c = i10;
        this.f11774d = i11;
        this.f11777g = h0Var instanceof GeneratedMessageLite;
        this.f11778h = z10;
        this.f11776f = oVar != null && oVar.e(h0Var);
        this.f11779i = z11;
        this.f11780j = iArr2;
        this.f11781k = i12;
        this.f11782l = i13;
        this.f11783m = m0Var;
        this.f11784n = yVar;
        this.f11785o = a1Var;
        this.f11786p = oVar;
        this.f11775e = h0Var;
        this.f11787q = c0Var;
    }

    private static boolean A(int i10) {
        return (i10 & 536870912) != 0;
    }

    private void A0(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            this.f11787q.c(t(i11));
            writer.K(i10, null, this.f11787q.h(obj));
        }
    }

    private boolean B(Object obj, int i10) {
        boolean zEquals;
        int iK0 = k0(i10);
        long j10 = 1048575 & iK0;
        if (j10 != 1048575) {
            return (e1.z(obj, j10) & (1 << (iK0 >>> 20))) != 0;
        }
        int iW0 = w0(i10);
        long jX = X(iW0);
        switch (v0(iW0)) {
            case 0:
                return Double.doubleToRawLongBits(e1.x(obj, jX)) != 0;
            case 1:
                return Float.floatToRawIntBits(e1.y(obj, jX)) != 0;
            case 2:
                return e1.A(obj, jX) != 0;
            case 3:
                return e1.A(obj, jX) != 0;
            case 4:
                return e1.z(obj, jX) != 0;
            case 5:
                return e1.A(obj, jX) != 0;
            case 6:
                return e1.z(obj, jX) != 0;
            case 7:
                return e1.r(obj, jX);
            case 8:
                Object objC = e1.C(obj, jX);
                if (objC instanceof String) {
                    zEquals = ((String) objC).isEmpty();
                } else {
                    if (!(objC instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.f11575a.equals(objC);
                }
                break;
            case 9:
                return e1.C(obj, jX) != null;
            case 10:
                zEquals = ByteString.f11575a.equals(e1.C(obj, jX));
                break;
            case 11:
                return e1.z(obj, jX) != 0;
            case 12:
                return e1.z(obj, jX) != 0;
            case 13:
                return e1.z(obj, jX) != 0;
            case 14:
                return e1.A(obj, jX) != 0;
            case 15:
                return e1.z(obj, jX) != 0;
            case 16:
                return e1.A(obj, jX) != 0;
            case 17:
                return e1.C(obj, jX) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private void B0(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.k(i10, (String) obj);
        } else {
            writer.O(i10, (ByteString) obj);
        }
    }

    private boolean C(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return B(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private void C0(a1 a1Var, Object obj, Writer writer) {
        a1Var.t(a1Var.g(obj), writer);
    }

    private static boolean D(Object obj, int i10, v0 v0Var) {
        return v0Var.c(e1.C(obj, X(i10)));
    }

    private boolean E(Object obj, int i10, int i11) {
        List list = (List) e1.C(obj, X(i10));
        if (list.isEmpty()) {
            return true;
        }
        v0 v0VarU = u(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!v0VarU.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    private boolean F(Object obj, int i10, int i11) {
        if (this.f11787q.h(e1.C(obj, X(i10))).isEmpty()) {
            return true;
        }
        this.f11787q.c(t(i11));
        throw null;
    }

    private static boolean G(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).z();
        }
        return true;
    }

    private boolean H(Object obj, Object obj2, int i10) {
        long jK0 = k0(i10) & 1048575;
        return e1.z(obj, jK0) == e1.z(obj2, jK0);
    }

    private boolean I(Object obj, int i10, int i11) {
        return e1.z(obj, (long) (k0(i11) & 1048575)) == i10;
    }

    private static boolean J(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List K(Object obj, long j10) {
        return (List) e1.C(obj, j10);
    }

    private static long L(Object obj, long j10) {
        return e1.A(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:242:0x06f9 A[Catch: all -> 0x071d, TRY_LEAVE, TryCatch #38 {all -> 0x071d, blocks: (B:240:0x06f3, B:242:0x06f9), top: B:311:0x06f3 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0706 A[LOOP:2: B:245:0x0702->B:247:0x0706, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0720  */
    /* JADX WARN: Code duplicated, block: B:263:0x0738 A[LOOP:3: B:261:0x0734->B:263:0x0738, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:273:0x075d A[LOOP:4: B:271:0x0759->B:273:0x075d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:275:0x0771  */
    /* JADX WARN: Code duplicated, block: B:282:0x0723 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0731 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x06ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    private void M(a1 a1Var, o oVar, Object obj, u0 u0Var, n nVar) throws Throwable {
        a1 a1Var2;
        Object obj2;
        int i10;
        Object objQ;
        k0 k0Var;
        o oVar2;
        Object objB;
        Object obj3;
        n nVar2;
        a1 a1Var3;
        int i11;
        Object objQ2;
        int i12;
        k0 k0Var2;
        u0 u0Var2;
        Object obj4;
        Object obj5;
        Object obj6;
        k0 k0Var3 = this;
        n nVar3 = nVar;
        Object objG = null;
        while (true) {
            try {
                int iW = u0Var.w();
                int iI0 = k0Var3.i0(iW);
                if (iI0 >= 0) {
                    a1Var2 = a1Var;
                    Object obj7 = obj;
                    n nVar4 = nVar3;
                    obj3 = objG;
                    u0 u0Var3 = u0Var;
                    try {
                        int iW0 = k0Var3.w0(iI0);
                        try {
                            switch (v0(iW0)) {
                                case 0:
                                    a1Var3 = a1Var2;
                                    e1.N(obj7, X(iW0), u0Var3.readDouble());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 1:
                                    a1Var3 = a1Var2;
                                    e1.O(obj7, X(iW0), u0Var3.readFloat());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 2:
                                    a1Var3 = a1Var2;
                                    e1.Q(obj7, X(iW0), u0Var3.G());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 3:
                                    a1Var3 = a1Var2;
                                    e1.Q(obj7, X(iW0), u0Var3.c());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 4:
                                    a1Var3 = a1Var2;
                                    e1.P(obj7, X(iW0), u0Var3.B());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 5:
                                    a1Var3 = a1Var2;
                                    e1.Q(obj7, X(iW0), u0Var3.d());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 6:
                                    a1Var3 = a1Var2;
                                    e1.P(obj7, X(iW0), u0Var3.h());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 7:
                                    a1Var3 = a1Var2;
                                    e1.H(obj7, X(iW0), u0Var3.i());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 8:
                                    a1Var3 = a1Var2;
                                    k0Var3.n0(obj7, iW0, u0Var3);
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 9:
                                    a1Var3 = a1Var2;
                                    h0 h0Var = (h0) k0Var3.R(obj7, iI0);
                                    u0Var3.J(h0Var, k0Var3.u(iI0), nVar4);
                                    k0Var3.t0(obj7, iI0, h0Var);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 10:
                                    a1Var3 = a1Var2;
                                    e1.R(obj7, X(iW0), u0Var3.z());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 11:
                                    a1Var3 = a1Var2;
                                    e1.P(obj7, X(iW0), u0Var3.l());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 12:
                                    a1Var3 = a1Var2;
                                    int iQ = u0Var3.q();
                                    k0Var3.s(iI0);
                                    e1.P(obj7, X(iW0), iQ);
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 13:
                                    a1Var3 = a1Var2;
                                    e1.P(obj7, X(iW0), u0Var3.D());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 14:
                                    a1Var3 = a1Var2;
                                    e1.Q(obj7, X(iW0), u0Var3.j());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 15:
                                    a1Var3 = a1Var2;
                                    e1.P(obj7, X(iW0), u0Var3.s());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 16:
                                    a1Var3 = a1Var2;
                                    e1.Q(obj7, X(iW0), u0Var3.t());
                                    k0Var3.q0(obj7, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 17:
                                    a1Var3 = a1Var2;
                                    h0 h0Var2 = (h0) k0Var3.R(obj7, iI0);
                                    u0Var3.L(h0Var2, k0Var3.u(iI0), nVar4);
                                    k0Var3.t0(obj7, iI0, h0Var2);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 18:
                                    a1Var3 = a1Var2;
                                    u0Var3.F(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 19:
                                    a1Var3 = a1Var2;
                                    u0Var3.A(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 20:
                                    a1Var3 = a1Var2;
                                    u0Var3.m(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 21:
                                    a1Var3 = a1Var2;
                                    u0Var3.k(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 22:
                                    a1Var3 = a1Var2;
                                    u0Var3.o(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 23:
                                    a1Var3 = a1Var2;
                                    u0Var3.I(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 24:
                                    a1Var3 = a1Var2;
                                    u0Var3.r(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 25:
                                    a1Var3 = a1Var2;
                                    u0Var3.u(k0Var3.f11784n.e(obj7, X(iW0)));
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 26:
                                    obj2 = obj7;
                                    a1Var3 = a1Var2;
                                    try {
                                        k0Var3.o0(obj2, iW0, u0Var3);
                                        objG = obj3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                        objG = obj3;
                                        try {
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    try {
                                                        objG = a1Var2.f(obj2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                    }
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    for (i11 = k0Var3.f11781k; i11 < k0Var3.f11782l; i11++) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var4 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var4, obj);
                                                    i12++;
                                                    a1Var3 = a1Var4;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            a1Var2 = a1Var3;
                                        }
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 27:
                                    k0 k0Var4 = k0Var3;
                                    obj2 = obj7;
                                    a1Var3 = a1Var2;
                                    try {
                                        try {
                                            try {
                                                k0Var3.m0(obj2, iW0, u0Var3, k0Var4.u(iI0), nVar);
                                                nVar4 = nVar;
                                                objG = obj3;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                a1Var2 = a1Var3;
                                                objG = obj3;
                                                i10 = k0Var3.f11781k;
                                                objQ = objG;
                                                while (i10 < k0Var3.f11782l) {
                                                    objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                    i10++;
                                                    k0Var3 = this;
                                                }
                                                if (objQ != null) {
                                                    a1Var2.o(obj2, objQ);
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                            nVar4 = nVar;
                                            objG = obj3;
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    objG = a1Var2.f(obj2);
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    while (i11 < k0Var3.f11782l) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var5 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var5, obj);
                                                    i12++;
                                                    a1Var3 = a1Var5;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                        k0Var3 = k0Var4;
                                        u0Var3 = u0Var3;
                                        nVar4 = nVar;
                                        objG = obj3;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else {
                                            if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var6 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var6, obj);
                                                    i12++;
                                                    a1Var3 = a1Var6;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 28:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    a1Var3 = a1Var2;
                                    u0Var2.E(k0Var2.f11784n.e(obj7, X(iW0)));
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 29:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj2 = obj7;
                                    a1Var3 = a1Var2;
                                    try {
                                        try {
                                            u0Var2.g(k0Var2.f11784n.e(obj2, X(iW0)));
                                            k0Var3 = k0Var2;
                                            nVar4 = nVar;
                                            objG = obj3;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            k0Var3 = k0Var2;
                                            a1Var2 = a1Var3;
                                            objG = obj3;
                                            i10 = k0Var3.f11781k;
                                            objQ = objG;
                                            while (i10 < k0Var3.f11782l) {
                                                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                a1Var2 = a1Var;
                                                i10++;
                                                k0Var3 = this;
                                            }
                                            if (objQ != null) {
                                                a1Var2.o(obj2, objQ);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        k0Var3 = k0Var2;
                                        objG = obj3;
                                        u0Var3 = u0Var2;
                                        nVar4 = nVar;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var7 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var7, obj);
                                                i12++;
                                                a1Var3 = a1Var7;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 30:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj2 = obj7;
                                    objG = obj3;
                                    try {
                                        List listE = k0Var2.f11784n.e(obj2, X(iW0));
                                        u0Var2.p(listE);
                                        k0Var2.s(iI0);
                                        obj4 = obj2;
                                        a1Var2 = a1Var;
                                        try {
                                            objG = x0.z(obj4, iW, listE, null, objG, a1Var2);
                                            a1Var3 = a1Var2;
                                            k0Var3 = k0Var2;
                                            nVar4 = nVar;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                            a1Var3 = a1Var2;
                                            obj2 = obj4;
                                            k0Var3 = k0Var2;
                                            u0Var3 = u0Var2;
                                            nVar4 = nVar;
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    objG = a1Var2.f(obj2);
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    while (i11 < k0Var3.f11782l) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var8 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var8, obj);
                                                    i12++;
                                                    a1Var3 = a1Var8;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj2 = obj4;
                                            k0Var3 = k0Var2;
                                            i10 = k0Var3.f11781k;
                                            objQ = objG;
                                            while (i10 < k0Var3.f11782l) {
                                                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                a1Var2 = a1Var;
                                                i10++;
                                                k0Var3 = this;
                                            }
                                            if (objQ != null) {
                                                a1Var2.o(obj2, objQ);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        a1Var3 = a1Var;
                                        k0Var3 = k0Var2;
                                        u0Var3 = u0Var2;
                                        nVar4 = nVar;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var9 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var9, obj);
                                                i12++;
                                                a1Var3 = a1Var9;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        a1Var3 = a1Var;
                                        k0Var3 = k0Var2;
                                        a1Var2 = a1Var3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 31:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.e(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 32:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.n(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 33:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.b(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 34:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.f(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 35:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.F(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 36:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.A(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 37:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.m(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 38:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.k(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 39:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.o(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 40:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.I(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 41:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.r(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 42:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    objG = obj3;
                                    u0Var2.u(k0Var2.f11784n.e(obj7, X(iW0)));
                                    a1Var3 = a1Var;
                                    obj3 = objG;
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 43:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj2 = obj7;
                                    objG = obj3;
                                    try {
                                        u0Var2.g(k0Var2.f11784n.e(obj2, X(iW0)));
                                        a1Var3 = a1Var;
                                        obj3 = objG;
                                        k0Var3 = k0Var2;
                                        nVar4 = nVar;
                                        objG = obj3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                        a1Var3 = a1Var;
                                        k0Var3 = k0Var2;
                                        u0Var3 = u0Var2;
                                        nVar4 = nVar;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var10 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var10, obj);
                                                i12++;
                                                a1Var3 = a1Var10;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        a1Var2 = a1Var;
                                        k0Var3 = k0Var2;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 44:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj4 = obj7;
                                    try {
                                        List listE2 = k0Var2.f11784n.e(obj4, X(iW0));
                                        u0Var2.p(listE2);
                                        k0Var2.s(iI0);
                                        objG = obj3;
                                        try {
                                            objG = x0.z(obj4, iW, listE2, null, objG, a1Var2);
                                            a1Var3 = a1Var;
                                            k0Var3 = k0Var2;
                                            nVar4 = nVar;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                            a1Var3 = a1Var;
                                            obj2 = obj4;
                                            k0Var3 = k0Var2;
                                            u0Var3 = u0Var2;
                                            nVar4 = nVar;
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    objG = a1Var2.f(obj2);
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    while (i11 < k0Var3.f11782l) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var11 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var11, obj);
                                                    i12++;
                                                    a1Var3 = a1Var11;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            a1Var2 = a1Var;
                                            k0Var3 = k0Var2;
                                            i10 = k0Var3.f11781k;
                                            objQ = objG;
                                            while (i10 < k0Var3.f11782l) {
                                                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                a1Var2 = a1Var;
                                                i10++;
                                                k0Var3 = this;
                                            }
                                            if (objQ != null) {
                                                a1Var2.o(obj2, objQ);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                        objG = obj3;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj4;
                                        objG = obj3;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 45:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj5 = obj7;
                                    a1Var3 = a1Var2;
                                    u0Var2.e(k0Var2.f11784n.e(obj5, X(iW0)));
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 46:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj5 = obj7;
                                    a1Var3 = a1Var2;
                                    u0Var2.n(k0Var2.f11784n.e(obj5, X(iW0)));
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 47:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj5 = obj7;
                                    a1Var3 = a1Var2;
                                    u0Var2.b(k0Var2.f11784n.e(obj5, X(iW0)));
                                    k0Var3 = k0Var2;
                                    nVar4 = nVar;
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 48:
                                    k0Var2 = k0Var3;
                                    u0Var2 = u0Var3;
                                    obj5 = obj7;
                                    a1Var3 = a1Var2;
                                    try {
                                        u0Var2.f(k0Var2.f11784n.e(obj5, X(iW0)));
                                        k0Var3 = k0Var2;
                                        nVar4 = nVar;
                                        objG = obj3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                        obj2 = obj5;
                                        k0Var3 = k0Var2;
                                        objG = obj3;
                                        u0Var3 = u0Var2;
                                        nVar4 = nVar;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var12 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var12, obj);
                                                i12++;
                                                a1Var3 = a1Var12;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj5;
                                        k0Var3 = k0Var2;
                                        a1Var2 = a1Var3;
                                        objG = obj3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 49:
                                    a1Var3 = a1Var2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            k0Var3.l0(obj2, X(iW0), u0Var, k0Var3.u(iI0), nVar);
                                            k0Var2 = k0Var3;
                                            obj5 = obj2;
                                            u0Var2 = u0Var;
                                            k0Var3 = k0Var2;
                                            nVar4 = nVar;
                                            objG = obj3;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                            nVar4 = nVar;
                                            u0Var3 = u0Var;
                                            objG = obj3;
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    objG = a1Var2.f(obj2);
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    while (i11 < k0Var3.f11782l) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else if (!u0Var3.C()) {
                                                i12 = k0Var3.f11781k;
                                                objQ2 = objG;
                                                while (i12 < k0Var3.f11782l) {
                                                    a1 a1Var13 = a1Var3;
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var13, obj);
                                                    i12++;
                                                    a1Var3 = a1Var13;
                                                }
                                                a1Var2 = a1Var3;
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            k0Var2 = k0Var3;
                                            k0Var3 = k0Var2;
                                            a1Var2 = a1Var3;
                                            objG = obj3;
                                            i10 = k0Var3.f11781k;
                                            objQ = objG;
                                            while (i10 < k0Var3.f11782l) {
                                                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                a1Var2 = a1Var;
                                                i10++;
                                                k0Var3 = this;
                                            }
                                            if (objQ != null) {
                                                a1Var2.o(obj2, objQ);
                                            }
                                            throw th;
                                        }
                                        nVar3 = nVar4;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        k0Var2 = k0Var3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        k0Var3 = k0Var2;
                                        a1Var2 = a1Var3;
                                        objG = obj3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    a1Var3 = a1Var2;
                                    try {
                                        try {
                                            k0Var3.N(obj7, iI0, k0Var3.t(iI0), nVar4, u0Var);
                                            nVar4 = nVar;
                                            objG = obj3;
                                        } catch (Throwable th13) {
                                            th = th13;
                                            obj2 = obj;
                                            a1Var2 = a1Var3;
                                            objG = obj3;
                                            i10 = k0Var3.f11781k;
                                            objQ = objG;
                                            while (i10 < k0Var3.f11782l) {
                                                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                                a1Var2 = a1Var;
                                                i10++;
                                                k0Var3 = this;
                                            }
                                            if (objQ != null) {
                                                a1Var2.o(obj2, objQ);
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                        obj2 = obj;
                                        u0Var3 = u0Var;
                                        nVar4 = nVar;
                                        objG = obj3;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var14 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var14, obj);
                                                i12++;
                                                a1Var3 = a1Var14;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                case 51:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Double.valueOf(u0Var3.readDouble()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 52:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Float.valueOf(u0Var3.readFloat()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 53:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Long.valueOf(u0Var3.G()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 54:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Long.valueOf(u0Var3.c()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 55:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Integer.valueOf(u0Var3.B()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 56:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Long.valueOf(u0Var3.d()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 57:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Integer.valueOf(u0Var3.h()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 58:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Boolean.valueOf(u0Var3.i()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 59:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    k0Var3.n0(obj6, iW0, u0Var3);
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 60:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    h0 h0Var3 = (h0) k0Var3.S(obj6, iW, iI0);
                                    u0Var3.J(h0Var3, k0Var3.u(iI0), nVar4);
                                    k0Var3.u0(obj6, iW, iI0, h0Var3);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 61:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), u0Var3.z());
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 62:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Integer.valueOf(u0Var3.l()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 63:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    int iQ2 = u0Var3.q();
                                    k0Var3.s(iI0);
                                    e1.R(obj6, X(iW0), Integer.valueOf(iQ2));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 64:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Integer.valueOf(u0Var3.D()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 65:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Long.valueOf(u0Var3.j()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 66:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Integer.valueOf(u0Var3.s()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 67:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    e1.R(obj6, X(iW0), Long.valueOf(u0Var3.t()));
                                    k0Var3.r0(obj6, iW, iI0);
                                    objG = obj3;
                                    nVar3 = nVar4;
                                    break;
                                case 68:
                                    a1Var3 = a1Var2;
                                    obj6 = obj7;
                                    try {
                                        h0 h0Var4 = (h0) k0Var3.S(obj6, iW, iI0);
                                        u0Var3.L(h0Var4, k0Var3.u(iI0), nVar4);
                                        k0Var3.u0(obj6, iW, iI0, h0Var4);
                                        objG = obj3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                                        obj2 = obj6;
                                        objG = obj3;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var15 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var15, obj);
                                                i12++;
                                                a1Var3 = a1Var15;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        obj2 = obj6;
                                        a1Var2 = a1Var3;
                                        objG = obj3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    nVar3 = nVar4;
                                    break;
                                default:
                                    if (obj3 == null) {
                                        try {
                                            objG = a1Var2.f(obj7);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused14) {
                                            obj2 = obj7;
                                            objG = obj3;
                                            a1Var3 = a1Var2;
                                            if (a1Var3.q(u0Var3)) {
                                                a1Var2 = a1Var3;
                                                if (objG == null) {
                                                    objG = a1Var2.f(obj2);
                                                }
                                                if (!a1Var2.m(objG, u0Var3)) {
                                                    objQ2 = objG;
                                                    while (i11 < k0Var3.f11782l) {
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                        a1Var2 = a1Var;
                                                    }
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            } else {
                                                if (!u0Var3.C()) {
                                                    i12 = k0Var3.f11781k;
                                                    objQ2 = objG;
                                                    while (i12 < k0Var3.f11782l) {
                                                        a1 a1Var16 = a1Var3;
                                                        objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var16, obj);
                                                        i12++;
                                                        a1Var3 = a1Var16;
                                                    }
                                                    a1Var2 = a1Var3;
                                                    if (objQ2 == null) {
                                                        return;
                                                    }
                                                }
                                                nVar3 = nVar4;
                                                break;
                                            }
                                            a1Var2.o(obj2, objQ2);
                                            return;
                                        }
                                    } else {
                                        objG = obj3;
                                    }
                                    try {
                                        if (!a1Var2.m(objG, u0Var3)) {
                                            int i13 = k0Var3.f11781k;
                                            Object objQ3 = objG;
                                            while (i13 < k0Var3.f11782l) {
                                                Object obj8 = obj7;
                                                objQ3 = k0Var3.q(obj8, k0Var3.f11780j[i13], objQ3, a1Var, obj);
                                                i13++;
                                                obj7 = obj8;
                                                a1Var2 = a1Var;
                                            }
                                            Object obj9 = obj7;
                                            a1 a1Var17 = a1Var2;
                                            if (objQ3 != null) {
                                                a1Var17.o(obj9, objQ3);
                                                return;
                                            }
                                            return;
                                        }
                                        a1Var3 = a1Var2;
                                        nVar3 = nVar4;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused15) {
                                        a1Var3 = a1Var2;
                                        obj2 = obj7;
                                        if (a1Var3.q(u0Var3)) {
                                            a1Var2 = a1Var3;
                                            if (objG == null) {
                                                objG = a1Var2.f(obj2);
                                            }
                                            if (!a1Var2.m(objG, u0Var3)) {
                                                objQ2 = objG;
                                                while (i11 < k0Var3.f11782l) {
                                                    objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i11], objQ2, a1Var, obj);
                                                    a1Var2 = a1Var;
                                                }
                                                if (objQ2 == null) {
                                                    return;
                                                }
                                            }
                                            nVar3 = nVar4;
                                            break;
                                        } else if (!u0Var3.C()) {
                                            i12 = k0Var3.f11781k;
                                            objQ2 = objG;
                                            while (i12 < k0Var3.f11782l) {
                                                a1 a1Var18 = a1Var3;
                                                objQ2 = k0Var3.q(obj2, k0Var3.f11780j[i12], objQ2, a1Var18, obj);
                                                i12++;
                                                a1Var3 = a1Var18;
                                            }
                                            a1Var2 = a1Var3;
                                            if (objQ2 == null) {
                                                return;
                                            }
                                        }
                                        a1Var2.o(obj2, objQ2);
                                        return;
                                    } catch (Throwable th15) {
                                        th = th15;
                                        a1Var3 = a1Var2;
                                        obj2 = obj7;
                                        a1Var2 = a1Var3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused16) {
                            obj2 = obj7;
                            a1Var3 = a1Var2;
                        } catch (Throwable th16) {
                            th = th16;
                            obj2 = obj7;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        obj2 = obj7;
                    }
                } else {
                    if (iW == Integer.MAX_VALUE) {
                        int i14 = k0Var3.f11781k;
                        Object objQ4 = objG;
                        while (i14 < k0Var3.f11782l) {
                            objQ4 = k0Var3.q(obj, k0Var3.f11780j[i14], objQ4, a1Var, obj);
                            i14++;
                            k0Var3 = k0Var3;
                        }
                        if (objQ4 != null) {
                            a1Var.o(obj, objQ4);
                        }
                        return;
                    }
                    a1Var2 = a1Var;
                    k0Var = k0Var3;
                    try {
                        if (k0Var.f11776f) {
                            oVar2 = oVar;
                            objB = oVar2.b(nVar3, k0Var.f11775e, iW);
                        } else {
                            oVar2 = oVar;
                            objB = null;
                        }
                        if (objB != null) {
                            Object obj10 = objG;
                            try {
                                try {
                                    objG = oVar2.g(obj, u0Var, objB, nVar3, oVar.d(obj), obj10, a1Var);
                                    nVar2 = nVar3;
                                    nVar3 = nVar2;
                                    k0Var3 = k0Var;
                                } catch (Throwable th18) {
                                    th = th18;
                                    obj2 = obj;
                                    obj3 = obj10;
                                    a1Var2 = a1Var;
                                    k0Var3 = k0Var;
                                    objG = obj3;
                                    i10 = k0Var3.f11781k;
                                    objQ = objG;
                                    while (i10 < k0Var3.f11782l) {
                                        objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                        a1Var2 = a1Var;
                                        i10++;
                                        k0Var3 = this;
                                    }
                                    if (objQ != null) {
                                        a1Var2.o(obj2, objQ);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                obj2 = obj;
                                obj3 = obj10;
                                a1Var2 = a1Var;
                            }
                        } else {
                            obj2 = obj;
                            nVar2 = nVar3;
                            obj3 = objG;
                            try {
                                if (a1Var2.q(u0Var)) {
                                    try {
                                        if (u0Var.C()) {
                                            nVar3 = nVar2;
                                            k0Var3 = k0Var;
                                            objG = obj3;
                                        } else {
                                            objG = obj3;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        k0Var3 = k0Var;
                                        objG = obj3;
                                        i10 = k0Var3.f11781k;
                                        objQ = objG;
                                        while (i10 < k0Var3.f11782l) {
                                            objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                                            a1Var2 = a1Var;
                                            i10++;
                                            k0Var3 = this;
                                        }
                                        if (objQ != null) {
                                            a1Var2.o(obj2, objQ);
                                        }
                                        throw th;
                                    }
                                } else {
                                    objG = obj3 == null ? a1Var2.f(obj2) : obj3;
                                    try {
                                        if (!a1Var2.m(objG, u0Var)) {
                                        }
                                        nVar3 = nVar2;
                                        k0Var3 = k0Var;
                                    } catch (Throwable th21) {
                                        th = th21;
                                        k0Var3 = k0Var;
                                    }
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                k0Var3 = k0Var;
                                objG = obj3;
                            }
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        k0Var3 = k0Var;
                        obj2 = obj;
                    }
                }
            } catch (Throwable th24) {
                th = th24;
                a1Var2 = a1Var;
                obj2 = obj;
            }
            i10 = k0Var3.f11781k;
            objQ = objG;
            while (i10 < k0Var3.f11782l) {
                objQ = k0Var3.q(obj2, k0Var3.f11780j[i10], objQ, a1Var, obj);
                a1Var2 = a1Var;
                i10++;
                k0Var3 = this;
            }
            if (objQ != null) {
                a1Var2.o(obj2, objQ);
            }
            throw th;
        }
        int i15 = k0Var.f11781k;
        Object objQ5 = objG;
        while (i15 < k0Var.f11782l) {
            k0 k0Var5 = k0Var;
            objQ5 = k0Var5.q(obj2, k0Var.f11780j[i15], objQ5, a1Var, obj);
            a1Var2 = a1Var;
            i15++;
            k0Var = k0Var5;
        }
        if (objQ5 != null) {
            a1Var2.o(obj2, objQ5);
        }
    }

    private final void N(Object obj, int i10, Object obj2, n nVar, u0 u0Var) {
        long jX = X(w0(i10));
        Object objC = e1.C(obj, jX);
        if (objC == null) {
            objC = this.f11787q.e(obj2);
            e1.R(obj, jX, objC);
        } else if (this.f11787q.g(objC)) {
            Object objE = this.f11787q.e(obj2);
            this.f11787q.a(objE, objC);
            e1.R(obj, jX, objE);
            objC = objE;
        }
        Map mapD = this.f11787q.d(objC);
        this.f11787q.c(obj2);
        u0Var.M(mapD, null, nVar);
    }

    private void O(Object obj, Object obj2, int i10) {
        if (B(obj2, i10)) {
            long jX = X(w0(i10));
            Unsafe unsafe = f11770s;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + W(i10) + " is present but null: " + obj2);
            }
            v0 v0VarU = u(i10);
            if (!B(obj, i10)) {
                if (G(object)) {
                    Object objF = v0VarU.f();
                    v0VarU.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                q0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!G(object2)) {
                Object objF2 = v0VarU.f();
                v0VarU.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            v0VarU.a(object2, object);
        }
    }

    private void P(Object obj, Object obj2, int i10) {
        int iW = W(i10);
        if (I(obj2, iW, i10)) {
            long jX = X(w0(i10));
            Unsafe unsafe = f11770s;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + W(i10) + " is present but null: " + obj2);
            }
            v0 v0VarU = u(i10);
            if (!I(obj, iW, i10)) {
                if (G(object)) {
                    Object objF = v0VarU.f();
                    v0VarU.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                r0(obj, iW, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!G(object2)) {
                Object objF2 = v0VarU.f();
                v0VarU.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            v0VarU.a(object2, object);
        }
    }

    private void Q(Object obj, Object obj2, int i10) {
        int iW0 = w0(i10);
        long jX = X(iW0);
        int iW = W(i10);
        switch (v0(iW0)) {
            case 0:
                if (B(obj2, i10)) {
                    e1.N(obj, jX, e1.x(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 1:
                if (B(obj2, i10)) {
                    e1.O(obj, jX, e1.y(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 2:
                if (B(obj2, i10)) {
                    e1.Q(obj, jX, e1.A(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 3:
                if (B(obj2, i10)) {
                    e1.Q(obj, jX, e1.A(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 4:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 5:
                if (B(obj2, i10)) {
                    e1.Q(obj, jX, e1.A(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 6:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 7:
                if (B(obj2, i10)) {
                    e1.H(obj, jX, e1.r(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 8:
                if (B(obj2, i10)) {
                    e1.R(obj, jX, e1.C(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 9:
                O(obj, obj2, i10);
                break;
            case 10:
                if (B(obj2, i10)) {
                    e1.R(obj, jX, e1.C(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 11:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 12:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 13:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 14:
                if (B(obj2, i10)) {
                    e1.Q(obj, jX, e1.A(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 15:
                if (B(obj2, i10)) {
                    e1.P(obj, jX, e1.z(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 16:
                if (B(obj2, i10)) {
                    e1.Q(obj, jX, e1.A(obj2, jX));
                    q0(obj, i10);
                }
                break;
            case 17:
                O(obj, obj2, i10);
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
                this.f11784n.d(obj, obj2, jX);
                break;
            case 50:
                x0.E(this.f11787q, obj, obj2, jX);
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
                if (I(obj2, iW, i10)) {
                    e1.R(obj, jX, e1.C(obj2, jX));
                    r0(obj, iW, i10);
                }
                break;
            case 60:
                P(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (I(obj2, iW, i10)) {
                    e1.R(obj, jX, e1.C(obj2, jX));
                    r0(obj, iW, i10);
                }
                break;
            case 68:
                P(obj, obj2, i10);
                break;
        }
    }

    private Object R(Object obj, int i10) {
        v0 v0VarU = u(i10);
        long jX = X(w0(i10));
        if (!B(obj, i10)) {
            return v0VarU.f();
        }
        Object object = f11770s.getObject(obj, jX);
        if (G(object)) {
            return object;
        }
        Object objF = v0VarU.f();
        if (object != null) {
            v0VarU.a(objF, object);
        }
        return objF;
    }

    private Object S(Object obj, int i10, int i11) {
        v0 v0VarU = u(i11);
        if (!I(obj, i10, i11)) {
            return v0VarU.f();
        }
        Object object = f11770s.getObject(obj, X(w0(i11)));
        if (G(object)) {
            return object;
        }
        Object objF = v0VarU.f();
        if (object != null) {
            v0VarU.a(objF, object);
        }
        return objF;
    }

    static k0 T(Class cls, f0 f0Var, m0 m0Var, y yVar, a1 a1Var, o oVar, c0 c0Var) {
        if (f0Var instanceof t0) {
            return V((t0) f0Var, m0Var, yVar, a1Var, oVar, c0Var);
        }
        android.support.v4.media.a.a(f0Var);
        return U(null, m0Var, yVar, a1Var, oVar, c0Var);
    }

    static k0 U(y0 y0Var, m0 m0Var, y yVar, a1 a1Var, o oVar, c0 c0Var) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x0278  */
    /* JADX WARN: Code duplicated, block: B:176:0x0365  */
    static k0 V(t0 t0Var, m0 m0Var, y yVar, a1 a1Var, o oVar, c0 c0Var) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int i27;
        Field fieldP0;
        char cCharAt9;
        int i28;
        int i29;
        Object obj;
        Field fieldP1;
        int i30;
        Object obj2;
        Field fieldP2;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        boolean z10 = t0Var.c() == ProtoSyntax.PROTO3;
        String strE = t0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i10 = i35 + 1;
                if (strE.charAt(i35) < 55296) {
                    break;
                }
                i35 = i10;
            }
        } else {
            i10 = 1;
        }
        int i36 = i10 + 1;
        int iCharAt5 = strE.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i37 = iCharAt5 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strE.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt5 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = f11769r;
            i13 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt6 = strE.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i21 = i39 + 1;
                    cCharAt8 = strE.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i21;
                }
                iCharAt6 = i40 | (cCharAt8 << i41);
                i39 = i21;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strE.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i20 = i42 + 1;
                    cCharAt7 = strE.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i20;
                }
                iCharAt7 = i43 | (cCharAt7 << i44);
                i42 = i20;
            }
            int i45 = i42 + 1;
            iCharAt = strE.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i19 = i45 + 1;
                    cCharAt6 = strE.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i19;
                }
                iCharAt = i46 | (cCharAt6 << i47);
                i45 = i19;
            }
            int i48 = i45 + 1;
            iCharAt2 = strE.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i18 = i48 + 1;
                    cCharAt5 = strE.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i18;
                }
                iCharAt2 = i49 | (cCharAt5 << i50);
                i48 = i18;
            }
            int i51 = i48 + 1;
            iCharAt3 = strE.charAt(i48);
            if (iCharAt3 >= 55296) {
                int i52 = iCharAt3 & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt4 = strE.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt3 = i52 | (cCharAt4 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strE.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt3 = strE.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt8 = i55 | (cCharAt3 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strE.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i15 = i57 + 1;
                    cCharAt2 = strE.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i15;
                }
                iCharAt9 = i58 | (cCharAt2 << i59);
                i57 = i15;
            }
            int i60 = i57 + 1;
            iCharAt4 = strE.charAt(i57);
            if (iCharAt4 >= 55296) {
                int i61 = iCharAt4 & 8191;
                int i62 = 13;
                while (true) {
                    i14 = i60 + 1;
                    cCharAt = strE.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i14;
                }
                iCharAt4 = i61 | (cCharAt << i62);
                i60 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = (iCharAt6 * 2) + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i36 = i60;
        }
        Unsafe unsafe = f11770s;
        Object[] objArrD = t0Var.d();
        Class<?> cls = t0Var.b().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i63 = i12 + iCharAt4;
        int i64 = i63;
        int i65 = iCharAt4;
        int i66 = 0;
        int i67 = 0;
        while (i36 < length) {
            int i68 = i36 + 1;
            int iCharAt10 = strE.charAt(i36);
            if (iCharAt10 >= c10) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    cCharAt12 = strE.charAt(i70);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i22 = i33;
            } else {
                i22 = i68;
            }
            int i72 = i22 + 1;
            int iCharAt11 = strE.charAt(i22);
            if (iCharAt11 >= c10) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    cCharAt11 = strE.charAt(i74);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                    length = i23;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i24 = i32;
            } else {
                i23 = length;
                i24 = i72;
            }
            int i76 = iCharAt11 & Constants.MAX_HOST_LENGTH;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i77 = iCharAt10;
            if (i76 >= 51) {
                int i78 = i24 + 1;
                int iCharAt12 = strE.charAt(i24);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = 13;
                    while (true) {
                        i31 = i78 + 1;
                        cCharAt10 = strE.charAt(i78);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i78 = i31;
                        c11 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i80);
                    i78 = i31;
                }
                int i81 = i76 - 51;
                int i82 = iCharAt12;
                if (i81 == 9 || i81 == 17) {
                    i28 = i11 + 1;
                    objArr[((i67 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i81 == 12 && !z10) {
                        i28 = i11 + 1;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i29 = i82 * 2;
                    obj = objArrD[i29];
                    if (obj instanceof Field) {
                        fieldP1 = (Field) obj;
                    } else {
                        fieldP1 = p0(cls, (String) obj);
                        objArrD[i29] = fieldP1;
                    }
                    int i83 = i78;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP1);
                    i30 = i29 + 1;
                    obj2 = objArrD[i30];
                    if (obj2 instanceof Field) {
                        fieldP2 = (Field) obj2;
                    } else {
                        fieldP2 = p0(cls, (String) obj2);
                        objArrD[i30] = fieldP2;
                    }
                    strE = strE;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP2);
                    i36 = i83;
                    i27 = iObjectFieldOffset3;
                    i26 = 0;
                }
                i11 = i28;
                i29 = i82 * 2;
                obj = objArrD[i29];
                if (obj instanceof Field) {
                    fieldP1 = (Field) obj;
                } else {
                    fieldP1 = p0(cls, (String) obj);
                    objArrD[i29] = fieldP1;
                }
                int i84 = i78;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP1);
                i30 = i29 + 1;
                obj2 = objArrD[i30];
                if (obj2 instanceof Field) {
                    fieldP2 = (Field) obj2;
                } else {
                    fieldP2 = p0(cls, (String) obj2);
                    objArrD[i30] = fieldP2;
                }
                strE = strE;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP2);
                i36 = i84;
                i27 = iObjectFieldOffset4;
                i26 = 0;
            } else {
                int i85 = i11 + 1;
                Field fieldP3 = p0(cls, (String) objArrD[i11]);
                if (i76 == 9 || i76 == 17) {
                    objArr[((i67 / 3) * 2) + 1] = fieldP3.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        i11 += 2;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i85];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        if (!z10) {
                            i11 += 2;
                            objArr[((i67 / 3) * 2) + 1] = objArrD[i85];
                        }
                    } else if (i76 == 50) {
                        int i86 = i65 + 1;
                        iArr[i65] = i67;
                        int i87 = (i67 / 3) * 2;
                        int i88 = i11 + 2;
                        objArr[i87] = objArrD[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i87 + 1] = objArrD[i88];
                            i11 += 3;
                        } else {
                            i11 = i88;
                        }
                        i65 = i86;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                    if ((iCharAt11 & BlockstoreClient.MAX_SIZE) == 4096 || i76 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i24;
                        i26 = 0;
                    } else {
                        int i89 = i24 + 1;
                        int iCharAt13 = strE.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i90 = iCharAt13 & 8191;
                            int i91 = 13;
                            while (true) {
                                i25 = i89 + 1;
                                cCharAt9 = strE.charAt(i89);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i90 |= (cCharAt9 & 8191) << i91;
                                i91 += 13;
                                i89 = i25;
                            }
                            iCharAt13 = i90 | (cCharAt9 << i91);
                        } else {
                            i25 = i89;
                        }
                        int i92 = (i13 * 2) + (iCharAt13 / 32);
                        Object obj3 = objArrD[i92];
                        if (obj3 instanceof Field) {
                            fieldP0 = (Field) obj3;
                        } else {
                            fieldP0 = p0(cls, (String) obj3);
                            objArrD[i92] = fieldP0;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP0);
                        i26 = iCharAt13 % 32;
                    }
                    if (i76 >= 18 && i76 <= 49) {
                        iArr[i64] = iObjectFieldOffset;
                        i64++;
                    }
                    i27 = iObjectFieldOffset;
                    i36 = i25;
                }
                i11 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP3);
                if ((iCharAt11 & BlockstoreClient.MAX_SIZE) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                }
                if (i76 >= 18) {
                    iArr[i64] = iObjectFieldOffset;
                    i64++;
                }
                i27 = iObjectFieldOffset;
                i36 = i25;
            }
            int i93 = i67 + 1;
            iArr4[i67] = i77;
            int i94 = i67 + 2;
            int i95 = iObjectFieldOffset2;
            iArr4[i93] = ((iCharAt11 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 536870912 : 0) | ((iCharAt11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 268435456 : 0) | (i76 << 20) | i27;
            i67 += 3;
            iArr4[i94] = (i26 << 20) | i95;
            iArr3 = iArr4;
            length = i23;
            strE = strE;
            c10 = 55296;
        }
        return new k0(iArr3, objArr, iCharAt, iCharAt2, t0Var.b(), z10, false, iArr, iCharAt4, i63, m0Var, yVar, a1Var, oVar, c0Var);
    }

    private int W(int i10) {
        return this.f11771a[i10];
    }

    private static long X(int i10) {
        return i10 & 1048575;
    }

    private static boolean Y(Object obj, long j10) {
        return ((Boolean) e1.C(obj, j10)).booleanValue();
    }

    private static double Z(Object obj, long j10) {
        return ((Double) e1.C(obj, j10)).doubleValue();
    }

    private static float a0(Object obj, long j10) {
        return ((Float) e1.C(obj, j10)).floatValue();
    }

    private static int b0(Object obj, long j10) {
        return ((Integer) e1.C(obj, j10)).intValue();
    }

    private static long c0(Object obj, long j10) {
        return ((Long) e1.C(obj, j10)).longValue();
    }

    private int d0(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, e.a aVar) {
        Unsafe unsafe = f11770s;
        Object objT = t(i12);
        Object object = unsafe.getObject(obj, j10);
        if (this.f11787q.g(object)) {
            Object objE = this.f11787q.e(objT);
            this.f11787q.a(objE, object);
            unsafe.putObject(obj, j10, objE);
            object = objE;
        }
        this.f11787q.c(objT);
        return n(bArr, i10, i11, null, this.f11787q.d(object), aVar);
    }

    private int e0(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, e.a aVar) throws InvalidProtocolBufferException {
        int i18;
        Unsafe unsafe = f11770s;
        long j11 = this.f11771a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(e.d(bArr, i10)));
                int i19 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(e.k(bArr, i10)));
                int i20 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iK = e.K(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Long.valueOf(aVar.f11710b));
                unsafe.putInt(obj, j11, i13);
                return iK;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iH = e.H(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Integer.valueOf(aVar.f11709a));
                unsafe.putInt(obj, j11, i13);
                return iH;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(e.i(bArr, i10)));
                int i21 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(e.g(bArr, i10)));
                int i22 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i22;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iK2 = e.K(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Boolean.valueOf(aVar.f11710b != 0));
                unsafe.putInt(obj, j11, i13);
                return iK2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iH2 = e.H(bArr, i10, aVar);
                int i23 = aVar.f11709a;
                if (i23 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Utf8.n(bArr, iH2, iH2 + i23)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iH2, i23, v.f11815b));
                    iH2 += i23;
                }
                unsafe.putInt(obj, j11, i13);
                return iH2;
            case 60:
                i18 = i10;
                if (i14 == 2) {
                    Object objS = S(obj, i13, i17);
                    int iN = e.N(objS, u(i17), bArr, i18, i11, aVar);
                    u0(obj, i13, i17, objS);
                    return iN;
                }
                break;
            case 61:
                i18 = i10;
                if (i14 == 2) {
                    int iB = e.b(bArr, i18, aVar);
                    unsafe.putObject(obj, j10, aVar.f11711c);
                    unsafe.putInt(obj, j11, i13);
                    return iB;
                }
                break;
            case 63:
                i18 = i10;
                if (i14 == 0) {
                    int iH3 = e.H(bArr, i18, aVar);
                    int i24 = aVar.f11709a;
                    s(i17);
                    unsafe.putObject(obj, j10, Integer.valueOf(i24));
                    unsafe.putInt(obj, j11, i13);
                    return iH3;
                }
                break;
            case 66:
                i18 = i10;
                if (i14 == 0) {
                    int iH4 = e.H(bArr, i18, aVar);
                    unsafe.putObject(obj, j10, Integer.valueOf(h.b(aVar.f11709a)));
                    unsafe.putInt(obj, j11, i13);
                    return iH4;
                }
                break;
            case 67:
                i18 = i10;
                if (i14 == 0) {
                    int iK3 = e.K(bArr, i18, aVar);
                    unsafe.putObject(obj, j10, Long.valueOf(h.c(aVar.f11710b)));
                    unsafe.putInt(obj, j11, i13);
                    return iK3;
                }
                break;
            case 68:
                if (i14 == 3) {
                    Object objS2 = S(obj, i13, i17);
                    int iM = e.M(objS2, u(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    u0(obj, i13, i17, objS2);
                    return iM;
                }
            default:
                return i10;
        }
        return i18;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private int g0(java.lang.Object r28, byte[] r29, int r30, int r31, com.google.crypto.tink.shaded.protobuf.e.a r32) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.k0.g0(java.lang.Object, byte[], int, int, com.google.crypto.tink.shaded.protobuf.e$a):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int h0(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, e.a aVar) throws InvalidProtocolBufferException {
        int I;
        Unsafe unsafe = f11770s;
        v.d dVarA = (v.d) unsafe.getObject(obj, j11);
        if (!dVarA.d()) {
            int size = dVarA.size();
            dVarA = dVarA.a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, dVarA);
        }
        v.d dVar = dVarA;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return e.r(bArr, i10, dVar, aVar);
                }
                if (i14 == 1) {
                    return e.e(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return e.u(bArr, i10, dVar, aVar);
                }
                if (i14 == 5) {
                    return e.l(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return e.y(bArr, i10, dVar, aVar);
                }
                if (i14 == 0) {
                    return e.L(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return e.x(bArr, i10, dVar, aVar);
                }
                if (i14 == 0) {
                    return e.I(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return e.t(bArr, i10, dVar, aVar);
                }
                if (i14 == 1) {
                    return e.j(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    return e.s(bArr, i10, dVar, aVar);
                }
                if (i14 == 5) {
                    return e.h(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return e.q(bArr, i10, dVar, aVar);
                }
                if (i14 == 0) {
                    return e.a(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? e.C(i12, bArr, i10, i11, dVar, aVar) : e.D(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return e.p(u(i15), i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    return e.c(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        I = e.I(i12, bArr, i10, i11, dVar, aVar);
                    }
                    return i10;
                }
                I = e.x(bArr, i10, dVar, aVar);
                s(i15);
                x0.z(obj, i13, dVar, null, null, this.f11785o);
                return I;
            case 33:
            case 47:
                if (i14 == 2) {
                    return e.v(bArr, i10, dVar, aVar);
                }
                if (i14 == 0) {
                    return e.z(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return e.w(bArr, i10, dVar, aVar);
                }
                if (i14 == 0) {
                    return e.A(i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return e.n(u(i15), i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            default:
                return i10;
        }
    }

    private int i0(int i10) {
        if (i10 < this.f11773c || i10 > this.f11774d) {
            return -1;
        }
        return s0(i10, 0);
    }

    private int j0(int i10, int i11) {
        if (i10 < this.f11773c || i10 > this.f11774d) {
            return -1;
        }
        return s0(i10, i11);
    }

    private boolean k(Object obj, Object obj2, int i10) {
        return B(obj, i10) == B(obj2, i10);
    }

    private int k0(int i10) {
        return this.f11771a[i10 + 2];
    }

    private static boolean l(Object obj, long j10) {
        return e1.r(obj, j10);
    }

    private void l0(Object obj, long j10, u0 u0Var, v0 v0Var, n nVar) {
        u0Var.N(this.f11784n.e(obj, j10), v0Var, nVar);
    }

    private static void m(Object obj) {
        if (G(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void m0(Object obj, int i10, u0 u0Var, v0 v0Var, n nVar) {
        u0Var.K(this.f11784n.e(obj, X(i10)), v0Var, nVar);
    }

    private int n(byte[] bArr, int i10, int i11, b0.a aVar, Map map, e.a aVar2) throws InvalidProtocolBufferException {
        int iH = e.H(bArr, i10, aVar2);
        int i12 = aVar2.f11709a;
        if (i12 < 0 || i12 > i11 - iH) {
            throw InvalidProtocolBufferException.m();
        }
        throw null;
    }

    private void n0(Object obj, int i10, u0 u0Var) {
        if (A(i10)) {
            e1.R(obj, X(i10), u0Var.H());
        } else if (this.f11777g) {
            e1.R(obj, X(i10), u0Var.v());
        } else {
            e1.R(obj, X(i10), u0Var.z());
        }
    }

    private static double o(Object obj, long j10) {
        return e1.x(obj, j10);
    }

    private void o0(Object obj, int i10, u0 u0Var) {
        if (A(i10)) {
            u0Var.y(this.f11784n.e(obj, X(i10)));
        } else {
            u0Var.x(this.f11784n.e(obj, X(i10)));
        }
    }

    private boolean p(Object obj, Object obj2, int i10) {
        int iW0 = w0(i10);
        long jX = X(iW0);
        switch (v0(iW0)) {
            case 0:
                return k(obj, obj2, i10) && Double.doubleToLongBits(e1.x(obj, jX)) == Double.doubleToLongBits(e1.x(obj2, jX));
            case 1:
                return k(obj, obj2, i10) && Float.floatToIntBits(e1.y(obj, jX)) == Float.floatToIntBits(e1.y(obj2, jX));
            case 2:
                return k(obj, obj2, i10) && e1.A(obj, jX) == e1.A(obj2, jX);
            case 3:
                return k(obj, obj2, i10) && e1.A(obj, jX) == e1.A(obj2, jX);
            case 4:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 5:
                return k(obj, obj2, i10) && e1.A(obj, jX) == e1.A(obj2, jX);
            case 6:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 7:
                return k(obj, obj2, i10) && e1.r(obj, jX) == e1.r(obj2, jX);
            case 8:
                return k(obj, obj2, i10) && x0.J(e1.C(obj, jX), e1.C(obj2, jX));
            case 9:
                return k(obj, obj2, i10) && x0.J(e1.C(obj, jX), e1.C(obj2, jX));
            case 10:
                return k(obj, obj2, i10) && x0.J(e1.C(obj, jX), e1.C(obj2, jX));
            case 11:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 12:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 13:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 14:
                return k(obj, obj2, i10) && e1.A(obj, jX) == e1.A(obj2, jX);
            case 15:
                return k(obj, obj2, i10) && e1.z(obj, jX) == e1.z(obj2, jX);
            case 16:
                return k(obj, obj2, i10) && e1.A(obj, jX) == e1.A(obj2, jX);
            case 17:
                return k(obj, obj2, i10) && x0.J(e1.C(obj, jX), e1.C(obj2, jX));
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
                return x0.J(e1.C(obj, jX), e1.C(obj2, jX));
            case 50:
                return x0.J(e1.C(obj, jX), e1.C(obj2, jX));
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
                return H(obj, obj2, i10) && x0.J(e1.C(obj, jX), e1.C(obj2, jX));
            default:
                return true;
        }
    }

    private static Field p0(Class cls, String str) {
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

    private Object q(Object obj, int i10, Object obj2, a1 a1Var, Object obj3) {
        W(i10);
        if (e1.C(obj, X(w0(i10))) == null) {
            return obj2;
        }
        s(i10);
        return obj2;
    }

    private void q0(Object obj, int i10) {
        int iK0 = k0(i10);
        long j10 = 1048575 & iK0;
        if (j10 == 1048575) {
            return;
        }
        e1.P(obj, j10, (1 << (iK0 >>> 20)) | e1.z(obj, j10));
    }

    private static float r(Object obj, long j10) {
        return e1.y(obj, j10);
    }

    private void r0(Object obj, int i10, int i11) {
        e1.P(obj, k0(i11) & 1048575, i10);
    }

    private v.c s(int i10) {
        android.support.v4.media.a.a(this.f11772b[((i10 / 3) * 2) + 1]);
        return null;
    }

    private int s0(int i10, int i11) {
        int length = (this.f11771a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iW = W(i13);
            if (i10 == iW) {
                return i13;
            }
            if (i10 < iW) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private Object t(int i10) {
        return this.f11772b[(i10 / 3) * 2];
    }

    private void t0(Object obj, int i10, Object obj2) {
        f11770s.putObject(obj, X(w0(i10)), obj2);
        q0(obj, i10);
    }

    private v0 u(int i10) {
        int i11 = (i10 / 3) * 2;
        v0 v0Var = (v0) this.f11772b[i11];
        if (v0Var != null) {
            return v0Var;
        }
        v0 v0VarC = r0.a().c((Class) this.f11772b[i11 + 1]);
        this.f11772b[i11] = v0VarC;
        return v0VarC;
    }

    private void u0(Object obj, int i10, int i11, Object obj2) {
        f11770s.putObject(obj, X(w0(i11)), obj2);
        r0(obj, i10, i11);
    }

    static b1 v(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        b1 b1Var = generatedMessageLite.unknownFields;
        if (b1Var != b1.c()) {
            return b1Var;
        }
        b1 b1VarK = b1.k();
        generatedMessageLite.unknownFields = b1VarK;
        return b1VarK;
    }

    private static int v0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[PHI: r6
      0x0077: PHI (r6v4 int) = 
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v8 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v9 int)
      (r6v1 int)
     binds: [B:20:0x005e, B:223:0x04c9, B:220:0x04be, B:214:0x04a2, B:211:0x0490, B:208:0x0480, B:205:0x0472, B:202:0x0464, B:199:0x0459, B:196:0x044f, B:193:0x0441, B:190:0x0433, B:187:0x041f, B:163:0x032e, B:157:0x0310, B:151:0x02f2, B:145:0x02d4, B:139:0x02b6, B:133:0x0298, B:127:0x027a, B:121:0x025c, B:115:0x023e, B:109:0x0221, B:103:0x0204, B:97:0x01e7, B:91:0x01ca, B:89:0x01bb, B:84:0x01a9, B:79:0x0175, B:76:0x0169, B:73:0x0159, B:70:0x0149, B:67:0x0139, B:64:0x012d, B:61:0x0120, B:58:0x0113, B:52:0x00f5, B:49:0x00e2, B:46:0x00d1, B:43:0x00c2, B:40:0x00b3, B:37:0x00a7, B:34:0x009c, B:31:0x008d, B:28:0x007e, B:25:0x0076, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    private int w(Object obj) {
        int i10;
        int i11;
        int iH;
        int iD;
        boolean z10;
        int iF;
        int i12;
        int iL;
        int iN;
        Unsafe unsafe = f11770s;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < this.f11771a.length) {
            int iW0 = w0(i15);
            int iW = W(i15);
            int iV0 = v0(iW0);
            if (iV0 <= 17) {
                i10 = this.f11771a[i15 + 2];
                int i18 = i10 & i13;
                i11 = 1 << (i10 >>> 20);
                if (i18 != i14) {
                    i17 = unsafe.getInt(obj, i18);
                    i14 = i18;
                }
            } else {
                i10 = (!this.f11779i || iV0 < FieldType.N.a() || iV0 > FieldType.f11592a0.a()) ? 0 : this.f11771a[i15 + 2] & i13;
                i11 = 0;
            }
            long jX = X(iW0);
            switch (iV0) {
                case 0:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.h(iW, 0.0d);
                        i16 += iH;
                    }
                    break;
                case 1:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.p(iW, 0.0f);
                        i16 += iH;
                    }
                    break;
                case 2:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.v(iW, unsafe.getLong(obj, jX));
                        i16 += iH;
                    }
                    break;
                case 3:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.O(iW, unsafe.getLong(obj, jX));
                        i16 += iH;
                    }
                    break;
                case 4:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.t(iW, unsafe.getInt(obj, jX));
                        i16 += iH;
                    }
                    break;
                case 5:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.n(iW, 0L);
                        i16 += iH;
                    }
                    break;
                case 6:
                    if ((i17 & i11) != 0) {
                        iH = CodedOutputStream.l(iW, 0);
                        i16 += iH;
                    }
                    break;
                case 7:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.d(iW, true);
                        i16 += iD;
                    }
                    break;
                case 8:
                    if ((i17 & i11) != 0) {
                        Object object = unsafe.getObject(obj, jX);
                        iD = object instanceof ByteString ? CodedOutputStream.f(iW, (ByteString) object) : CodedOutputStream.J(iW, (String) object);
                        i16 += iD;
                    }
                    break;
                case 9:
                    if ((i17 & i11) != 0) {
                        iD = x0.o(iW, unsafe.getObject(obj, jX), u(i15));
                        i16 += iD;
                    }
                    break;
                case 10:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.f(iW, (ByteString) unsafe.getObject(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 11:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.M(iW, unsafe.getInt(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 12:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.j(iW, unsafe.getInt(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 13:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.B(iW, 0);
                        i16 += iD;
                    }
                    break;
                case 14:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.D(iW, 0L);
                        i16 += iD;
                    }
                    break;
                case 15:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.F(iW, unsafe.getInt(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 16:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.H(iW, unsafe.getLong(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 17:
                    if ((i17 & i11) != 0) {
                        iD = CodedOutputStream.r(iW, (h0) unsafe.getObject(obj, jX), u(i15));
                        i16 += iD;
                    }
                    break;
                case 18:
                    iD = x0.h(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iD;
                    break;
                case 19:
                    z10 = false;
                    iF = x0.f(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 20:
                    z10 = false;
                    iF = x0.m(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 21:
                    z10 = false;
                    iF = x0.x(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 22:
                    z10 = false;
                    iF = x0.k(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 23:
                    z10 = false;
                    iF = x0.h(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 24:
                    z10 = false;
                    iF = x0.f(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 25:
                    z10 = false;
                    iF = x0.a(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 26:
                    iD = x0.u(iW, (List) unsafe.getObject(obj, jX));
                    i16 += iD;
                    break;
                case 27:
                    iD = x0.p(iW, (List) unsafe.getObject(obj, jX), u(i15));
                    i16 += iD;
                    break;
                case 28:
                    iD = x0.c(iW, (List) unsafe.getObject(obj, jX));
                    i16 += iD;
                    break;
                case 29:
                    iD = x0.v(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iD;
                    break;
                case 30:
                    z10 = false;
                    iF = x0.d(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 31:
                    z10 = false;
                    iF = x0.f(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 32:
                    z10 = false;
                    iF = x0.h(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 33:
                    z10 = false;
                    iF = x0.q(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 34:
                    z10 = false;
                    iF = x0.s(iW, (List) unsafe.getObject(obj, jX), false);
                    i16 += iF;
                    break;
                case 35:
                    i12 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 36:
                    i12 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 37:
                    i12 = x0.n((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 38:
                    i12 = x0.y((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 39:
                    i12 = x0.l((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 40:
                    i12 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 41:
                    i12 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 42:
                    i12 = x0.b((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 43:
                    i12 = x0.w((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 44:
                    i12 = x0.e((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 45:
                    i12 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 46:
                    i12 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 47:
                    i12 = x0.r((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 48:
                    i12 = x0.t((List) unsafe.getObject(obj, jX));
                    if (i12 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i12);
                        i16 += iL + iN + i12;
                    }
                    break;
                case 49:
                    iD = x0.j(iW, (List) unsafe.getObject(obj, jX), u(i15));
                    i16 += iD;
                    break;
                case 50:
                    iD = this.f11787q.f(iW, unsafe.getObject(obj, jX), t(i15));
                    i16 += iD;
                    break;
                case 51:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.h(iW, 0.0d);
                        i16 += iD;
                    }
                    break;
                case 52:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.p(iW, 0.0f);
                        i16 += iD;
                    }
                    break;
                case 53:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.v(iW, c0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 54:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.O(iW, c0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 55:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.t(iW, b0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 56:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.n(iW, 0L);
                        i16 += iD;
                    }
                    break;
                case 57:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.l(iW, 0);
                        i16 += iD;
                    }
                    break;
                case 58:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.d(iW, true);
                        i16 += iD;
                    }
                    break;
                case 59:
                    if (I(obj, iW, i15)) {
                        Object object2 = unsafe.getObject(obj, jX);
                        iD = object2 instanceof ByteString ? CodedOutputStream.f(iW, (ByteString) object2) : CodedOutputStream.J(iW, (String) object2);
                        i16 += iD;
                    }
                    break;
                case 60:
                    if (I(obj, iW, i15)) {
                        iD = x0.o(iW, unsafe.getObject(obj, jX), u(i15));
                        i16 += iD;
                    }
                    break;
                case 61:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.f(iW, (ByteString) unsafe.getObject(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 62:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.M(iW, b0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 63:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.j(iW, b0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 64:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.B(iW, 0);
                        i16 += iD;
                    }
                    break;
                case 65:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.D(iW, 0L);
                        i16 += iD;
                    }
                    break;
                case 66:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.F(iW, b0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 67:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.H(iW, c0(obj, jX));
                        i16 += iD;
                    }
                    break;
                case 68:
                    if (I(obj, iW, i15)) {
                        iD = CodedOutputStream.r(iW, (h0) unsafe.getObject(obj, jX), u(i15));
                        i16 += iD;
                    }
                    break;
                default:
                    break;
            }
            i15 += 3;
            i13 = 1048575;
        }
        int iY = i16 + y(this.f11785o, obj);
        return this.f11776f ? iY + this.f11786p.c(obj).c() : iY;
    }

    private int w0(int i10) {
        return this.f11771a[i10 + 1];
    }

    private int x(Object obj) {
        int iH;
        int i10;
        int iL;
        int iN;
        Unsafe unsafe = f11770s;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f11771a.length; i12 += 3) {
            int iW0 = w0(i12);
            int iV0 = v0(iW0);
            int iW = W(i12);
            long jX = X(iW0);
            int i13 = (iV0 < FieldType.N.a() || iV0 > FieldType.f11592a0.a()) ? 0 : this.f11771a[i12 + 2] & 1048575;
            switch (iV0) {
                case 0:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.h(iW, 0.0d);
                        i11 += iH;
                    }
                    break;
                case 1:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.p(iW, 0.0f);
                        i11 += iH;
                    }
                    break;
                case 2:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.v(iW, e1.A(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 3:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.O(iW, e1.A(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 4:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.t(iW, e1.z(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 5:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.n(iW, 0L);
                        i11 += iH;
                    }
                    break;
                case 6:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.l(iW, 0);
                        i11 += iH;
                    }
                    break;
                case 7:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.d(iW, true);
                        i11 += iH;
                    }
                    break;
                case 8:
                    if (B(obj, i12)) {
                        Object objC = e1.C(obj, jX);
                        iH = objC instanceof ByteString ? CodedOutputStream.f(iW, (ByteString) objC) : CodedOutputStream.J(iW, (String) objC);
                        i11 += iH;
                    }
                    break;
                case 9:
                    if (B(obj, i12)) {
                        iH = x0.o(iW, e1.C(obj, jX), u(i12));
                        i11 += iH;
                    }
                    break;
                case 10:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.f(iW, (ByteString) e1.C(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 11:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.M(iW, e1.z(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 12:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.j(iW, e1.z(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 13:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.B(iW, 0);
                        i11 += iH;
                    }
                    break;
                case 14:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.D(iW, 0L);
                        i11 += iH;
                    }
                    break;
                case 15:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.F(iW, e1.z(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 16:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.H(iW, e1.A(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 17:
                    if (B(obj, i12)) {
                        iH = CodedOutputStream.r(iW, (h0) e1.C(obj, jX), u(i12));
                        i11 += iH;
                    }
                    break;
                case 18:
                    iH = x0.h(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 19:
                    iH = x0.f(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 20:
                    iH = x0.m(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 21:
                    iH = x0.x(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 22:
                    iH = x0.k(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 23:
                    iH = x0.h(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 24:
                    iH = x0.f(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 25:
                    iH = x0.a(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 26:
                    iH = x0.u(iW, K(obj, jX));
                    i11 += iH;
                    break;
                case 27:
                    iH = x0.p(iW, K(obj, jX), u(i12));
                    i11 += iH;
                    break;
                case 28:
                    iH = x0.c(iW, K(obj, jX));
                    i11 += iH;
                    break;
                case 29:
                    iH = x0.v(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 30:
                    iH = x0.d(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 31:
                    iH = x0.f(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 32:
                    iH = x0.h(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 33:
                    iH = x0.q(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 34:
                    iH = x0.s(iW, K(obj, jX), false);
                    i11 += iH;
                    break;
                case 35:
                    i10 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 36:
                    i10 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 37:
                    i10 = x0.n((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 38:
                    i10 = x0.y((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 39:
                    i10 = x0.l((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 40:
                    i10 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 41:
                    i10 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 42:
                    i10 = x0.b((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 43:
                    i10 = x0.w((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 44:
                    i10 = x0.e((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 45:
                    i10 = x0.g((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 46:
                    i10 = x0.i((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 47:
                    i10 = x0.r((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 48:
                    i10 = x0.t((List) unsafe.getObject(obj, jX));
                    if (i10 > 0) {
                        if (this.f11779i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iL = CodedOutputStream.L(iW);
                        iN = CodedOutputStream.N(i10);
                        iH = iL + iN + i10;
                        i11 += iH;
                    }
                    break;
                case 49:
                    iH = x0.j(iW, K(obj, jX), u(i12));
                    i11 += iH;
                    break;
                case 50:
                    iH = this.f11787q.f(iW, e1.C(obj, jX), t(i12));
                    i11 += iH;
                    break;
                case 51:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.h(iW, 0.0d);
                        i11 += iH;
                    }
                    break;
                case 52:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.p(iW, 0.0f);
                        i11 += iH;
                    }
                    break;
                case 53:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.v(iW, c0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 54:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.O(iW, c0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 55:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.t(iW, b0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 56:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.n(iW, 0L);
                        i11 += iH;
                    }
                    break;
                case 57:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.l(iW, 0);
                        i11 += iH;
                    }
                    break;
                case 58:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.d(iW, true);
                        i11 += iH;
                    }
                    break;
                case 59:
                    if (I(obj, iW, i12)) {
                        Object objC2 = e1.C(obj, jX);
                        iH = objC2 instanceof ByteString ? CodedOutputStream.f(iW, (ByteString) objC2) : CodedOutputStream.J(iW, (String) objC2);
                        i11 += iH;
                    }
                    break;
                case 60:
                    if (I(obj, iW, i12)) {
                        iH = x0.o(iW, e1.C(obj, jX), u(i12));
                        i11 += iH;
                    }
                    break;
                case 61:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.f(iW, (ByteString) e1.C(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 62:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.M(iW, b0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 63:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.j(iW, b0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 64:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.B(iW, 0);
                        i11 += iH;
                    }
                    break;
                case 65:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.D(iW, 0L);
                        i11 += iH;
                    }
                    break;
                case 66:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.F(iW, b0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 67:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.H(iW, c0(obj, jX));
                        i11 += iH;
                    }
                    break;
                case 68:
                    if (I(obj, iW, i12)) {
                        iH = CodedOutputStream.r(iW, (h0) e1.C(obj, jX), u(i12));
                        i11 += iH;
                    }
                    break;
            }
        }
        return i11 + y(this.f11785o, obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void x0(Object obj, Writer writer) {
        Iterator itF;
        Map.Entry entry;
        int i10;
        if (this.f11776f) {
            r rVarC = this.f11786p.c(obj);
            if (rVarC.d()) {
                itF = null;
                entry = null;
            } else {
                itF = rVarC.f();
                entry = (Map.Entry) itF.next();
            }
        } else {
            itF = null;
            entry = null;
        }
        int length = this.f11771a.length;
        Unsafe unsafe = f11770s;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iW0 = w0(i13);
            int iW = W(i13);
            int iV0 = v0(iW0);
            if (iV0 <= 17) {
                int i14 = this.f11771a[i13 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i11) {
                    i12 = unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i10 = 1 << (i14 >>> 20);
            } else {
                i10 = 0;
            }
            while (entry != null && this.f11786p.a(entry) <= iW) {
                this.f11786p.j(writer, entry);
                entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
            }
            long jX = X(iW0);
            switch (iV0) {
                case 0:
                    if ((i10 & i12) != 0) {
                        writer.e(iW, o(obj, jX));
                        continue;
                    }
                    break;
                case 1:
                    if ((i10 & i12) != 0) {
                        writer.A(iW, r(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i10 & i12) != 0) {
                        writer.n(iW, unsafe.getLong(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i10 & i12) != 0) {
                        writer.l(iW, unsafe.getLong(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i10 & i12) != 0) {
                        writer.r(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i10 & i12) != 0) {
                        writer.h(iW, unsafe.getLong(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i10 & i12) != 0) {
                        writer.d(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i10 & i12) != 0) {
                        writer.o(iW, l(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i10 & i12) != 0) {
                        B0(iW, unsafe.getObject(obj, jX), writer);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i10 & i12) != 0) {
                        writer.J(iW, unsafe.getObject(obj, jX), u(i13));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i10 & i12) != 0) {
                        writer.O(iW, (ByteString) unsafe.getObject(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i10 & i12) != 0) {
                        writer.b(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i10 & i12) != 0) {
                        writer.D(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i10 & i12) != 0) {
                        writer.p(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i10 & i12) != 0) {
                        writer.u(iW, unsafe.getLong(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i10 & i12) != 0) {
                        writer.H(iW, unsafe.getInt(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i10 & i12) != 0) {
                        writer.z(iW, unsafe.getLong(obj, jX));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i10 & i12) != 0) {
                        writer.L(iW, unsafe.getObject(obj, jX), u(i13));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    x0.O(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 19:
                    x0.S(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 20:
                    x0.V(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 21:
                    x0.d0(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 22:
                    x0.U(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 23:
                    x0.R(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 24:
                    x0.Q(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 25:
                    x0.M(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 26:
                    x0.b0(W(i13), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 27:
                    x0.W(W(i13), (List) unsafe.getObject(obj, jX), writer, u(i13));
                    break;
                case 28:
                    x0.N(W(i13), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 29:
                    x0.c0(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 30:
                    x0.P(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 31:
                    x0.X(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 32:
                    x0.Y(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 33:
                    x0.Z(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 34:
                    x0.a0(W(i13), (List) unsafe.getObject(obj, jX), writer, false);
                    continue;
                    break;
                case 35:
                    x0.O(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 36:
                    x0.S(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 37:
                    x0.V(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 38:
                    x0.d0(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 39:
                    x0.U(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 40:
                    x0.R(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 41:
                    x0.Q(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 42:
                    x0.M(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 43:
                    x0.c0(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 44:
                    x0.P(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 45:
                    x0.X(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 46:
                    x0.Y(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 47:
                    x0.Z(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 48:
                    x0.a0(W(i13), (List) unsafe.getObject(obj, jX), writer, true);
                    break;
                case 49:
                    x0.T(W(i13), (List) unsafe.getObject(obj, jX), writer, u(i13));
                    break;
                case 50:
                    A0(writer, iW, unsafe.getObject(obj, jX), i13);
                    break;
                case 51:
                    if (I(obj, iW, i13)) {
                        writer.e(iW, Z(obj, jX));
                    }
                    break;
                case 52:
                    if (I(obj, iW, i13)) {
                        writer.A(iW, a0(obj, jX));
                    }
                    break;
                case 53:
                    if (I(obj, iW, i13)) {
                        writer.n(iW, c0(obj, jX));
                    }
                    break;
                case 54:
                    if (I(obj, iW, i13)) {
                        writer.l(iW, c0(obj, jX));
                    }
                    break;
                case 55:
                    if (I(obj, iW, i13)) {
                        writer.r(iW, b0(obj, jX));
                    }
                    break;
                case 56:
                    if (I(obj, iW, i13)) {
                        writer.h(iW, c0(obj, jX));
                    }
                    break;
                case 57:
                    if (I(obj, iW, i13)) {
                        writer.d(iW, b0(obj, jX));
                    }
                    break;
                case 58:
                    if (I(obj, iW, i13)) {
                        writer.o(iW, Y(obj, jX));
                    }
                    break;
                case 59:
                    if (I(obj, iW, i13)) {
                        B0(iW, unsafe.getObject(obj, jX), writer);
                    }
                    break;
                case 60:
                    if (I(obj, iW, i13)) {
                        writer.J(iW, unsafe.getObject(obj, jX), u(i13));
                    }
                    break;
                case 61:
                    if (I(obj, iW, i13)) {
                        writer.O(iW, (ByteString) unsafe.getObject(obj, jX));
                    }
                    break;
                case 62:
                    if (I(obj, iW, i13)) {
                        writer.b(iW, b0(obj, jX));
                    }
                    break;
                case 63:
                    if (I(obj, iW, i13)) {
                        writer.D(iW, b0(obj, jX));
                    }
                    break;
                case 64:
                    if (I(obj, iW, i13)) {
                        writer.p(iW, b0(obj, jX));
                    }
                    break;
                case 65:
                    if (I(obj, iW, i13)) {
                        writer.u(iW, c0(obj, jX));
                    }
                    break;
                case 66:
                    if (I(obj, iW, i13)) {
                        writer.H(iW, b0(obj, jX));
                    }
                    break;
                case 67:
                    if (I(obj, iW, i13)) {
                        writer.z(iW, c0(obj, jX));
                    }
                    break;
                case 68:
                    if (I(obj, iW, i13)) {
                        writer.L(iW, unsafe.getObject(obj, jX), u(i13));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11786p.j(writer, entry);
            entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
        }
        C0(this.f11785o, obj, writer);
    }

    private int y(a1 a1Var, Object obj) {
        return a1Var.h(a1Var.g(obj));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void y0(Object obj, Writer writer) {
        Iterator itF;
        Map.Entry entry;
        if (this.f11776f) {
            r rVarC = this.f11786p.c(obj);
            if (rVarC.d()) {
                itF = null;
                entry = null;
            } else {
                itF = rVarC.f();
                entry = (Map.Entry) itF.next();
            }
        } else {
            itF = null;
            entry = null;
        }
        int length = this.f11771a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iW0 = w0(i10);
            int iW = W(i10);
            while (entry != null && this.f11786p.a(entry) <= iW) {
                this.f11786p.j(writer, entry);
                entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
            }
            switch (v0(iW0)) {
                case 0:
                    if (B(obj, i10)) {
                        writer.e(iW, o(obj, X(iW0)));
                    }
                    break;
                case 1:
                    if (B(obj, i10)) {
                        writer.A(iW, r(obj, X(iW0)));
                    }
                    break;
                case 2:
                    if (B(obj, i10)) {
                        writer.n(iW, L(obj, X(iW0)));
                    }
                    break;
                case 3:
                    if (B(obj, i10)) {
                        writer.l(iW, L(obj, X(iW0)));
                    }
                    break;
                case 4:
                    if (B(obj, i10)) {
                        writer.r(iW, z(obj, X(iW0)));
                    }
                    break;
                case 5:
                    if (B(obj, i10)) {
                        writer.h(iW, L(obj, X(iW0)));
                    }
                    break;
                case 6:
                    if (B(obj, i10)) {
                        writer.d(iW, z(obj, X(iW0)));
                    }
                    break;
                case 7:
                    if (B(obj, i10)) {
                        writer.o(iW, l(obj, X(iW0)));
                    }
                    break;
                case 8:
                    if (B(obj, i10)) {
                        B0(iW, e1.C(obj, X(iW0)), writer);
                    }
                    break;
                case 9:
                    if (B(obj, i10)) {
                        writer.J(iW, e1.C(obj, X(iW0)), u(i10));
                    }
                    break;
                case 10:
                    if (B(obj, i10)) {
                        writer.O(iW, (ByteString) e1.C(obj, X(iW0)));
                    }
                    break;
                case 11:
                    if (B(obj, i10)) {
                        writer.b(iW, z(obj, X(iW0)));
                    }
                    break;
                case 12:
                    if (B(obj, i10)) {
                        writer.D(iW, z(obj, X(iW0)));
                    }
                    break;
                case 13:
                    if (B(obj, i10)) {
                        writer.p(iW, z(obj, X(iW0)));
                    }
                    break;
                case 14:
                    if (B(obj, i10)) {
                        writer.u(iW, L(obj, X(iW0)));
                    }
                    break;
                case 15:
                    if (B(obj, i10)) {
                        writer.H(iW, z(obj, X(iW0)));
                    }
                    break;
                case 16:
                    if (B(obj, i10)) {
                        writer.z(iW, L(obj, X(iW0)));
                    }
                    break;
                case 17:
                    if (B(obj, i10)) {
                        writer.L(iW, e1.C(obj, X(iW0)), u(i10));
                    }
                    break;
                case 18:
                    x0.O(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 19:
                    x0.S(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 20:
                    x0.V(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 21:
                    x0.d0(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 22:
                    x0.U(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 23:
                    x0.R(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 24:
                    x0.Q(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 25:
                    x0.M(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 26:
                    x0.b0(W(i10), (List) e1.C(obj, X(iW0)), writer);
                    break;
                case 27:
                    x0.W(W(i10), (List) e1.C(obj, X(iW0)), writer, u(i10));
                    break;
                case 28:
                    x0.N(W(i10), (List) e1.C(obj, X(iW0)), writer);
                    break;
                case 29:
                    x0.c0(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 30:
                    x0.P(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 31:
                    x0.X(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 32:
                    x0.Y(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 33:
                    x0.Z(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 34:
                    x0.a0(W(i10), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 35:
                    x0.O(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 36:
                    x0.S(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 37:
                    x0.V(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 38:
                    x0.d0(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 39:
                    x0.U(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 40:
                    x0.R(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 41:
                    x0.Q(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 42:
                    x0.M(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 43:
                    x0.c0(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 44:
                    x0.P(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 45:
                    x0.X(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 46:
                    x0.Y(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 47:
                    x0.Z(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 48:
                    x0.a0(W(i10), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 49:
                    x0.T(W(i10), (List) e1.C(obj, X(iW0)), writer, u(i10));
                    break;
                case 50:
                    A0(writer, iW, e1.C(obj, X(iW0)), i10);
                    break;
                case 51:
                    if (I(obj, iW, i10)) {
                        writer.e(iW, Z(obj, X(iW0)));
                    }
                    break;
                case 52:
                    if (I(obj, iW, i10)) {
                        writer.A(iW, a0(obj, X(iW0)));
                    }
                    break;
                case 53:
                    if (I(obj, iW, i10)) {
                        writer.n(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 54:
                    if (I(obj, iW, i10)) {
                        writer.l(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 55:
                    if (I(obj, iW, i10)) {
                        writer.r(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 56:
                    if (I(obj, iW, i10)) {
                        writer.h(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 57:
                    if (I(obj, iW, i10)) {
                        writer.d(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 58:
                    if (I(obj, iW, i10)) {
                        writer.o(iW, Y(obj, X(iW0)));
                    }
                    break;
                case 59:
                    if (I(obj, iW, i10)) {
                        B0(iW, e1.C(obj, X(iW0)), writer);
                    }
                    break;
                case 60:
                    if (I(obj, iW, i10)) {
                        writer.J(iW, e1.C(obj, X(iW0)), u(i10));
                    }
                    break;
                case 61:
                    if (I(obj, iW, i10)) {
                        writer.O(iW, (ByteString) e1.C(obj, X(iW0)));
                    }
                    break;
                case 62:
                    if (I(obj, iW, i10)) {
                        writer.b(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 63:
                    if (I(obj, iW, i10)) {
                        writer.D(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 64:
                    if (I(obj, iW, i10)) {
                        writer.p(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 65:
                    if (I(obj, iW, i10)) {
                        writer.u(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 66:
                    if (I(obj, iW, i10)) {
                        writer.H(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 67:
                    if (I(obj, iW, i10)) {
                        writer.z(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 68:
                    if (I(obj, iW, i10)) {
                        writer.L(iW, e1.C(obj, X(iW0)), u(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11786p.j(writer, entry);
            entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
        }
        C0(this.f11785o, obj, writer);
    }

    private static int z(Object obj, long j10) {
        return e1.z(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void z0(Object obj, Writer writer) {
        Iterator itA;
        Map.Entry entry;
        C0(this.f11785o, obj, writer);
        if (this.f11776f) {
            r rVarC = this.f11786p.c(obj);
            if (rVarC.d()) {
                itA = null;
                entry = null;
            } else {
                itA = rVarC.a();
                entry = (Map.Entry) itA.next();
            }
        } else {
            itA = null;
            entry = null;
        }
        for (int length = this.f11771a.length - 3; length >= 0; length -= 3) {
            int iW0 = w0(length);
            int iW = W(length);
            while (entry != null && this.f11786p.a(entry) > iW) {
                this.f11786p.j(writer, entry);
                entry = itA.hasNext() ? (Map.Entry) itA.next() : null;
            }
            switch (v0(iW0)) {
                case 0:
                    if (B(obj, length)) {
                        writer.e(iW, o(obj, X(iW0)));
                    }
                    break;
                case 1:
                    if (B(obj, length)) {
                        writer.A(iW, r(obj, X(iW0)));
                    }
                    break;
                case 2:
                    if (B(obj, length)) {
                        writer.n(iW, L(obj, X(iW0)));
                    }
                    break;
                case 3:
                    if (B(obj, length)) {
                        writer.l(iW, L(obj, X(iW0)));
                    }
                    break;
                case 4:
                    if (B(obj, length)) {
                        writer.r(iW, z(obj, X(iW0)));
                    }
                    break;
                case 5:
                    if (B(obj, length)) {
                        writer.h(iW, L(obj, X(iW0)));
                    }
                    break;
                case 6:
                    if (B(obj, length)) {
                        writer.d(iW, z(obj, X(iW0)));
                    }
                    break;
                case 7:
                    if (B(obj, length)) {
                        writer.o(iW, l(obj, X(iW0)));
                    }
                    break;
                case 8:
                    if (B(obj, length)) {
                        B0(iW, e1.C(obj, X(iW0)), writer);
                    }
                    break;
                case 9:
                    if (B(obj, length)) {
                        writer.J(iW, e1.C(obj, X(iW0)), u(length));
                    }
                    break;
                case 10:
                    if (B(obj, length)) {
                        writer.O(iW, (ByteString) e1.C(obj, X(iW0)));
                    }
                    break;
                case 11:
                    if (B(obj, length)) {
                        writer.b(iW, z(obj, X(iW0)));
                    }
                    break;
                case 12:
                    if (B(obj, length)) {
                        writer.D(iW, z(obj, X(iW0)));
                    }
                    break;
                case 13:
                    if (B(obj, length)) {
                        writer.p(iW, z(obj, X(iW0)));
                    }
                    break;
                case 14:
                    if (B(obj, length)) {
                        writer.u(iW, L(obj, X(iW0)));
                    }
                    break;
                case 15:
                    if (B(obj, length)) {
                        writer.H(iW, z(obj, X(iW0)));
                    }
                    break;
                case 16:
                    if (B(obj, length)) {
                        writer.z(iW, L(obj, X(iW0)));
                    }
                    break;
                case 17:
                    if (B(obj, length)) {
                        writer.L(iW, e1.C(obj, X(iW0)), u(length));
                    }
                    break;
                case 18:
                    x0.O(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 19:
                    x0.S(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 20:
                    x0.V(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 21:
                    x0.d0(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 22:
                    x0.U(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 23:
                    x0.R(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 24:
                    x0.Q(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 25:
                    x0.M(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 26:
                    x0.b0(W(length), (List) e1.C(obj, X(iW0)), writer);
                    break;
                case 27:
                    x0.W(W(length), (List) e1.C(obj, X(iW0)), writer, u(length));
                    break;
                case 28:
                    x0.N(W(length), (List) e1.C(obj, X(iW0)), writer);
                    break;
                case 29:
                    x0.c0(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 30:
                    x0.P(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 31:
                    x0.X(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 32:
                    x0.Y(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 33:
                    x0.Z(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 34:
                    x0.a0(W(length), (List) e1.C(obj, X(iW0)), writer, false);
                    break;
                case 35:
                    x0.O(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 36:
                    x0.S(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 37:
                    x0.V(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 38:
                    x0.d0(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 39:
                    x0.U(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 40:
                    x0.R(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 41:
                    x0.Q(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 42:
                    x0.M(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 43:
                    x0.c0(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 44:
                    x0.P(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 45:
                    x0.X(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 46:
                    x0.Y(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 47:
                    x0.Z(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 48:
                    x0.a0(W(length), (List) e1.C(obj, X(iW0)), writer, true);
                    break;
                case 49:
                    x0.T(W(length), (List) e1.C(obj, X(iW0)), writer, u(length));
                    break;
                case 50:
                    A0(writer, iW, e1.C(obj, X(iW0)), length);
                    break;
                case 51:
                    if (I(obj, iW, length)) {
                        writer.e(iW, Z(obj, X(iW0)));
                    }
                    break;
                case 52:
                    if (I(obj, iW, length)) {
                        writer.A(iW, a0(obj, X(iW0)));
                    }
                    break;
                case 53:
                    if (I(obj, iW, length)) {
                        writer.n(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 54:
                    if (I(obj, iW, length)) {
                        writer.l(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 55:
                    if (I(obj, iW, length)) {
                        writer.r(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 56:
                    if (I(obj, iW, length)) {
                        writer.h(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 57:
                    if (I(obj, iW, length)) {
                        writer.d(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 58:
                    if (I(obj, iW, length)) {
                        writer.o(iW, Y(obj, X(iW0)));
                    }
                    break;
                case 59:
                    if (I(obj, iW, length)) {
                        B0(iW, e1.C(obj, X(iW0)), writer);
                    }
                    break;
                case 60:
                    if (I(obj, iW, length)) {
                        writer.J(iW, e1.C(obj, X(iW0)), u(length));
                    }
                    break;
                case 61:
                    if (I(obj, iW, length)) {
                        writer.O(iW, (ByteString) e1.C(obj, X(iW0)));
                    }
                    break;
                case 62:
                    if (I(obj, iW, length)) {
                        writer.b(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 63:
                    if (I(obj, iW, length)) {
                        writer.D(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 64:
                    if (I(obj, iW, length)) {
                        writer.p(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 65:
                    if (I(obj, iW, length)) {
                        writer.u(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 66:
                    if (I(obj, iW, length)) {
                        writer.H(iW, b0(obj, X(iW0)));
                    }
                    break;
                case 67:
                    if (I(obj, iW, length)) {
                        writer.z(iW, c0(obj, X(iW0)));
                    }
                    break;
                case 68:
                    if (I(obj, iW, length)) {
                        writer.L(iW, e1.C(obj, X(iW0)), u(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11786p.j(writer, entry);
            entry = itA.hasNext() ? (Map.Entry) itA.next() : null;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void a(Object obj, Object obj2) {
        m(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f11771a.length; i10 += 3) {
            Q(obj, obj2, i10);
        }
        x0.F(this.f11785o, obj, obj2);
        if (this.f11776f) {
            x0.D(this.f11786p, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void b(Object obj) {
        if (G(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.j();
                generatedMessageLite.i();
                generatedMessageLite.B();
            }
            int length = this.f11771a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iW0 = w0(i10);
                long jX = X(iW0);
                int iV0 = v0(iW0);
                if (iV0 != 9) {
                    switch (iV0) {
                        case 17:
                            if (B(obj, i10)) {
                                u(i10).b(f11770s.getObject(obj, jX));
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
                            this.f11784n.c(obj, jX);
                            break;
                        case 50:
                            Unsafe unsafe = f11770s;
                            Object object = unsafe.getObject(obj, jX);
                            if (object != null) {
                                unsafe.putObject(obj, jX, this.f11787q.b(object));
                            }
                            break;
                    }
                } else if (B(obj, i10)) {
                    u(i10).b(f11770s.getObject(obj, jX));
                }
            }
            this.f11785o.j(obj);
            if (this.f11776f) {
                this.f11786p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f11781k) {
            int i15 = this.f11780j[i13];
            int iW = W(i15);
            int iW0 = w0(i15);
            int i16 = this.f11771a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f11770s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            Object obj2 = obj;
            if (J(iW0) && !C(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iV0 = v0(iW0);
            if (iV0 == 9 || iV0 == 17) {
                if (C(obj2, i15, i10, i11, i18) && !D(obj2, iW0, u(i15))) {
                    return false;
                }
            } else if (iV0 == 27) {
                if (!E(obj2, iW0, i15)) {
                    return false;
                }
            } else if (iV0 == 60 || iV0 == 68) {
                if (I(obj2, iW, i15) && !D(obj2, iW0, u(i15))) {
                    return false;
                }
            } else if (iV0 != 49) {
                if (iV0 == 50 && !F(obj2, iW0, i15)) {
                    return false;
                }
            } else if (!E(obj2, iW0, i15)) {
                return false;
            }
            i13++;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        return !this.f11776f || this.f11786p.c(obj).e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public boolean d(Object obj, Object obj2) {
        int length = this.f11771a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!p(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f11785o.g(obj).equals(this.f11785o.g(obj2))) {
            return false;
        }
        if (this.f11776f) {
            return this.f11786p.c(obj).equals(this.f11786p.c(obj2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public int e(Object obj) {
        return this.f11778h ? x(obj) : w(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public Object f() {
        return this.f11783m.a(this.f11775e);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11861. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    int f0(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.google.crypto.tink.shaded.protobuf.e.a r32) {
        /*
            Method dump skipped, instruction units count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.k0.f0(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$a):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f11771a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iW0 = w0(i12);
            int iW = W(i12);
            long jX = X(iW0);
            int iHashCode = 37;
            switch (v0(iW0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = v.f(Double.doubleToLongBits(e1.x(obj, jX)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(e1.y(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = v.f(e1.A(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = v.f(e1.A(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = v.f(e1.A(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = v.c(e1.r(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) e1.C(obj, jX)).hashCode();
                    i11 = i10 + iF;
                    break;
                case 9:
                    Object objC = e1.C(obj, jX);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iF = e1.C(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = v.f(e1.A(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = e1.z(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = v.f(e1.A(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objC2 = e1.C(obj, jX);
                    if (objC2 != null) {
                        iHashCode = objC2.hashCode();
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
                    iF = e1.C(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = e1.C(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(Double.doubleToLongBits(Z(obj, jX)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(a0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.c(Y(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) e1.C(obj, jX)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = e1.C(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = e1.C(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (I(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = e1.C(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f11785o.g(obj).hashCode();
        return this.f11776f ? (iHashCode2 * 53) + this.f11786p.c(obj).hashCode() : iHashCode2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void h(Object obj, byte[] bArr, int i10, int i11, e.a aVar) throws InvalidProtocolBufferException {
        if (this.f11778h) {
            g0(obj, bArr, i10, i11, aVar);
        } else {
            f0(obj, bArr, i10, i11, 0, aVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void i(Object obj, Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            z0(obj, writer);
        } else if (this.f11778h) {
            y0(obj, writer);
        } else {
            x0(obj, writer);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void j(Object obj, u0 u0Var, n nVar) throws Throwable {
        nVar.getClass();
        m(obj);
        M(this.f11785o, this.f11786p, obj, u0Var, nVar);
    }
}
