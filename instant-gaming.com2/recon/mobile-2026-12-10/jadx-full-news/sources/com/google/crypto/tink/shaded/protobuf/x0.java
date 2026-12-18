package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f11823a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f11824b = B(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a1 f11825c = B(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a1 f11826d = new c1();

    private static Class A() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static a1 B(boolean z10) {
        try {
            Class clsC = C();
            if (clsC == null) {
                return null;
            }
            return (a1) clsC.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(o oVar, Object obj, Object obj2) {
        r rVarC = oVar.c(obj2);
        if (rVarC.d()) {
            return;
        }
        oVar.d(obj).h(rVarC);
    }

    static void E(c0 c0Var, Object obj, Object obj2, long j10) {
        e1.R(obj, j10, c0Var.a(e1.C(obj, j10), e1.C(obj2, j10)));
    }

    static void F(a1 a1Var, Object obj, Object obj2) {
        a1Var.p(obj, a1Var.k(a1Var.g(obj), a1Var.g(obj2)));
    }

    public static a1 G() {
        return f11824b;
    }

    public static a1 H() {
        return f11825c;
    }

    public static void I(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f11823a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    static boolean J(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object K(Object obj, int i10, int i11, Object obj2, a1 a1Var) {
        if (obj2 == null) {
            obj2 = a1Var.f(obj);
        }
        a1Var.e(obj2, i10, i11);
        return obj2;
    }

    public static a1 L() {
        return f11826d;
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

    public static void T(int i10, List list, Writer writer, v0 v0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.M(i10, list, v0Var);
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

    public static void W(int i10, List list, Writer writer, v0 v0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.N(i10, list, v0Var);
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
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(size) : size * CodedOutputStream.d(i10, true);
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
        int iL = size * CodedOutputStream.L(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iL += CodedOutputStream.g((ByteString) list.get(i11));
        }
        return iL;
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
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iE) : iE + (size * CodedOutputStream.L(i10));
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
            int iK = 0;
            while (i10 < size) {
                iK += CodedOutputStream.k(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iK;
        }
        u uVar = (u) list;
        int iK2 = 0;
        while (i10 < size) {
            iK2 += CodedOutputStream.k(uVar.getInt(i10));
            i10++;
        }
        return iK2;
    }

    static int f(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(size * 4) : size * CodedOutputStream.l(i10, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(size * 8) : size * CodedOutputStream.n(i10, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i10, List list, v0 v0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iR += CodedOutputStream.r(i10, (h0) list.get(i11), v0Var);
        }
        return iR;
    }

    static int k(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iL) : iL + (size * CodedOutputStream.L(i10));
    }

    static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iU = 0;
            while (i10 < size) {
                iU += CodedOutputStream.u(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iU;
        }
        u uVar = (u) list;
        int iU2 = 0;
        while (i10 < size) {
            iU2 += CodedOutputStream.u(uVar.getInt(i10));
            i10++;
        }
        return iU2;
    }

    static int m(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iN) : iN + (list.size() * CodedOutputStream.L(i10));
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iW = 0;
            while (i10 < size) {
                iW += CodedOutputStream.w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iW;
        }
        z zVar = (z) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += CodedOutputStream.w(zVar.f(i10));
            i10++;
        }
        return iW2;
    }

    static int o(int i10, Object obj, v0 v0Var) {
        return CodedOutputStream.y(i10, (h0) obj, v0Var);
    }

    static int p(int i10, List list, v0 v0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = CodedOutputStream.L(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iL += CodedOutputStream.z((h0) list.get(i11), v0Var);
        }
        return iL;
    }

    static int q(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iR) : iR + (size * CodedOutputStream.L(i10));
    }

    static int r(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u)) {
            int iG = 0;
            while (i10 < size) {
                iG += CodedOutputStream.G(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iG;
        }
        u uVar = (u) list;
        int iG2 = 0;
        while (i10 < size) {
            iG2 += CodedOutputStream.G(uVar.getInt(i10));
            i10++;
        }
        return iG2;
    }

    static int s(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iT) : iT + (size * CodedOutputStream.L(i10));
    }

    static int t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int I = 0;
            while (i10 < size) {
                I += CodedOutputStream.I(((Long) list.get(i10)).longValue());
                i10++;
            }
            return I;
        }
        z zVar = (z) list;
        int I2 = 0;
        while (i10 < size) {
            I2 += CodedOutputStream.I(zVar.f(i10));
            i10++;
        }
        return I2;
    }

    static int u(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iL = CodedOutputStream.L(i10) * size;
        if (!(list instanceof x)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iL += obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.K((String) obj);
                i11++;
            }
            return iL;
        }
        x xVar = (x) list;
        while (i11 < size) {
            Object objO = xVar.o(i11);
            iL += objO instanceof ByteString ? CodedOutputStream.g((ByteString) objO) : CodedOutputStream.K((String) objO);
            i11++;
        }
        return iL;
    }

    static int v(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iW) : iW + (size * CodedOutputStream.L(i10));
    }

    static int w(List list) {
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

    static int x(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z10 ? CodedOutputStream.L(i10) + CodedOutputStream.x(iY) : iY + (size * CodedOutputStream.L(i10));
    }

    static int y(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iP = 0;
            while (i10 < size) {
                iP += CodedOutputStream.P(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iP;
        }
        z zVar = (z) list;
        int iP2 = 0;
        while (i10 < size) {
            iP2 += CodedOutputStream.P(zVar.f(i10));
            i10++;
        }
        return iP2;
    }

    static Object z(Object obj, int i10, List list, v.c cVar, Object obj2, a1 a1Var) {
        if (cVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!cVar.isInRange(iIntValue)) {
                    obj2 = K(obj, i10, iIntValue, obj2, a1Var);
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
            if (cVar.isInRange(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = K(obj, i10, iIntValue2, obj2, a1Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }
}
