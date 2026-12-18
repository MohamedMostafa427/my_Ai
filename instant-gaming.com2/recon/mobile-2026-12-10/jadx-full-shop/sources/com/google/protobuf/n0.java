package com.google.protobuf;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class n0 implements y0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f12752r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f12753s = i1.H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f12754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f12755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f12758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProtoSyntax f12761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f12762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f12763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f12764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f12765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p0 f12766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b0 f12767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e1 f12768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o f12769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f0 f12770q;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12771a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f12771a = iArr;
            try {
                iArr[WireFormat.FieldType.f12580l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12771a[WireFormat.FieldType.f12584p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12771a[WireFormat.FieldType.f12573a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12771a[WireFormat.FieldType.f12579k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12771a[WireFormat.FieldType.f12587s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12771a[WireFormat.FieldType.f12578j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12771a[WireFormat.FieldType.f12588t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12771a[WireFormat.FieldType.f12574c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12771a[WireFormat.FieldType.f12586r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12771a[WireFormat.FieldType.f12577i.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12771a[WireFormat.FieldType.f12585q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12771a[WireFormat.FieldType.f12575e.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12771a[WireFormat.FieldType.f12576h.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12771a[WireFormat.FieldType.f12583o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12771a[WireFormat.FieldType.f12589u.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f12771a[WireFormat.FieldType.f12590v.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f12771a[WireFormat.FieldType.f12581m.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private n0(int[] iArr, Object[] objArr, int i10, int i11, k0 k0Var, ProtoSyntax protoSyntax, boolean z10, int[] iArr2, int i12, int i13, p0 p0Var, b0 b0Var, e1 e1Var, o oVar, f0 f0Var) {
        this.f12754a = iArr;
        this.f12755b = objArr;
        this.f12756c = i10;
        this.f12757d = i11;
        this.f12760g = k0Var instanceof GeneratedMessageLite;
        this.f12761h = protoSyntax;
        this.f12759f = oVar != null && oVar.e(k0Var);
        this.f12762i = z10;
        this.f12763j = iArr2;
        this.f12764k = i12;
        this.f12765l = i13;
        this.f12766m = p0Var;
        this.f12767n = b0Var;
        this.f12768o = e1Var;
        this.f12769p = oVar;
        this.f12758e = k0Var;
        this.f12770q = f0Var;
    }

    private static boolean A(int i10) {
        return (i10 & 536870912) != 0;
    }

    private void A0(e1 e1Var, Object obj, Writer writer) {
        e1Var.t(e1Var.g(obj), writer);
    }

    private boolean B(Object obj, int i10) {
        boolean zEquals;
        int iJ0 = j0(i10);
        long j10 = 1048575 & iJ0;
        if (j10 != 1048575) {
            return (i1.C(obj, j10) & (1 << (iJ0 >>> 20))) != 0;
        }
        int iV0 = v0(i10);
        long jX = X(iV0);
        switch (u0(iV0)) {
            case 0:
                return Double.doubleToRawLongBits(i1.A(obj, jX)) != 0;
            case 1:
                return Float.floatToRawIntBits(i1.B(obj, jX)) != 0;
            case 2:
                return i1.E(obj, jX) != 0;
            case 3:
                return i1.E(obj, jX) != 0;
            case 4:
                return i1.C(obj, jX) != 0;
            case 5:
                return i1.E(obj, jX) != 0;
            case 6:
                return i1.C(obj, jX) != 0;
            case 7:
                return i1.t(obj, jX);
            case 8:
                Object objG = i1.G(obj, jX);
                if (objG instanceof String) {
                    zEquals = ((String) objG).isEmpty();
                } else {
                    if (!(objG instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.f12478a.equals(objG);
                }
                break;
            case 9:
                return i1.G(obj, jX) != null;
            case 10:
                zEquals = ByteString.f12478a.equals(i1.G(obj, jX));
                break;
            case 11:
                return i1.C(obj, jX) != 0;
            case 12:
                return i1.C(obj, jX) != 0;
            case 13:
                return i1.C(obj, jX) != 0;
            case 14:
                return i1.E(obj, jX) != 0;
            case 15:
                return i1.C(obj, jX) != 0;
            case 16:
                return i1.E(obj, jX) != 0;
            case 17:
                return i1.G(obj, jX) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean C(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return B(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean D(Object obj, int i10, y0 y0Var) {
        return y0Var.c(i1.G(obj, X(i10)));
    }

    private static boolean E(int i10) {
        return (i10 & RecyclerView.UNDEFINED_DURATION) != 0;
    }

    private boolean F(Object obj, int i10, int i11) {
        List list = (List) i1.G(obj, X(i10));
        if (list.isEmpty()) {
            return true;
        }
        y0 y0VarW = w(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!y0VarW.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    private boolean G(Object obj, int i10, int i11) {
        Map mapH = this.f12770q.h(i1.G(obj, X(i10)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.f12770q.c(v(i11)).f12657c.a() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        y0 y0VarC = null;
        for (Object obj2 : mapH.values()) {
            if (y0VarC == null) {
                y0VarC = u0.a().c(obj2.getClass());
            }
            if (!y0VarC.c(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean I(Object obj, Object obj2, int i10) {
        long jJ0 = j0(i10) & 1048575;
        return i1.C(obj, jJ0) == i1.C(obj2, jJ0);
    }

    private boolean J(Object obj, int i10, int i11) {
        return i1.C(obj, (long) (j0(i11) & 1048575)) == i10;
    }

    private static boolean K(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static long L(Object obj, long j10) {
        return i1.E(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:241:0x06f7 A[Catch: all -> 0x0718, TRY_LEAVE, TryCatch #27 {all -> 0x0718, blocks: (B:239:0x06f1, B:241:0x06f7, B:252:0x071c, B:253:0x0721), top: B:296:0x06f1 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0704 A[LOOP:2: B:244:0x0700->B:246:0x0704, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x071a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x071c A[Catch: all -> 0x0718, TRY_ENTER, TryCatch #27 {all -> 0x0718, blocks: (B:239:0x06f1, B:241:0x06f7, B:252:0x071c, B:253:0x0721), top: B:296:0x06f1 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x072f A[LOOP:3: B:256:0x072b->B:258:0x072f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:268:0x0752 A[LOOP:4: B:266:0x074e->B:268:0x0752, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x0765  */
    /* JADX WARN: Code duplicated, block: B:328:0x06fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0728 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:? A[RETURN, SYNTHETIC] */
    private void M(e1 e1Var, o oVar, Object obj, x0 x0Var, n nVar) throws Throwable {
        Object obj2;
        int i10;
        Object objR;
        e1 e1Var2;
        n0 n0Var;
        Object obj3;
        Object objF;
        e1 e1Var3;
        o oVar2;
        Object objB;
        e1 e1Var4;
        int i11;
        Object objR2;
        int i12;
        x0 x0Var2;
        n0 n0Var2;
        Object obj4;
        Object obj5;
        n0 n0Var3 = this;
        n nVar2 = nVar;
        r rVarD = null;
        Object objG = null;
        while (true) {
            try {
                int iW = x0Var.w();
                int iH0 = n0Var3.h0(iW);
                if (iH0 >= 0) {
                    obj3 = obj;
                    nVar = nVar2;
                    objF = objG;
                    e1Var3 = e1Var;
                    x0 x0Var3 = x0Var;
                    try {
                        int iV0 = n0Var3.v0(iH0);
                        try {
                            switch (u0(iV0)) {
                                case 0:
                                    i1.R(obj3, X(iV0), x0Var3.readDouble());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 1:
                                    i1.S(obj3, X(iV0), x0Var3.readFloat());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 2:
                                    i1.U(obj3, X(iV0), x0Var3.G());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 3:
                                    i1.U(obj3, X(iV0), x0Var3.c());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 4:
                                    i1.T(obj3, X(iV0), x0Var3.B());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 5:
                                    i1.U(obj3, X(iV0), x0Var3.d());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 6:
                                    i1.T(obj3, X(iV0), x0Var3.h());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 7:
                                    i1.L(obj3, X(iV0), x0Var3.i());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 8:
                                    n0Var3.m0(obj3, iV0, x0Var3);
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 9:
                                    k0 k0Var = (k0) n0Var3.R(obj3, iH0);
                                    x0Var3.O(k0Var, n0Var3.w(iH0), nVar);
                                    n0Var3.s0(obj3, iH0, k0Var);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 10:
                                    i1.V(obj3, X(iV0), x0Var3.z());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 11:
                                    i1.T(obj3, X(iV0), x0Var3.l());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 12:
                                    int iQ = x0Var3.q();
                                    v.e eVarU = n0Var3.u(iH0);
                                    if (eVarU == null || eVarU.isInRange(iQ)) {
                                        i1.T(obj3, X(iV0), iQ);
                                        n0Var3.p0(obj3, iH0);
                                        objG = objF;
                                    } else {
                                        objG = a1.J(obj3, iW, iQ, objF, e1Var3);
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 13:
                                    i1.T(obj3, X(iV0), x0Var3.D());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 14:
                                    i1.U(obj3, X(iV0), x0Var3.j());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 15:
                                    i1.T(obj3, X(iV0), x0Var3.s());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 16:
                                    i1.U(obj3, X(iV0), x0Var3.t());
                                    n0Var3.p0(obj3, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 17:
                                    k0 k0Var2 = (k0) n0Var3.R(obj3, iH0);
                                    x0Var3.L(k0Var2, n0Var3.w(iH0), nVar);
                                    n0Var3.s0(obj3, iH0, k0Var2);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 18:
                                    x0Var3.F(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 19:
                                    x0Var3.A(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 20:
                                    x0Var3.m(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 21:
                                    x0Var3.k(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 22:
                                    x0Var3.o(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 23:
                                    x0Var3.I(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 24:
                                    x0Var3.r(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 25:
                                    x0Var3.u(n0Var3.f12767n.e(obj3, X(iV0)));
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 26:
                                    n0Var3.n0(obj3, iV0, x0Var3);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 27:
                                    e1Var = e1Var3;
                                    obj2 = obj3;
                                    n0 n0Var4 = n0Var3;
                                    try {
                                        nVar = nVar;
                                        try {
                                            n0Var3.l0(obj2, iV0, x0Var3, n0Var4.w(iH0), nVar);
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            objG = objF;
                                            try {
                                                if (e1Var.q(x0Var3)) {
                                                    if (objG == null) {
                                                        objG = e1Var.f(obj2);
                                                    }
                                                    if (!e1Var.m(objG, x0Var3, 0)) {
                                                        objR2 = objG;
                                                        for (i11 = n0Var3.f12764k; i11 < n0Var3.f12765l; i11++) {
                                                            objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                        }
                                                        if (objR2 == null) {
                                                            return;
                                                        }
                                                        e1Var.o(obj2, objR2);
                                                        return;
                                                    }
                                                } else if (!x0Var3.C()) {
                                                    objR2 = objG;
                                                    for (i12 = n0Var3.f12764k; i12 < n0Var3.f12765l; i12++) {
                                                        objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                                    }
                                                    if (objR2 == null) {
                                                        return;
                                                    }
                                                    e1Var.o(obj2, objR2);
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        nVar = nVar;
                                        n0Var3 = n0Var4;
                                        x0Var3 = x0Var3;
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 28:
                                    x0Var2 = x0Var3;
                                    n0Var2 = n0Var3;
                                    x0Var2.E(n0Var2.f12767n.e(obj3, X(iV0)));
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 29:
                                    x0Var2 = x0Var3;
                                    e1Var = e1Var3;
                                    obj2 = obj3;
                                    n0Var2 = n0Var3;
                                    try {
                                        try {
                                            x0Var2.g(n0Var2.f12767n.e(obj2, X(iV0)));
                                            n0Var3 = n0Var2;
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                            n0Var3 = n0Var2;
                                            objG = objF;
                                            x0Var3 = x0Var2;
                                            if (e1Var.q(x0Var3)) {
                                                if (objG == null) {
                                                    objG = e1Var.f(obj2);
                                                }
                                                if (!e1Var.m(objG, x0Var3, 0)) {
                                                    objR2 = objG;
                                                    while (i11 < n0Var3.f12765l) {
                                                        objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                    }
                                                    if (objR2 == null) {
                                                        return;
                                                    }
                                                    e1Var.o(obj2, objR2);
                                                    return;
                                                }
                                            } else if (!x0Var3.C()) {
                                                objR2 = objG;
                                                while (i12 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        }
                                        nVar2 = nVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    n0Var2 = n0Var3;
                                    obj2 = obj3;
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    try {
                                        List listE = n0Var2.f12767n.e(obj2, X(iV0));
                                        x0Var2.p(listE);
                                        obj4 = obj2;
                                        try {
                                            objG = a1.A(obj4, iW, listE, n0Var2.u(iH0), objG, e1Var);
                                            nVar = nVar;
                                            n0Var3 = n0Var2;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                            e1Var = e1Var;
                                            obj2 = obj4;
                                            n0Var3 = n0Var2;
                                            x0Var3 = x0Var2;
                                            if (e1Var.q(x0Var3)) {
                                                if (objG == null) {
                                                    objG = e1Var.f(obj2);
                                                }
                                                if (!e1Var.m(objG, x0Var3, 0)) {
                                                    objR2 = objG;
                                                    while (i11 < n0Var3.f12765l) {
                                                        objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                    }
                                                    if (objR2 == null) {
                                                        return;
                                                    }
                                                    e1Var.o(obj2, objR2);
                                                    return;
                                                }
                                            } else if (!x0Var3.C()) {
                                                objR2 = objG;
                                                while (i12 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = obj4;
                                            e1Var = e1Var;
                                            n0Var3 = n0Var2;
                                            i10 = n0Var3.f12764k;
                                            objR = objG;
                                            while (i10 < n0Var3.f12765l) {
                                                objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                                i10++;
                                                n0Var3 = this;
                                            }
                                            e1Var2 = e1Var;
                                            if (objR != null) {
                                                e1Var2.o(obj2, objR);
                                            }
                                            throw th;
                                        }
                                        break;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                        n0Var3 = n0Var2;
                                        x0Var3 = x0Var2;
                                        if (e1Var.q(x0Var3)) {
                                            if (objG == null) {
                                                objG = e1Var.f(obj2);
                                            }
                                            if (!e1Var.m(objG, x0Var3, 0)) {
                                                objR2 = objG;
                                                while (i11 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } else if (!x0Var3.C()) {
                                            objR2 = objG;
                                            while (i12 < n0Var3.f12765l) {
                                                objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            e1Var.o(obj2, objR2);
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        e1Var = e1Var;
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 31:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.e(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 32:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.n(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 33:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.b(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 34:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.f(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 35:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.F(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 36:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.A(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 37:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.m(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 38:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.k(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 39:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.o(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 40:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.I(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 41:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.r(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 42:
                                    x0Var2 = x0Var3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    x0Var2.u(n0Var2.f12767n.e(obj3, X(iV0)));
                                    objF = objG;
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 43:
                                    x0Var2 = x0Var3;
                                    obj2 = obj3;
                                    objG = objF;
                                    n0Var2 = n0Var3;
                                    try {
                                        x0Var2.g(n0Var2.f12767n.e(obj2, X(iV0)));
                                        objF = objG;
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        n0Var3 = n0Var2;
                                        x0Var3 = x0Var2;
                                        if (e1Var.q(x0Var3)) {
                                            if (objG == null) {
                                                objG = e1Var.f(obj2);
                                            }
                                            if (!e1Var.m(objG, x0Var3, 0)) {
                                                objR2 = objG;
                                                while (i11 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } else if (!x0Var3.C()) {
                                            objR2 = objG;
                                            while (i12 < n0Var3.f12765l) {
                                                objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            e1Var.o(obj2, objR2);
                                            return;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        e1Var = e1Var;
                                        n0Var3 = n0Var2;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 44:
                                    n0Var2 = n0Var3;
                                    obj4 = obj3;
                                    x0Var2 = x0Var3;
                                    try {
                                        List listE2 = n0Var2.f12767n.e(obj4, X(iV0));
                                        x0Var2.p(listE2);
                                        objG = objF;
                                        try {
                                            objG = a1.A(obj4, iW, listE2, n0Var2.u(iH0), objG, e1Var3);
                                            nVar = nVar;
                                            n0Var3 = n0Var2;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            e1Var = e1Var;
                                            obj2 = obj4;
                                            n0Var3 = n0Var2;
                                            x0Var3 = x0Var2;
                                            if (e1Var.q(x0Var3)) {
                                                if (objG == null) {
                                                    objG = e1Var.f(obj2);
                                                }
                                                if (!e1Var.m(objG, x0Var3, 0)) {
                                                    objR2 = objG;
                                                    while (i11 < n0Var3.f12765l) {
                                                        objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                    }
                                                    if (objR2 == null) {
                                                        return;
                                                    }
                                                    e1Var.o(obj2, objR2);
                                                    return;
                                                }
                                            } else if (!x0Var3.C()) {
                                                objR2 = objG;
                                                while (i12 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            e1Var = e1Var;
                                            n0Var3 = n0Var2;
                                            i10 = n0Var3.f12764k;
                                            objR = objG;
                                            while (i10 < n0Var3.f12765l) {
                                                objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                                i10++;
                                                n0Var3 = this;
                                            }
                                            e1Var2 = e1Var;
                                            if (objR != null) {
                                                e1Var2.o(obj2, objR);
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
                                    nVar2 = nVar;
                                    break;
                                case 45:
                                    n0Var2 = n0Var3;
                                    obj5 = obj3;
                                    x0Var2 = x0Var3;
                                    x0Var2.e(n0Var2.f12767n.e(obj5, X(iV0)));
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 46:
                                    n0Var2 = n0Var3;
                                    obj5 = obj3;
                                    x0Var2 = x0Var3;
                                    x0Var2.n(n0Var2.f12767n.e(obj5, X(iV0)));
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 47:
                                    n0Var2 = n0Var3;
                                    obj5 = obj3;
                                    x0Var2 = x0Var3;
                                    x0Var2.b(n0Var2.f12767n.e(obj5, X(iV0)));
                                    n0Var3 = n0Var2;
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 48:
                                    n0Var2 = n0Var3;
                                    obj5 = obj3;
                                    x0Var2 = x0Var3;
                                    e1Var = e1Var3;
                                    try {
                                        x0Var2.f(n0Var2.f12767n.e(obj5, X(iV0)));
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                        obj2 = obj5;
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                        x0Var3 = x0Var2;
                                        if (e1Var.q(x0Var3)) {
                                            if (objG == null) {
                                                objG = e1Var.f(obj2);
                                            }
                                            if (!e1Var.m(objG, x0Var3, 0)) {
                                                objR2 = objG;
                                                while (i11 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } else if (!x0Var3.C()) {
                                            objR2 = objG;
                                            while (i12 < n0Var3.f12765l) {
                                                objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            e1Var.o(obj2, objR2);
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj5;
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 49:
                                    e1Var = e1Var3;
                                    try {
                                        obj2 = obj;
                                        try {
                                            n0Var3.k0(obj2, X(iV0), x0Var, n0Var3.w(iH0), nVar);
                                            n0Var2 = n0Var3;
                                            obj5 = obj2;
                                            x0Var2 = x0Var;
                                            n0Var3 = n0Var2;
                                            objG = objF;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                            nVar = nVar;
                                            x0Var3 = x0Var;
                                            objG = objF;
                                            if (e1Var.q(x0Var3)) {
                                                if (objG == null) {
                                                    objG = e1Var.f(obj2);
                                                }
                                                if (!e1Var.m(objG, x0Var3, 0)) {
                                                    objR2 = objG;
                                                    while (i11 < n0Var3.f12765l) {
                                                        objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                    }
                                                    if (objR2 == null) {
                                                        return;
                                                    }
                                                    e1Var.o(obj2, objR2);
                                                    return;
                                                }
                                            } else if (!x0Var3.C()) {
                                                objR2 = objG;
                                                while (i12 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            n0Var2 = n0Var3;
                                            n0Var3 = n0Var2;
                                            objG = objF;
                                            i10 = n0Var3.f12764k;
                                            objR = objG;
                                            while (i10 < n0Var3.f12765l) {
                                                objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                                i10++;
                                                n0Var3 = this;
                                            }
                                            e1Var2 = e1Var;
                                            if (objR != null) {
                                                e1Var2.o(obj2, objR);
                                            }
                                            throw th;
                                        }
                                        nVar2 = nVar;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        n0Var2 = n0Var3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        n0Var3 = n0Var2;
                                        objG = objF;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    e1Var = e1Var3;
                                    try {
                                        try {
                                            n0Var3.N(obj3, iH0, n0Var3.v(iH0), nVar, x0Var);
                                            nVar = nVar;
                                            objG = objF;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            obj2 = obj;
                                        }
                                        break;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                        obj2 = obj;
                                        x0Var3 = x0Var;
                                        nVar = nVar;
                                        objG = objF;
                                        if (e1Var.q(x0Var3)) {
                                            if (objG == null) {
                                                objG = e1Var.f(obj2);
                                            }
                                            if (!e1Var.m(objG, x0Var3, 0)) {
                                                objR2 = objG;
                                                while (i11 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } else if (!x0Var3.C()) {
                                            objR2 = objG;
                                            while (i12 < n0Var3.f12765l) {
                                                objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            e1Var.o(obj2, objR2);
                                            return;
                                        }
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 51:
                                    i1.V(obj3, X(iV0), Double.valueOf(x0Var3.readDouble()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 52:
                                    i1.V(obj3, X(iV0), Float.valueOf(x0Var3.readFloat()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 53:
                                    i1.V(obj3, X(iV0), Long.valueOf(x0Var3.G()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 54:
                                    i1.V(obj3, X(iV0), Long.valueOf(x0Var3.c()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 55:
                                    i1.V(obj3, X(iV0), Integer.valueOf(x0Var3.B()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 56:
                                    i1.V(obj3, X(iV0), Long.valueOf(x0Var3.d()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 57:
                                    i1.V(obj3, X(iV0), Integer.valueOf(x0Var3.h()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 58:
                                    i1.V(obj3, X(iV0), Boolean.valueOf(x0Var3.i()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 59:
                                    n0Var3.m0(obj3, iV0, x0Var3);
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 60:
                                    k0 k0Var3 = (k0) n0Var3.S(obj3, iW, iH0);
                                    x0Var3.O(k0Var3, n0Var3.w(iH0), nVar);
                                    n0Var3.t0(obj3, iW, iH0, k0Var3);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 61:
                                    i1.V(obj3, X(iV0), x0Var3.z());
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 62:
                                    i1.V(obj3, X(iV0), Integer.valueOf(x0Var3.l()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 63:
                                    int iQ2 = x0Var3.q();
                                    v.e eVarU2 = n0Var3.u(iH0);
                                    if (eVarU2 == null || eVarU2.isInRange(iQ2)) {
                                        i1.V(obj3, X(iV0), Integer.valueOf(iQ2));
                                        n0Var3.q0(obj3, iW, iH0);
                                        objG = objF;
                                    } else {
                                        objG = a1.J(obj3, iW, iQ2, objF, e1Var3);
                                    }
                                    nVar2 = nVar;
                                    break;
                                case 64:
                                    i1.V(obj3, X(iV0), Integer.valueOf(x0Var3.D()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 65:
                                    i1.V(obj3, X(iV0), Long.valueOf(x0Var3.j()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 66:
                                    i1.V(obj3, X(iV0), Integer.valueOf(x0Var3.s()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 67:
                                    i1.V(obj3, X(iV0), Long.valueOf(x0Var3.t()));
                                    n0Var3.q0(obj3, iW, iH0);
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                case 68:
                                    e1Var = e1Var3;
                                    try {
                                        k0 k0Var4 = (k0) n0Var3.S(obj3, iW, iH0);
                                        x0Var3.L(k0Var4, n0Var3.w(iH0), nVar);
                                        n0Var3.t0(obj3, iW, iH0, k0Var4);
                                        objG = objF;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                        obj2 = obj3;
                                        objG = objF;
                                        if (e1Var.q(x0Var3)) {
                                            if (objG == null) {
                                                objG = e1Var.f(obj2);
                                            }
                                            if (!e1Var.m(objG, x0Var3, 0)) {
                                                objR2 = objG;
                                                while (i11 < n0Var3.f12765l) {
                                                    objR2 = n0Var3.r(obj2, n0Var3.f12763j[i11], objR2, e1Var, obj);
                                                }
                                                if (objR2 == null) {
                                                    return;
                                                }
                                                e1Var.o(obj2, objR2);
                                                return;
                                            }
                                        } else if (!x0Var3.C()) {
                                            objR2 = objG;
                                            while (i12 < n0Var3.f12765l) {
                                                objR2 = n0Var3.r(obj2, n0Var3.f12763j[i12], objR2, e1Var, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            e1Var.o(obj2, objR2);
                                            return;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj3;
                                        objG = objF;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                    nVar2 = nVar;
                                    break;
                                default:
                                    if (objF == null) {
                                        objF = e1Var3.f(obj3);
                                    }
                                    if (!e1Var3.m(objF, x0Var3, 0)) {
                                        Object objR3 = objF;
                                        for (int i13 = n0Var3.f12764k; i13 < n0Var3.f12765l; i13++) {
                                            objR3 = n0Var3.r(obj3, n0Var3.f12763j[i13], objR3, e1Var3, obj);
                                        }
                                        if (objR3 != null) {
                                            e1Var3.o(obj3, objR3);
                                            return;
                                        }
                                        return;
                                    }
                                    objG = objF;
                                    nVar2 = nVar;
                                    break;
                                    break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                            e1Var = e1Var3;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        e1Var = e1Var3;
                        obj2 = obj3;
                        objG = objF;
                        i10 = n0Var3.f12764k;
                        objR = objG;
                        while (i10 < n0Var3.f12765l) {
                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                            i10++;
                            n0Var3 = this;
                        }
                        e1Var2 = e1Var;
                        if (objR != null) {
                            e1Var2.o(obj2, objR);
                        }
                        throw th;
                    }
                } else {
                    if (iW == Integer.MAX_VALUE) {
                        int i14 = n0Var3.f12764k;
                        Object objR4 = objG;
                        while (i14 < n0Var3.f12765l) {
                            objR4 = n0Var3.r(obj, n0Var3.f12763j[i14], objR4, e1Var, obj);
                            i14++;
                            n0Var3 = n0Var3;
                        }
                        if (objR4 != null) {
                            e1Var.o(obj, objR4);
                        }
                        return;
                    }
                    n0Var = n0Var3;
                    try {
                        if (n0Var.f12759f) {
                            oVar2 = oVar;
                            objB = oVar2.b(nVar2, n0Var.f12758e, iW);
                        } else {
                            oVar2 = oVar;
                            objB = null;
                        }
                        if (objB != null) {
                            if (rVarD == null) {
                                try {
                                    rVarD = oVar.d(obj);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj;
                                    e1Var = e1Var;
                                    n0Var3 = n0Var;
                                }
                            }
                            Object obj6 = objG;
                            r rVar = rVarD;
                            try {
                                rVarD = rVar;
                                objG = oVar2.g(obj, x0Var, objB, nVar2, rVar, obj6, e1Var);
                                nVar2 = nVar2;
                                n0Var3 = n0Var;
                            } catch (Throwable th16) {
                                th = th16;
                                obj2 = obj;
                                objF = obj6;
                                e1Var4 = e1Var;
                                e1Var = e1Var4;
                                n0Var3 = n0Var;
                                objG = objF;
                                i10 = n0Var3.f12764k;
                                objR = objG;
                                while (i10 < n0Var3.f12765l) {
                                    objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                    i10++;
                                    n0Var3 = this;
                                }
                                e1Var2 = e1Var;
                                if (objR != null) {
                                    e1Var2.o(obj2, objR);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objF = objG;
                            e1Var4 = e1Var;
                            n nVar3 = nVar2;
                            try {
                                if (e1Var4.q(x0Var)) {
                                    try {
                                        if (!x0Var.C()) {
                                        }
                                        nVar2 = nVar3;
                                        n0Var3 = n0Var;
                                        objG = objF;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        e1Var = e1Var4;
                                        n0Var3 = n0Var;
                                        objG = objF;
                                        i10 = n0Var3.f12764k;
                                        objR = objG;
                                        while (i10 < n0Var3.f12765l) {
                                            objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                                            i10++;
                                            n0Var3 = this;
                                        }
                                        e1Var2 = e1Var;
                                        if (objR != null) {
                                            e1Var2.o(obj2, objR);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objF == null) {
                                        objF = e1Var4.f(obj2);
                                    }
                                    if (!e1Var4.m(objF, x0Var, 0)) {
                                    }
                                    nVar2 = nVar3;
                                    n0Var3 = n0Var;
                                    objG = objF;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                n0Var3 = n0Var;
                                e1Var = e1Var4;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj3 = obj;
                        objF = objG;
                        e1Var3 = e1Var;
                        n0Var3 = n0Var;
                        e1Var = e1Var3;
                        obj2 = obj3;
                    }
                }
                objG = objF;
            } catch (Throwable th20) {
                th = th20;
                e1Var = e1Var;
                obj2 = obj;
            }
            i10 = n0Var3.f12764k;
            objR = objG;
            while (i10 < n0Var3.f12765l) {
                objR = n0Var3.r(obj2, n0Var3.f12763j[i10], objR, e1Var, obj);
                i10++;
                n0Var3 = this;
            }
            e1Var2 = e1Var;
            if (objR != null) {
                e1Var2.o(obj2, objR);
            }
            throw th;
        }
        Object objR5 = objF;
        for (int i15 = n0Var.f12764k; i15 < n0Var.f12765l; i15++) {
            objR5 = n0Var.r(obj2, n0Var.f12763j[i15], objR5, e1Var4, obj);
        }
        if (objR5 != null) {
            e1Var4.o(obj2, objR5);
        }
    }

    private final void N(Object obj, int i10, Object obj2, n nVar, x0 x0Var) {
        long jX = X(v0(i10));
        Object objG = i1.G(obj, jX);
        if (objG == null) {
            objG = this.f12770q.e(obj2);
            i1.V(obj, jX, objG);
        } else if (this.f12770q.g(objG)) {
            Object objE = this.f12770q.e(obj2);
            this.f12770q.a(objE, objG);
            i1.V(obj, jX, objE);
            objG = objE;
        }
        x0Var.P(this.f12770q.d(objG), this.f12770q.c(obj2), nVar);
    }

    private void O(Object obj, Object obj2, int i10) {
        if (B(obj2, i10)) {
            long jX = X(v0(i10));
            Unsafe unsafe = f12753s;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + W(i10) + " is present but null: " + obj2);
            }
            y0 y0VarW = w(i10);
            if (!B(obj, i10)) {
                if (H(object)) {
                    Object objF = y0VarW.f();
                    y0VarW.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                p0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!H(object2)) {
                Object objF2 = y0VarW.f();
                y0VarW.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            y0VarW.a(object2, object);
        }
    }

    private void P(Object obj, Object obj2, int i10) {
        int iW = W(i10);
        if (J(obj2, iW, i10)) {
            long jX = X(v0(i10));
            Unsafe unsafe = f12753s;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + W(i10) + " is present but null: " + obj2);
            }
            y0 y0VarW = w(i10);
            if (!J(obj, iW, i10)) {
                if (H(object)) {
                    Object objF = y0VarW.f();
                    y0VarW.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                q0(obj, iW, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!H(object2)) {
                Object objF2 = y0VarW.f();
                y0VarW.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            y0VarW.a(object2, object);
        }
    }

    private void Q(Object obj, Object obj2, int i10) {
        int iV0 = v0(i10);
        long jX = X(iV0);
        int iW = W(i10);
        switch (u0(iV0)) {
            case 0:
                if (B(obj2, i10)) {
                    i1.R(obj, jX, i1.A(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 1:
                if (B(obj2, i10)) {
                    i1.S(obj, jX, i1.B(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 2:
                if (B(obj2, i10)) {
                    i1.U(obj, jX, i1.E(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 3:
                if (B(obj2, i10)) {
                    i1.U(obj, jX, i1.E(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 4:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 5:
                if (B(obj2, i10)) {
                    i1.U(obj, jX, i1.E(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 6:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 7:
                if (B(obj2, i10)) {
                    i1.L(obj, jX, i1.t(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 8:
                if (B(obj2, i10)) {
                    i1.V(obj, jX, i1.G(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 9:
                O(obj, obj2, i10);
                break;
            case 10:
                if (B(obj2, i10)) {
                    i1.V(obj, jX, i1.G(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 11:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 12:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 13:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 14:
                if (B(obj2, i10)) {
                    i1.U(obj, jX, i1.E(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 15:
                if (B(obj2, i10)) {
                    i1.T(obj, jX, i1.C(obj2, jX));
                    p0(obj, i10);
                }
                break;
            case 16:
                if (B(obj2, i10)) {
                    i1.U(obj, jX, i1.E(obj2, jX));
                    p0(obj, i10);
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
                this.f12767n.d(obj, obj2, jX);
                break;
            case 50:
                a1.F(this.f12770q, obj, obj2, jX);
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
                if (J(obj2, iW, i10)) {
                    i1.V(obj, jX, i1.G(obj2, jX));
                    q0(obj, iW, i10);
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
                if (J(obj2, iW, i10)) {
                    i1.V(obj, jX, i1.G(obj2, jX));
                    q0(obj, iW, i10);
                }
                break;
            case 68:
                P(obj, obj2, i10);
                break;
        }
    }

    private Object R(Object obj, int i10) {
        y0 y0VarW = w(i10);
        long jX = X(v0(i10));
        if (!B(obj, i10)) {
            return y0VarW.f();
        }
        Object object = f12753s.getObject(obj, jX);
        if (H(object)) {
            return object;
        }
        Object objF = y0VarW.f();
        if (object != null) {
            y0VarW.a(objF, object);
        }
        return objF;
    }

    private Object S(Object obj, int i10, int i11) {
        y0 y0VarW = w(i11);
        if (!J(obj, i10, i11)) {
            return y0VarW.f();
        }
        Object object = f12753s.getObject(obj, X(v0(i11)));
        if (H(object)) {
            return object;
        }
        Object objF = y0VarW.f();
        if (object != null) {
            y0VarW.a(objF, object);
        }
        return objF;
    }

    static n0 T(Class cls, i0 i0Var, p0 p0Var, b0 b0Var, e1 e1Var, o oVar, f0 f0Var) {
        if (i0Var instanceof w0) {
            return V((w0) i0Var, p0Var, b0Var, e1Var, oVar, f0Var);
        }
        android.support.v4.media.a.a(i0Var);
        return U(null, p0Var, b0Var, e1Var, oVar, f0Var);
    }

    static n0 U(c1 c1Var, p0 p0Var, b0 b0Var, e1 e1Var, o oVar, f0 f0Var) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static n0 V(w0 w0Var, p0 p0Var, b0 b0Var, e1 e1Var, o oVar, f0 f0Var) {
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
        Field fieldO0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldO1;
        int i35;
        Object obj2;
        Field fieldO2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strE = w0Var.e();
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
            iArr = f12752r;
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
        Unsafe unsafe = f12753s;
        Object[] objArrD = w0Var.d();
        Class<?> cls = w0Var.b().getClass();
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
                    if (i87 == 12 && (w0Var.c().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrD[i34];
                    if (obj instanceof Field) {
                        fieldO1 = (Field) obj;
                    } else {
                        fieldO1 = o0(cls, (String) obj);
                        objArrD[i34] = fieldO1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO1);
                    i35 = i34 + 1;
                    obj2 = objArrD[i35];
                    if (obj2 instanceof Field) {
                        fieldO2 = (Field) obj2;
                    } else {
                        fieldO2 = o0(cls, (String) obj2);
                        objArrD[i35] = fieldO2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrD[i34];
                if (obj instanceof Field) {
                    fieldO1 = (Field) obj;
                } else {
                    fieldO1 = o0(cls, (String) obj);
                    objArrD[i34] = fieldO1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldO1);
                i35 = i34 + 1;
                obj2 = objArrD[i35];
                if (obj2 instanceof Field) {
                    fieldO2 = (Field) obj2;
                } else {
                    fieldO2 = o0(cls, (String) obj2);
                    objArrD[i35] = fieldO2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldO3 = o0(cls, (String) objArrD[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldO3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (w0Var.c() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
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
                                fieldO0 = (Field) obj3;
                            } else {
                                fieldO0 = o0(cls, (String) obj3);
                                objArrD[i93] = fieldO0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO0);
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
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
        return new n0(iArr3, objArr, i12, i16, w0Var.b(), w0Var.c(), false, iArr, i15, i69, p0Var, b0Var, e1Var, oVar, f0Var);
    }

    private int W(int i10) {
        return this.f12754a[i10];
    }

    private static long X(int i10) {
        return i10 & 1048575;
    }

    private static boolean Y(Object obj, long j10) {
        return ((Boolean) i1.G(obj, j10)).booleanValue();
    }

    private static double Z(Object obj, long j10) {
        return ((Double) i1.G(obj, j10)).doubleValue();
    }

    private static float a0(Object obj, long j10) {
        return ((Float) i1.G(obj, j10)).floatValue();
    }

    private static int b0(Object obj, long j10) {
        return ((Integer) i1.G(obj, j10)).intValue();
    }

    private static long c0(Object obj, long j10) {
        return ((Long) i1.G(obj, j10)).longValue();
    }

    private int d0(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, e.a aVar) {
        Unsafe unsafe = f12753s;
        Object objV = v(i12);
        Object object = unsafe.getObject(obj, j10);
        if (this.f12770q.g(object)) {
            Object objE = this.f12770q.e(objV);
            this.f12770q.a(objE, object);
            unsafe.putObject(obj, j10, objE);
            object = objE;
        }
        return n(bArr, i10, i11, this.f12770q.c(objV), this.f12770q.d(object), aVar);
    }

    private int f0(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, e.a aVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f12753s;
        long j11 = this.f12754a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(e.e(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(e.l(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iL = e.L(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Long.valueOf(aVar.f12648b));
                unsafe.putInt(obj, j11, i13);
                return iL;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int I = e.I(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Integer.valueOf(aVar.f12647a));
                unsafe.putInt(obj, j11, i13);
                return I;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(e.j(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(e.h(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iL2 = e.L(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Boolean.valueOf(aVar.f12648b != 0));
                unsafe.putInt(obj, j11, i13);
                return iL2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int I2 = e.I(bArr, i10, aVar);
                int i22 = aVar.f12647a;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Utf8.t(bArr, I2, I2 + i22)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, I2, i22, v.f12798b));
                    I2 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return I2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object objS = S(obj, i13, i17);
                int iO = e.O(objS, w(i17), bArr, i10, i11, aVar);
                t0(obj, i13, i17, objS);
                return iO;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iC = e.c(bArr, i10, aVar);
                unsafe.putObject(obj, j10, aVar.f12649c);
                unsafe.putInt(obj, j11, i13);
                return iC;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int I3 = e.I(bArr, i10, aVar);
                int i23 = aVar.f12647a;
                v.e eVarU = u(i17);
                if (eVarU != null && !eVarU.isInRange(i23)) {
                    x(obj).r(i12, Long.valueOf(i23));
                    return I3;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(i23));
                unsafe.putInt(obj, j11, i13);
                return I3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int I4 = e.I(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Integer.valueOf(h.c(aVar.f12647a)));
                unsafe.putInt(obj, j11, i13);
                return I4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iL3 = e.L(bArr, i10, aVar);
                unsafe.putObject(obj, j10, Long.valueOf(h.d(aVar.f12648b)));
                unsafe.putInt(obj, j11, i13);
                return iL3;
            case 68:
                if (i14 == 3) {
                    Object objS2 = S(obj, i13, i17);
                    int iN = e.N(objS2, w(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    t0(obj, i13, i17, objS2);
                    return iN;
                }
                break;
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int g0(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, e.a aVar) throws InvalidProtocolBufferException {
        int iJ;
        Unsafe unsafe = f12753s;
        v.j jVarA = (v.j) unsafe.getObject(obj, j11);
        if (!jVarA.d()) {
            int size = jVarA.size();
            jVarA = jVarA.a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, jVarA);
        }
        v.j jVar = jVarA;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return e.s(bArr, i10, jVar, aVar);
                }
                if (i14 == 1) {
                    return e.f(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return e.v(bArr, i10, jVar, aVar);
                }
                if (i14 == 5) {
                    return e.m(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return e.z(bArr, i10, jVar, aVar);
                }
                if (i14 == 0) {
                    return e.M(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return e.y(bArr, i10, jVar, aVar);
                }
                if (i14 == 0) {
                    return e.J(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return e.u(bArr, i10, jVar, aVar);
                }
                if (i14 == 1) {
                    return e.k(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    return e.t(bArr, i10, jVar, aVar);
                }
                if (i14 == 5) {
                    return e.i(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return e.r(bArr, i10, jVar, aVar);
                }
                if (i14 == 0) {
                    return e.b(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? e.D(i12, bArr, i10, i11, jVar, aVar) : e.E(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return e.q(w(i15), i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    return e.d(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iJ = e.J(i12, bArr, i10, i11, jVar, aVar);
                    }
                    return i10;
                }
                iJ = e.y(bArr, i10, jVar, aVar);
                a1.A(obj, i13, jVar, u(i15), null, this.f12768o);
                return iJ;
            case 33:
            case 47:
                if (i14 == 2) {
                    return e.w(bArr, i10, jVar, aVar);
                }
                if (i14 == 0) {
                    return e.A(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return e.x(bArr, i10, jVar, aVar);
                }
                if (i14 == 0) {
                    return e.B(i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return e.o(w(i15), i12, bArr, i10, i11, jVar, aVar);
                }
                return i10;
            default:
                return i10;
        }
    }

    private int h0(int i10) {
        if (i10 < this.f12756c || i10 > this.f12757d) {
            return -1;
        }
        return r0(i10, 0);
    }

    private int i0(int i10, int i11) {
        if (i10 < this.f12756c || i10 > this.f12757d) {
            return -1;
        }
        return r0(i10, i11);
    }

    private int j0(int i10) {
        return this.f12754a[i10 + 2];
    }

    private boolean k(Object obj, Object obj2, int i10) {
        return B(obj, i10) == B(obj2, i10);
    }

    private void k0(Object obj, long j10, x0 x0Var, y0 y0Var, n nVar) {
        x0Var.J(this.f12767n.e(obj, j10), y0Var, nVar);
    }

    private static boolean l(Object obj, long j10) {
        return i1.t(obj, j10);
    }

    private void l0(Object obj, int i10, x0 x0Var, y0 y0Var, n nVar) {
        x0Var.M(this.f12767n.e(obj, X(i10)), y0Var, nVar);
    }

    private static void m(Object obj) {
        if (H(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void m0(Object obj, int i10, x0 x0Var) {
        if (A(i10)) {
            i1.V(obj, X(i10), x0Var.H());
        } else if (this.f12760g) {
            i1.V(obj, X(i10), x0Var.v());
        } else {
            i1.V(obj, X(i10), x0Var.z());
        }
    }

    private int n(byte[] bArr, int i10, int i11, e0.a aVar, Map map, e.a aVar2) throws InvalidProtocolBufferException {
        int I = e.I(bArr, i10, aVar2);
        int i12 = aVar2.f12647a;
        if (i12 < 0 || i12 > i11 - I) {
            throw InvalidProtocolBufferException.m();
        }
        int i13 = I + i12;
        Object obj = aVar.f12656b;
        Object obj2 = aVar.f12658d;
        while (I < i13) {
            int iH = I + 1;
            int i14 = bArr[I];
            if (i14 < 0) {
                iH = e.H(i14, bArr, iH, aVar2);
                i14 = aVar2.f12647a;
            }
            int i15 = iH;
            int i16 = i14 >>> 3;
            int i17 = i14 & 7;
            if (i16 != 1) {
                if (i16 == 2 && i17 == aVar.f12657c.b()) {
                    I = o(bArr, i15, i11, aVar.f12657c, aVar.f12658d.getClass(), aVar2);
                    obj2 = aVar2.f12649c;
                } else {
                    I = e.P(i14, bArr, i15, i11, aVar2);
                }
            } else if (i17 == aVar.f12655a.b()) {
                I = o(bArr, i15, i11, aVar.f12655a, null, aVar2);
                obj = aVar2.f12649c;
            } else {
                I = e.P(i14, bArr, i15, i11, aVar2);
            }
        }
        if (I != i13) {
            throw InvalidProtocolBufferException.h();
        }
        map.put(obj, obj2);
        return i13;
    }

    private void n0(Object obj, int i10, x0 x0Var) {
        if (A(i10)) {
            x0Var.y(this.f12767n.e(obj, X(i10)));
        } else {
            x0Var.x(this.f12767n.e(obj, X(i10)));
        }
    }

    private int o(byte[] bArr, int i10, int i11, WireFormat.FieldType fieldType, Class cls, e.a aVar) {
        switch (a.f12771a[fieldType.ordinal()]) {
            case 1:
                int iL = e.L(bArr, i10, aVar);
                aVar.f12649c = Boolean.valueOf(aVar.f12648b != 0);
                return iL;
            case 2:
                return e.c(bArr, i10, aVar);
            case 3:
                aVar.f12649c = Double.valueOf(e.e(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                aVar.f12649c = Integer.valueOf(e.h(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                aVar.f12649c = Long.valueOf(e.j(bArr, i10));
                return i10 + 8;
            case 8:
                aVar.f12649c = Float.valueOf(e.l(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int I = e.I(bArr, i10, aVar);
                aVar.f12649c = Integer.valueOf(aVar.f12647a);
                return I;
            case 12:
            case 13:
                int iL2 = e.L(bArr, i10, aVar);
                aVar.f12649c = Long.valueOf(aVar.f12648b);
                return iL2;
            case 14:
                return e.p(u0.a().c(cls), bArr, i10, i11, aVar);
            case 15:
                int I2 = e.I(bArr, i10, aVar);
                aVar.f12649c = Integer.valueOf(h.c(aVar.f12647a));
                return I2;
            case 16:
                int iL3 = e.L(bArr, i10, aVar);
                aVar.f12649c = Long.valueOf(h.d(aVar.f12648b));
                return iL3;
            case 17:
                return e.F(bArr, i10, aVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static Field o0(Class cls, String str) {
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

    private static double p(Object obj, long j10) {
        return i1.A(obj, j10);
    }

    private void p0(Object obj, int i10) {
        int iJ0 = j0(i10);
        long j10 = 1048575 & iJ0;
        if (j10 == 1048575) {
            return;
        }
        i1.T(obj, j10, (1 << (iJ0 >>> 20)) | i1.C(obj, j10));
    }

    private boolean q(Object obj, Object obj2, int i10) {
        int iV0 = v0(i10);
        long jX = X(iV0);
        switch (u0(iV0)) {
            case 0:
                return k(obj, obj2, i10) && Double.doubleToLongBits(i1.A(obj, jX)) == Double.doubleToLongBits(i1.A(obj2, jX));
            case 1:
                return k(obj, obj2, i10) && Float.floatToIntBits(i1.B(obj, jX)) == Float.floatToIntBits(i1.B(obj2, jX));
            case 2:
                return k(obj, obj2, i10) && i1.E(obj, jX) == i1.E(obj2, jX);
            case 3:
                return k(obj, obj2, i10) && i1.E(obj, jX) == i1.E(obj2, jX);
            case 4:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 5:
                return k(obj, obj2, i10) && i1.E(obj, jX) == i1.E(obj2, jX);
            case 6:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 7:
                return k(obj, obj2, i10) && i1.t(obj, jX) == i1.t(obj2, jX);
            case 8:
                return k(obj, obj2, i10) && a1.I(i1.G(obj, jX), i1.G(obj2, jX));
            case 9:
                return k(obj, obj2, i10) && a1.I(i1.G(obj, jX), i1.G(obj2, jX));
            case 10:
                return k(obj, obj2, i10) && a1.I(i1.G(obj, jX), i1.G(obj2, jX));
            case 11:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 12:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 13:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 14:
                return k(obj, obj2, i10) && i1.E(obj, jX) == i1.E(obj2, jX);
            case 15:
                return k(obj, obj2, i10) && i1.C(obj, jX) == i1.C(obj2, jX);
            case 16:
                return k(obj, obj2, i10) && i1.E(obj, jX) == i1.E(obj2, jX);
            case 17:
                return k(obj, obj2, i10) && a1.I(i1.G(obj, jX), i1.G(obj2, jX));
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
                return a1.I(i1.G(obj, jX), i1.G(obj2, jX));
            case 50:
                return a1.I(i1.G(obj, jX), i1.G(obj2, jX));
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
                return I(obj, obj2, i10) && a1.I(i1.G(obj, jX), i1.G(obj2, jX));
            default:
                return true;
        }
    }

    private void q0(Object obj, int i10, int i11) {
        i1.T(obj, j0(i11) & 1048575, i10);
    }

    private Object r(Object obj, int i10, Object obj2, e1 e1Var, Object obj3) {
        v.e eVarU;
        int iW = W(i10);
        Object objG = i1.G(obj, X(v0(i10)));
        return (objG == null || (eVarU = u(i10)) == null) ? obj2 : s(i10, iW, this.f12770q.d(objG), eVarU, obj2, e1Var, obj3);
    }

    private int r0(int i10, int i11) {
        int length = (this.f12754a.length / 3) - 1;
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

    private Object s(int i10, int i11, Map map, v.e eVar, Object obj, e1 e1Var, Object obj2) {
        e0.a aVarC = this.f12770q.c(v(i10));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!eVar.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = e1Var.f(obj2);
                }
                ByteString.g gVarU = ByteString.u(e0.b(aVarC, entry.getKey(), entry.getValue()));
                try {
                    e0.e(gVarU.b(), aVarC, entry.getKey(), entry.getValue());
                    e1Var.d(obj, i11, gVarU.a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj;
    }

    private void s0(Object obj, int i10, Object obj2) {
        f12753s.putObject(obj, X(v0(i10)), obj2);
        p0(obj, i10);
    }

    private static float t(Object obj, long j10) {
        return i1.B(obj, j10);
    }

    private void t0(Object obj, int i10, int i11, Object obj2) {
        f12753s.putObject(obj, X(v0(i11)), obj2);
        q0(obj, i10, i11);
    }

    private v.e u(int i10) {
        return (v.e) this.f12755b[((i10 / 3) * 2) + 1];
    }

    private static int u0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private Object v(int i10) {
        return this.f12755b[(i10 / 3) * 2];
    }

    private int v0(int i10) {
        return this.f12754a[i10 + 1];
    }

    private y0 w(int i10) {
        int i11 = (i10 / 3) * 2;
        y0 y0Var = (y0) this.f12755b[i11];
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0VarC = u0.a().c((Class) this.f12755b[i11 + 1]);
        this.f12755b[i11] = y0VarC;
        return y0VarC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void w0(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        n0 n0Var = this;
        if (n0Var.f12759f) {
            r rVarC = n0Var.f12769p.c(obj);
            if (rVarC.m()) {
                entry = null;
                it = null;
            } else {
                Iterator itR = rVarC.r();
                entry = (Map.Entry) itR.next();
                it = itR;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = n0Var.f12754a.length;
        Unsafe unsafe = f12753s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iV0 = n0Var.v0(i14);
            int iW = n0Var.W(i14);
            int iU0 = u0(iV0);
            if (iU0 <= 17) {
                int i16 = n0Var.f12754a[i14 + 2];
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
            while (entry != null && n0Var.f12769p.a(entry) <= iW) {
                n0Var.f12769p.j(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jX = X(iV0);
            switch (iU0) {
                case 0:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.e(iW, p(obj, jX));
                    }
                    break;
                case 1:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.A(iW, t(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 2:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.n(iW, unsafe.getLong(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 3:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.l(iW, unsafe.getLong(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 4:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.r(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 5:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.h(iW, unsafe.getLong(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 6:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.d(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 7:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.o(iW, l(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 8:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        n0Var.z0(iW, unsafe.getObject(obj, jX), writer);
                    }
                    break;
                case 9:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.L(iW, unsafe.getObject(obj, jX), n0Var.w(i14));
                    }
                    break;
                case 10:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.N(iW, (ByteString) unsafe.getObject(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 11:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.b(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 12:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.D(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 13:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.p(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 14:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.u(iW, unsafe.getLong(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 15:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.H(iW, unsafe.getInt(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 16:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.z(iW, unsafe.getLong(obj, jX));
                    }
                    n0Var = this;
                    break;
                case 17:
                    if (n0Var.C(obj, i14, i10, i11, i12)) {
                        writer.M(iW, unsafe.getObject(obj, jX), n0Var.w(i14));
                    }
                    break;
                case 18:
                    a1.O(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 19:
                    a1.S(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 20:
                    a1.V(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 21:
                    a1.d0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 22:
                    a1.U(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 23:
                    a1.R(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 24:
                    a1.Q(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 25:
                    a1.M(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 26:
                    a1.b0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 27:
                    a1.W(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, n0Var.w(i14));
                    break;
                case 28:
                    a1.N(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 29:
                    z11 = false;
                    a1.c0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 30:
                    z11 = false;
                    a1.P(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 31:
                    z11 = false;
                    a1.X(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 32:
                    z11 = false;
                    a1.Y(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 33:
                    z11 = false;
                    a1.Z(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 34:
                    z11 = false;
                    a1.a0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 35:
                    a1.O(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 36:
                    a1.S(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 37:
                    a1.V(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 38:
                    a1.d0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 39:
                    a1.U(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 40:
                    a1.R(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 41:
                    a1.Q(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 42:
                    a1.M(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 43:
                    a1.c0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 44:
                    a1.P(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 45:
                    a1.X(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 46:
                    a1.Y(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 47:
                    a1.Z(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 48:
                    a1.a0(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, z10);
                    break;
                case 49:
                    a1.T(n0Var.W(i14), (List) unsafe.getObject(obj, jX), writer, n0Var.w(i14));
                    break;
                case 50:
                    n0Var.y0(writer, iW, unsafe.getObject(obj, jX), i14);
                    break;
                case 51:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.e(iW, Z(obj, jX));
                    }
                    break;
                case 52:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.A(iW, a0(obj, jX));
                    }
                    break;
                case 53:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.n(iW, c0(obj, jX));
                    }
                    break;
                case 54:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.l(iW, c0(obj, jX));
                    }
                    break;
                case 55:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.r(iW, b0(obj, jX));
                    }
                    break;
                case 56:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.h(iW, c0(obj, jX));
                    }
                    break;
                case 57:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.d(iW, b0(obj, jX));
                    }
                    break;
                case 58:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.o(iW, Y(obj, jX));
                    }
                    break;
                case 59:
                    if (n0Var.J(obj, iW, i14)) {
                        n0Var.z0(iW, unsafe.getObject(obj, jX), writer);
                    }
                    break;
                case 60:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.L(iW, unsafe.getObject(obj, jX), n0Var.w(i14));
                    }
                    break;
                case 61:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.N(iW, (ByteString) unsafe.getObject(obj, jX));
                    }
                    break;
                case 62:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.b(iW, b0(obj, jX));
                    }
                    break;
                case 63:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.D(iW, b0(obj, jX));
                    }
                    break;
                case 64:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.p(iW, b0(obj, jX));
                    }
                    break;
                case 65:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.u(iW, c0(obj, jX));
                    }
                    break;
                case 66:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.H(iW, b0(obj, jX));
                    }
                    break;
                case 67:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.z(iW, c0(obj, jX));
                    }
                    break;
                case 68:
                    if (n0Var.J(obj, iW, i14)) {
                        writer.M(iW, unsafe.getObject(obj, jX), n0Var.w(i14));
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
            n0Var.f12769p.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        n0Var.A0(n0Var.f12768o, obj, writer);
    }

    static f1 x(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        f1 f1Var = generatedMessageLite.unknownFields;
        if (f1Var != f1.c()) {
            return f1Var;
        }
        f1 f1VarO = f1.o();
        generatedMessageLite.unknownFields = f1VarO;
        return f1VarO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void x0(Object obj, Writer writer) {
        Iterator itG;
        Map.Entry entry;
        A0(this.f12768o, obj, writer);
        if (this.f12759f) {
            r rVarC = this.f12769p.c(obj);
            if (rVarC.m()) {
                itG = null;
                entry = null;
            } else {
                itG = rVarC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.f12754a.length - 3; length >= 0; length -= 3) {
            int iV0 = v0(length);
            int iW = W(length);
            while (entry != null && this.f12769p.a(entry) > iW) {
                this.f12769p.j(writer, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (u0(iV0)) {
                case 0:
                    if (B(obj, length)) {
                        writer.e(iW, p(obj, X(iV0)));
                    }
                    break;
                case 1:
                    if (B(obj, length)) {
                        writer.A(iW, t(obj, X(iV0)));
                    }
                    break;
                case 2:
                    if (B(obj, length)) {
                        writer.n(iW, L(obj, X(iV0)));
                    }
                    break;
                case 3:
                    if (B(obj, length)) {
                        writer.l(iW, L(obj, X(iV0)));
                    }
                    break;
                case 4:
                    if (B(obj, length)) {
                        writer.r(iW, z(obj, X(iV0)));
                    }
                    break;
                case 5:
                    if (B(obj, length)) {
                        writer.h(iW, L(obj, X(iV0)));
                    }
                    break;
                case 6:
                    if (B(obj, length)) {
                        writer.d(iW, z(obj, X(iV0)));
                    }
                    break;
                case 7:
                    if (B(obj, length)) {
                        writer.o(iW, l(obj, X(iV0)));
                    }
                    break;
                case 8:
                    if (B(obj, length)) {
                        z0(iW, i1.G(obj, X(iV0)), writer);
                    }
                    break;
                case 9:
                    if (B(obj, length)) {
                        writer.L(iW, i1.G(obj, X(iV0)), w(length));
                    }
                    break;
                case 10:
                    if (B(obj, length)) {
                        writer.N(iW, (ByteString) i1.G(obj, X(iV0)));
                    }
                    break;
                case 11:
                    if (B(obj, length)) {
                        writer.b(iW, z(obj, X(iV0)));
                    }
                    break;
                case 12:
                    if (B(obj, length)) {
                        writer.D(iW, z(obj, X(iV0)));
                    }
                    break;
                case 13:
                    if (B(obj, length)) {
                        writer.p(iW, z(obj, X(iV0)));
                    }
                    break;
                case 14:
                    if (B(obj, length)) {
                        writer.u(iW, L(obj, X(iV0)));
                    }
                    break;
                case 15:
                    if (B(obj, length)) {
                        writer.H(iW, z(obj, X(iV0)));
                    }
                    break;
                case 16:
                    if (B(obj, length)) {
                        writer.z(iW, L(obj, X(iV0)));
                    }
                    break;
                case 17:
                    if (B(obj, length)) {
                        writer.M(iW, i1.G(obj, X(iV0)), w(length));
                    }
                    break;
                case 18:
                    a1.O(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 19:
                    a1.S(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 20:
                    a1.V(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 21:
                    a1.d0(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 22:
                    a1.U(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 23:
                    a1.R(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 24:
                    a1.Q(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 25:
                    a1.M(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 26:
                    a1.b0(W(length), (List) i1.G(obj, X(iV0)), writer);
                    break;
                case 27:
                    a1.W(W(length), (List) i1.G(obj, X(iV0)), writer, w(length));
                    break;
                case 28:
                    a1.N(W(length), (List) i1.G(obj, X(iV0)), writer);
                    break;
                case 29:
                    a1.c0(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 30:
                    a1.P(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 31:
                    a1.X(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 32:
                    a1.Y(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 33:
                    a1.Z(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 34:
                    a1.a0(W(length), (List) i1.G(obj, X(iV0)), writer, false);
                    break;
                case 35:
                    a1.O(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 36:
                    a1.S(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 37:
                    a1.V(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 38:
                    a1.d0(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 39:
                    a1.U(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 40:
                    a1.R(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 41:
                    a1.Q(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 42:
                    a1.M(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 43:
                    a1.c0(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 44:
                    a1.P(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 45:
                    a1.X(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 46:
                    a1.Y(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 47:
                    a1.Z(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 48:
                    a1.a0(W(length), (List) i1.G(obj, X(iV0)), writer, true);
                    break;
                case 49:
                    a1.T(W(length), (List) i1.G(obj, X(iV0)), writer, w(length));
                    break;
                case 50:
                    y0(writer, iW, i1.G(obj, X(iV0)), length);
                    break;
                case 51:
                    if (J(obj, iW, length)) {
                        writer.e(iW, Z(obj, X(iV0)));
                    }
                    break;
                case 52:
                    if (J(obj, iW, length)) {
                        writer.A(iW, a0(obj, X(iV0)));
                    }
                    break;
                case 53:
                    if (J(obj, iW, length)) {
                        writer.n(iW, c0(obj, X(iV0)));
                    }
                    break;
                case 54:
                    if (J(obj, iW, length)) {
                        writer.l(iW, c0(obj, X(iV0)));
                    }
                    break;
                case 55:
                    if (J(obj, iW, length)) {
                        writer.r(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 56:
                    if (J(obj, iW, length)) {
                        writer.h(iW, c0(obj, X(iV0)));
                    }
                    break;
                case 57:
                    if (J(obj, iW, length)) {
                        writer.d(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 58:
                    if (J(obj, iW, length)) {
                        writer.o(iW, Y(obj, X(iV0)));
                    }
                    break;
                case 59:
                    if (J(obj, iW, length)) {
                        z0(iW, i1.G(obj, X(iV0)), writer);
                    }
                    break;
                case 60:
                    if (J(obj, iW, length)) {
                        writer.L(iW, i1.G(obj, X(iV0)), w(length));
                    }
                    break;
                case 61:
                    if (J(obj, iW, length)) {
                        writer.N(iW, (ByteString) i1.G(obj, X(iV0)));
                    }
                    break;
                case 62:
                    if (J(obj, iW, length)) {
                        writer.b(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 63:
                    if (J(obj, iW, length)) {
                        writer.D(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 64:
                    if (J(obj, iW, length)) {
                        writer.p(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 65:
                    if (J(obj, iW, length)) {
                        writer.u(iW, c0(obj, X(iV0)));
                    }
                    break;
                case 66:
                    if (J(obj, iW, length)) {
                        writer.H(iW, b0(obj, X(iV0)));
                    }
                    break;
                case 67:
                    if (J(obj, iW, length)) {
                        writer.z(iW, c0(obj, X(iV0)));
                    }
                    break;
                case 68:
                    if (J(obj, iW, length)) {
                        writer.M(iW, i1.G(obj, X(iV0)), w(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f12769p.j(writer, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private int y(e1 e1Var, Object obj) {
        return e1Var.h(e1Var.g(obj));
    }

    private void y0(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            writer.O(i10, this.f12770q.c(v(i11)), this.f12770q.h(obj));
        }
    }

    private static int z(Object obj, long j10) {
        return i1.C(obj, j10);
    }

    private void z0(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.k(i10, (String) obj);
        } else {
            writer.N(i10, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.y0
    public void a(Object obj, Object obj2) {
        m(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f12754a.length; i10 += 3) {
            Q(obj, obj2, i10);
        }
        a1.G(this.f12768o, obj, obj2);
        if (this.f12759f) {
            a1.E(this.f12769p, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // com.google.protobuf.y0
    public void b(Object obj) {
        if (H(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.f12754a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iV0 = v0(i10);
                long jX = X(iV0);
                int iU0 = u0(iV0);
                if (iU0 != 9) {
                    if (iU0 != 60 && iU0 != 68) {
                        switch (iU0) {
                            case 17:
                                if (B(obj, i10)) {
                                    w(i10).b(f12753s.getObject(obj, jX));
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
                                this.f12767n.c(obj, jX);
                                break;
                            case 50:
                                Unsafe unsafe = f12753s;
                                Object object = unsafe.getObject(obj, jX);
                                if (object != null) {
                                    unsafe.putObject(obj, jX, this.f12770q.b(object));
                                }
                                break;
                        }
                    } else if (J(obj, W(i10), i10)) {
                        w(i10).b(f12753s.getObject(obj, jX));
                    }
                } else if (B(obj, i10)) {
                    w(i10).b(f12753s.getObject(obj, jX));
                }
            }
            this.f12768o.j(obj);
            if (this.f12759f) {
                this.f12769p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.y0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f12764k) {
            int i15 = this.f12763j[i13];
            int iW = W(i15);
            int iV0 = v0(i15);
            int i16 = this.f12754a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f12753s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            Object obj2 = obj;
            if (K(iV0) && !C(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iU0 = u0(iV0);
            if (iU0 == 9 || iU0 == 17) {
                if (C(obj2, i15, i10, i11, i18) && !D(obj2, iV0, w(i15))) {
                    return false;
                }
            } else if (iU0 == 27) {
                if (!F(obj2, iV0, i15)) {
                    return false;
                }
            } else if (iU0 == 60 || iU0 == 68) {
                if (J(obj2, iW, i15) && !D(obj2, iV0, w(i15))) {
                    return false;
                }
            } else if (iU0 != 49) {
                if (iU0 == 50 && !G(obj2, iV0, i15)) {
                    return false;
                }
            } else if (!F(obj2, iV0, i15)) {
                return false;
            }
            i13++;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        return !this.f12759f || this.f12769p.c(obj).n();
    }

    @Override // com.google.protobuf.y0
    public boolean d(Object obj, Object obj2) {
        int length = this.f12754a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!q(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f12768o.g(obj).equals(this.f12768o.g(obj2))) {
            return false;
        }
        if (this.f12759f) {
            return this.f12769p.c(obj).equals(this.f12769p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
      0x0552: PHI (r0v2 com.google.protobuf.n0) = 
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v24 com.google.protobuf.n0)
      (r0v30 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
      (r0v1 com.google.protobuf.n0)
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
    @Override // com.google.protobuf.y0
    public int e(Object obj) {
        int i10;
        int iJ;
        int iR;
        int iY;
        int i11;
        int iS;
        int iU;
        n0 n0Var = this;
        Object obj2 = obj;
        Unsafe unsafe = f12753s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        while (i13 < n0Var.f12754a.length) {
            int iV0 = n0Var.v0(i13);
            int iU0 = u0(iV0);
            int iW = n0Var.W(i13);
            int i17 = n0Var.f12754a[i13 + 2];
            int i18 = i17 & i12;
            if (iU0 <= 17) {
                if (i18 != i16) {
                    i14 = i18 == i12 ? 0 : unsafe.getInt(obj2, i18);
                    i16 = i18;
                }
                i10 = 1 << (i17 >>> 20);
            } else {
                i10 = 0;
            }
            int i19 = i15;
            long jX = X(iV0);
            if (iU0 < FieldType.N.a() || iU0 > FieldType.f12500a0.a()) {
                i18 = 0;
            }
            switch (iU0) {
                case 0:
                    if (!n0Var.C(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.j(iW, 0.0d);
                        i15 = i19 + iJ;
                    }
                    break;
                case 1:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.r(iW, 0.0f);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 2:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.y(iW, unsafe.getLong(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 3:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.V(iW, unsafe.getLong(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 4:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.w(iW, unsafe.getInt(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 5:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.p(iW, 0L);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 6:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.n(iW, 0);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 7:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.e(iW, true);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 8:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        Object object = unsafe.getObject(obj2, jX);
                        iY = object instanceof ByteString ? CodedOutputStream.h(iW, (ByteString) object) : CodedOutputStream.Q(iW, (String) object);
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 9:
                    if (!n0Var.C(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iJ = a1.o(iW, unsafe.getObject(obj2, jX), n0Var.w(i13));
                        i15 = i19 + iJ;
                    }
                    break;
                case 10:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.h(iW, (ByteString) unsafe.getObject(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 11:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.T(iW, unsafe.getInt(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 12:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.l(iW, unsafe.getInt(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 13:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.I(iW, 0);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 14:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iR = CodedOutputStream.K(iW, 0L);
                        i15 = i19 + iR;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i15 = i19;
                    break;
                case 15:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.M(iW, unsafe.getInt(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 16:
                    if (n0Var.C(obj2, i13, i16, i14, i10)) {
                        iY = CodedOutputStream.O(iW, unsafe.getLong(obj2, jX));
                        i15 = i19 + iY;
                        n0Var = this;
                    }
                    n0Var = this;
                    i15 = i19;
                    break;
                case 17:
                    if (!n0Var.C(obj2, i13, i16, i14, i10)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.t(iW, (k0) unsafe.getObject(obj2, jX), n0Var.w(i13));
                        i15 = i19 + iJ;
                    }
                    break;
                case 18:
                    iJ = a1.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 19:
                    iJ = a1.f(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 20:
                    iJ = a1.m(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 21:
                    iJ = a1.x(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 22:
                    iJ = a1.k(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 23:
                    iJ = a1.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 24:
                    iJ = a1.f(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 25:
                    iJ = a1.a(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 26:
                    iJ = a1.u(iW, (List) unsafe.getObject(obj2, jX));
                    i15 = i19 + iJ;
                    break;
                case 27:
                    iJ = a1.p(iW, (List) unsafe.getObject(obj2, jX), n0Var.w(i13));
                    i15 = i19 + iJ;
                    break;
                case 28:
                    iJ = a1.c(iW, (List) unsafe.getObject(obj2, jX));
                    i15 = i19 + iJ;
                    break;
                case 29:
                    iJ = a1.v(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 30:
                    iJ = a1.d(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 31:
                    iJ = a1.f(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 32:
                    iJ = a1.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 33:
                    iJ = a1.q(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 34:
                    iJ = a1.s(iW, (List) unsafe.getObject(obj2, jX), false);
                    i15 = i19 + iJ;
                    break;
                case 35:
                    i11 = a1.i((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 36:
                    i11 = a1.g((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 37:
                    i11 = a1.n((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 38:
                    i11 = a1.y((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 39:
                    i11 = a1.l((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 40:
                    i11 = a1.i((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 41:
                    i11 = a1.g((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 42:
                    i11 = a1.b((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 43:
                    i11 = a1.w((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 44:
                    i11 = a1.e((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 45:
                    i11 = a1.g((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 46:
                    i11 = a1.i((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 47:
                    i11 = a1.r((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 48:
                    i11 = a1.t((List) unsafe.getObject(obj2, jX));
                    if (i11 <= 0) {
                        i15 = i19;
                    } else {
                        if (n0Var.f12762i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iS = CodedOutputStream.S(iW);
                        iU = CodedOutputStream.U(i11);
                        i15 = i19 + iS + iU + i11;
                    }
                    break;
                case 49:
                    iJ = a1.j(iW, (List) unsafe.getObject(obj2, jX), n0Var.w(i13));
                    i15 = i19 + iJ;
                    break;
                case 50:
                    iJ = n0Var.f12770q.f(iW, unsafe.getObject(obj2, jX), n0Var.v(i13));
                    i15 = i19 + iJ;
                    break;
                case 51:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.j(iW, 0.0d);
                        i15 = i19 + iJ;
                    }
                    break;
                case 52:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.r(iW, 0.0f);
                        i15 = i19 + iJ;
                    }
                    break;
                case 53:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.y(iW, c0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 54:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.V(iW, c0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 55:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.w(iW, b0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 56:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.p(iW, 0L);
                        i15 = i19 + iJ;
                    }
                    break;
                case 57:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.n(iW, 0);
                        i15 = i19 + iJ;
                    }
                    break;
                case 58:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.e(iW, true);
                        i15 = i19 + iJ;
                    }
                    break;
                case 59:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jX);
                        iJ = object2 instanceof ByteString ? CodedOutputStream.h(iW, (ByteString) object2) : CodedOutputStream.Q(iW, (String) object2);
                        i15 = i19 + iJ;
                    }
                    break;
                case 60:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = a1.o(iW, unsafe.getObject(obj2, jX), n0Var.w(i13));
                        i15 = i19 + iJ;
                    }
                    break;
                case 61:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.h(iW, (ByteString) unsafe.getObject(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 62:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.T(iW, b0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 63:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.l(iW, b0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 64:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.I(iW, 0);
                        i15 = i19 + iJ;
                    }
                    break;
                case 65:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.K(iW, 0L);
                        i15 = i19 + iJ;
                    }
                    break;
                case 66:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.M(iW, b0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 67:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.O(iW, c0(obj2, jX));
                        i15 = i19 + iJ;
                    }
                    break;
                case 68:
                    if (!n0Var.J(obj2, iW, i13)) {
                        i15 = i19;
                    } else {
                        iJ = CodedOutputStream.t(iW, (k0) unsafe.getObject(obj2, jX), n0Var.w(i13));
                        i15 = i19 + iJ;
                    }
                    break;
                default:
                    i15 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iY2 = i15 + n0Var.y(n0Var.f12768o, obj2);
        return n0Var.f12759f ? iY2 + n0Var.f12769p.c(obj2).k() : iY2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    int e0(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.e.a r32) {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.n0.e0(java.lang.Object, byte[], int, int, int, com.google.protobuf.e$a):int");
    }

    @Override // com.google.protobuf.y0
    public Object f() {
        return this.f12766m.a(this.f12758e);
    }

    @Override // com.google.protobuf.y0
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f12754a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iV0 = v0(i12);
            int iW = W(i12);
            long jX = X(iV0);
            int iHashCode = 37;
            switch (u0(iV0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = v.f(Double.doubleToLongBits(i1.A(obj, jX)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(i1.B(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = v.f(i1.E(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = v.f(i1.E(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = v.f(i1.E(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = v.c(i1.t(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) i1.G(obj, jX)).hashCode();
                    i11 = i10 + iF;
                    break;
                case 9:
                    Object objG = i1.G(obj, jX);
                    if (objG != null) {
                        iHashCode = objG.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iF = i1.G(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = v.f(i1.E(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = i1.C(obj, jX);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = v.f(i1.E(obj, jX));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objG2 = i1.G(obj, jX);
                    if (objG2 != null) {
                        iHashCode = objG2.hashCode();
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
                    iF = i1.G(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = i1.G(obj, jX).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(Double.doubleToLongBits(Z(obj, jX)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(a0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.c(Y(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) i1.G(obj, jX)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = i1.G(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = i1.G(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = b0(obj, jX);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = v.f(c0(obj, jX));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (J(obj, iW, i12)) {
                        i10 = i11 * 53;
                        iF = i1.G(obj, jX).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f12768o.g(obj).hashCode();
        return this.f12759f ? (iHashCode2 * 53) + this.f12769p.c(obj).hashCode() : iHashCode2;
    }

    @Override // com.google.protobuf.y0
    public void h(Object obj, Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            x0(obj, writer);
        } else {
            w0(obj, writer);
        }
    }

    @Override // com.google.protobuf.y0
    public void i(Object obj, x0 x0Var, n nVar) throws Throwable {
        nVar.getClass();
        m(obj);
        M(this.f12768o, this.f12769p, obj, x0Var, nVar);
    }

    @Override // com.google.protobuf.y0
    public void j(Object obj, byte[] bArr, int i10, int i11, e.a aVar) {
        e0(obj, bArr, i10, i11, 0, aVar);
    }
}
