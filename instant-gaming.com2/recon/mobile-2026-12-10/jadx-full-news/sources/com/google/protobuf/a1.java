package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f12592a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e1 f12593b = C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e1 f12594c = new g1();

    static Object A(Object obj, int i10, List list, v.e eVar, Object obj2, e1 e1Var) {
        if (eVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!eVar.isInRange(iIntValue)) {
                    obj2 = J(obj, i10, iIntValue, obj2, e1Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (eVar.isInRange(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = J(obj, i10, iIntValue2, obj2, e1Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    private static Class B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static e1 C() {
        try {
            Class clsD = D();
            if (clsD == null) {
                return null;
            }
            return (e1) clsD.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void E(o oVar, Object obj, Object obj2) {
        r rVarC = oVar.c(obj2);
        if (rVarC.m()) {
            return;
        }
        oVar.d(obj).t(rVarC);
    }

    static void F(f0 f0Var, Object obj, Object obj2, long j10) {
        i1.V(obj, j10, f0Var.a(i1.G(obj, j10), i1.G(obj2, j10)));
    }

    static void G(e1 e1Var, Object obj, Object obj2) {
        e1Var.p(obj, e1Var.k(e1Var.g(obj), e1Var.g(obj2)));
    }

    public static void H(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f12592a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object J(Object obj, int i10, int i11, Object obj2, e1 e1Var) {
        if (obj2 == null) {
            obj2 = e1Var.f(obj);
        }
        e1Var.e(obj2, i10, i11);
        return obj2;
    }

    public static e1 K() {
        return f12593b;
    }

    public static e1 L() {
        return f12594c;
    }

    public static void M(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.w(i10, list, z10);
    }

    public static void N(int i10, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.I(i10, list);
    }

    public static void O(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.G(i10, list, z10);
    }

    public static void P(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.F(i10, list, z10);
    }

    public static void Q(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.v(i10, list, z10);
    }

    public static void R(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.s(i10, list, z10);
    }

    public static void S(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.a(i10, list, z10);
    }

    public static void T(int i10, List list, Writer writer, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.K(i10, list, y0Var);
    }

    public static void U(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.m(i10, list, z10);
    }

    public static void V(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.E(i10, list, z10);
    }

    public static void W(int i10, List list, Writer writer, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.J(i10, list, y0Var);
    }

    public static void X(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.t(i10, list, z10);
    }

    public static void Y(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.f(i10, list, z10);
    }

    public static void Z(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.C(i10, list, z10);
    }

    static int a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(size) : size * CodedOutputStream.e(i10, true);
    }

    public static void a0(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.y(i10, list, z10);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i10, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.j(i10, list);
    }

    static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = size * CodedOutputStream.S(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iS += CodedOutputStream.i((ByteString) list.get(i11));
        }
        return iS;
    }

    public static void c0(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.x(i10, list, z10);
    }

    static int d(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iE) : iE + (size * CodedOutputStream.S(i10));
    }

    public static void d0(int i10, List list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.g(i10, list, z10);
    }

    static int e(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iM = 0;
            while (i10 < size) {
                iM += CodedOutputStream.m(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM;
        }
        u uVar = (u) list;
        int iM2 = 0;
        while (i10 < size) {
            iM2 += CodedOutputStream.m(uVar.getInt(i10));
            i10++;
        }
        return iM2;
    }

    static int f(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(size * 4) : size * CodedOutputStream.n(i10, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(size * 8) : size * CodedOutputStream.p(i10, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i10, List list, y0 y0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iT += CodedOutputStream.t(i10, (k0) list.get(i11), y0Var);
        }
        return iT;
    }

    static int k(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iL) : iL + (size * CodedOutputStream.S(i10));
    }

    static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iX = 0;
            while (i10 < size) {
                iX += CodedOutputStream.x(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iX;
        }
        u uVar = (u) list;
        int iX2 = 0;
        while (i10 < size) {
            iX2 += CodedOutputStream.x(uVar.getInt(i10));
            i10++;
        }
        return iX2;
    }

    static int m(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iN) : iN + (list.size() * CodedOutputStream.S(i10));
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c0)) {
            int iZ = 0;
            while (i10 < size) {
                iZ += CodedOutputStream.z(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iZ;
        }
        c0 c0Var = (c0) list;
        int iZ2 = 0;
        while (i10 < size) {
            iZ2 += CodedOutputStream.z(c0Var.m(i10));
            i10++;
        }
        return iZ2;
    }

    static int o(int i10, Object obj, y0 y0Var) {
        return CodedOutputStream.D(i10, (k0) obj, y0Var);
    }

    static int p(int i10, List list, y0 y0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = CodedOutputStream.S(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iS += CodedOutputStream.F((k0) list.get(i11), y0Var);
        }
        return iS;
    }

    static int q(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iR) : iR + (size * CodedOutputStream.S(i10));
    }

    static int r(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iN = 0;
            while (i10 < size) {
                iN += CodedOutputStream.N(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iN;
        }
        u uVar = (u) list;
        int iN2 = 0;
        while (i10 < size) {
            iN2 += CodedOutputStream.N(uVar.getInt(i10));
            i10++;
        }
        return iN2;
    }

    static int s(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iT) : iT + (size * CodedOutputStream.S(i10));
    }

    static int t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c0)) {
            int iP = 0;
            while (i10 < size) {
                iP += CodedOutputStream.P(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iP;
        }
        c0 c0Var = (c0) list;
        int iP2 = 0;
        while (i10 < size) {
            iP2 += CodedOutputStream.P(c0Var.m(i10));
            i10++;
        }
        return iP2;
    }

    static int u(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iS = CodedOutputStream.S(i10) * size;
        if (!(list instanceof a0)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iS += obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.R((String) obj);
                i11++;
            }
            return iS;
        }
        a0 a0Var = (a0) list;
        while (i11 < size) {
            Object objO = a0Var.o(i11);
            iS += objO instanceof ByteString ? CodedOutputStream.i((ByteString) objO) : CodedOutputStream.R((String) objO);
            i11++;
        }
        return iS;
    }

    static int v(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iW) : iW + (size * CodedOutputStream.S(i10));
    }

    static int w(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iU = 0;
            while (i10 < size) {
                iU += CodedOutputStream.U(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iU;
        }
        u uVar = (u) list;
        int iU2 = 0;
        while (i10 < size) {
            iU2 += CodedOutputStream.U(uVar.getInt(i10));
            i10++;
        }
        return iU2;
    }

    static int x(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z10 ? CodedOutputStream.S(i10) + CodedOutputStream.A(iY) : iY + (size * CodedOutputStream.S(i10));
    }

    static int y(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c0)) {
            int iW = 0;
            while (i10 < size) {
                iW += CodedOutputStream.W(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iW;
        }
        c0 c0Var = (c0) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += CodedOutputStream.W(c0Var.m(i10));
            i10++;
        }
        return iW2;
    }

    static Object z(Object obj, int i10, List list, v.d dVar, Object obj2, e1 e1Var) {
        if (dVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    obj2 = J(obj, i10, iIntValue, obj2, e1Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (dVar.findValueByNumber(iIntValue2) != null) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = J(obj, i10, iIntValue2, obj2, e1Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }
}
