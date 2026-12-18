package com.google.protobuf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r f12765d = new r(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b1 f12766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12768c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12770b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f12770b = iArr;
            try {
                iArr[WireFormat.FieldType.f12559a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12770b[WireFormat.FieldType.f12560c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12770b[WireFormat.FieldType.f12561e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12770b[WireFormat.FieldType.f12562h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12770b[WireFormat.FieldType.f12563i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12770b[WireFormat.FieldType.f12564j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12770b[WireFormat.FieldType.f12565k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12770b[WireFormat.FieldType.f12566l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12770b[WireFormat.FieldType.f12568n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12770b[WireFormat.FieldType.f12569o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12770b[WireFormat.FieldType.f12567m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12770b[WireFormat.FieldType.f12570p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12770b[WireFormat.FieldType.f12571q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12770b[WireFormat.FieldType.f12573s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12770b[WireFormat.FieldType.f12574t.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f12770b[WireFormat.FieldType.f12575u.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f12770b[WireFormat.FieldType.f12576v.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f12770b[WireFormat.FieldType.f12572r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f12769a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f12769a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f12769a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f12769a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f12769a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f12769a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f12769a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f12769a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f12769a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b extends Comparable {
        k0.a J(k0.a aVar, k0 k0Var);

        boolean e();

        WireFormat.FieldType f();

        int getNumber();

        boolean p();

        WireFormat.JavaType w0();
    }

    private r() {
        this.f12766a = b1.r(16);
    }

    private static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int d(WireFormat.FieldType fieldType, int i10, Object obj) {
        int iS = CodedOutputStream.S(i10);
        if (fieldType == WireFormat.FieldType.f12568n) {
            iS *= 2;
        }
        return iS + e(fieldType, obj);
    }

    static int e(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f12770b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.W(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u((k0) obj);
            case 10:
                return CodedOutputStream.E((k0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.R((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.g((byte[]) obj);
            case 13:
                return CodedOutputStream.U(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.J(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.L(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.N(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.P(((Long) obj).longValue());
            case 18:
                return obj instanceof v.c ? CodedOutputStream.m(((v.c) obj).getNumber()) : CodedOutputStream.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b bVar, Object obj) {
        WireFormat.FieldType fieldTypeF = bVar.f();
        int number = bVar.getNumber();
        if (!bVar.e()) {
            return d(fieldTypeF, number, obj);
        }
        List list = (List) obj;
        int iD = 0;
        if (!bVar.p()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iD += d(fieldTypeF, number, it.next());
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iD += e(fieldTypeF, it2.next());
        }
        return CodedOutputStream.S(number) + iD + CodedOutputStream.U(iD);
    }

    private int j(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        return (bVar.w0() != WireFormat.JavaType.MESSAGE || bVar.e() || bVar.p()) ? f(bVar, value) : CodedOutputStream.B(((b) entry.getKey()).getNumber(), (k0) value);
    }

    static int l(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.b();
    }

    private static boolean o(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.w0() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (!bVar.e()) {
            return p(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!p(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean p(Object obj) {
        if (obj instanceof l0) {
            return ((l0) obj).isInitialized();
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean q(WireFormat.FieldType fieldType, Object obj) {
        v.a(obj);
        switch (a.f12769a[fieldType.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof v.c);
            case 9:
                return obj instanceof k0;
            default:
                return false;
        }
    }

    private void u(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.e()) {
            Object objH = h(bVar);
            if (objH == null) {
                objH = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objH).add(c(it.next()));
            }
            this.f12766a.s(bVar, objH);
            return;
        }
        if (bVar.w0() != WireFormat.JavaType.MESSAGE) {
            this.f12766a.s(bVar, c(value));
            return;
        }
        Object objH2 = h(bVar);
        if (objH2 == null) {
            this.f12766a.s(bVar, c(value));
        } else {
            this.f12766a.s(bVar, bVar.J(((k0) objH2).toBuilder(), (k0) value).build());
        }
    }

    public static r v() {
        return new r();
    }

    private void x(b bVar, Object obj) {
        if (!q(bVar.f(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.f().a(), obj.getClass().getName()));
        }
    }

    static void y(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) {
        if (fieldType == WireFormat.FieldType.f12568n) {
            codedOutputStream.x0(i10, (k0) obj);
        } else {
            codedOutputStream.T0(i10, l(fieldType, false));
            z(codedOutputStream, fieldType, obj);
        }
    }

    static void z(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.f12770b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.o0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.w0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.E0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.X0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.C0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.u0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.s0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.i0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.z0((k0) obj);
                break;
            case 10:
                codedOutputStream.G0((k0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.S0((String) obj);
                } else {
                    codedOutputStream.m0((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.j0((byte[]) obj);
                } else {
                    codedOutputStream.m0((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.V0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.K0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.M0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.O0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.Q0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof v.c)) {
                    codedOutputStream.q0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.q0(((v.c) obj).getNumber());
                }
                break;
        }
    }

    public void a(b bVar, Object obj) {
        List arrayList;
        if (!bVar.e()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        x(bVar, obj);
        Object objH = h(bVar);
        if (objH == null) {
            arrayList = new ArrayList();
            this.f12766a.s(bVar, arrayList);
        } else {
            arrayList = (List) objH;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r clone() {
        r rVarV = v();
        for (int i10 = 0; i10 < this.f12766a.l(); i10++) {
            Map.Entry entryK = this.f12766a.k(i10);
            rVarV.w((b) entryK.getKey(), entryK.getValue());
        }
        for (Map.Entry entry : this.f12766a.n()) {
            rVarV.w((b) entry.getKey(), entry.getValue());
        }
        rVarV.f12768c = this.f12768c;
        return rVarV;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f12766a.equals(((r) obj).f12766a);
        }
        return false;
    }

    Iterator g() {
        return this.f12768c ? new x.b(this.f12766a.i().iterator()) : this.f12766a.i().iterator();
    }

    public Object h(b bVar) {
        return this.f12766a.get(bVar);
    }

    public int hashCode() {
        return this.f12766a.hashCode();
    }

    public int i() {
        int iJ = 0;
        for (int i10 = 0; i10 < this.f12766a.l(); i10++) {
            iJ += j(this.f12766a.k(i10));
        }
        Iterator it = this.f12766a.n().iterator();
        while (it.hasNext()) {
            iJ += j((Map.Entry) it.next());
        }
        return iJ;
    }

    public int k() {
        int iF = 0;
        for (int i10 = 0; i10 < this.f12766a.l(); i10++) {
            Map.Entry entryK = this.f12766a.k(i10);
            iF += f((b) entryK.getKey(), entryK.getValue());
        }
        for (Map.Entry entry : this.f12766a.n()) {
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean m() {
        return this.f12766a.isEmpty();
    }

    public boolean n() {
        for (int i10 = 0; i10 < this.f12766a.l(); i10++) {
            if (!o(this.f12766a.k(i10))) {
                return false;
            }
        }
        Iterator it = this.f12766a.n().iterator();
        while (it.hasNext()) {
            if (!o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator r() {
        return this.f12768c ? new x.b(this.f12766a.entrySet().iterator()) : this.f12766a.entrySet().iterator();
    }

    public void s() {
        if (this.f12767b) {
            return;
        }
        for (int i10 = 0; i10 < this.f12766a.l(); i10++) {
            Map.Entry entryK = this.f12766a.k(i10);
            if (entryK.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryK.getValue()).makeImmutable();
            }
        }
        this.f12766a.q();
        this.f12767b = true;
    }

    public void t(r rVar) {
        for (int i10 = 0; i10 < rVar.f12766a.l(); i10++) {
            u(rVar.f12766a.k(i10));
        }
        Iterator it = rVar.f12766a.n().iterator();
        while (it.hasNext()) {
            u((Map.Entry) it.next());
        }
    }

    public void w(b bVar, Object obj) {
        if (!bVar.e()) {
            x(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                x(bVar, obj2);
            }
            obj = arrayList;
        }
        this.f12766a.s(bVar, obj);
    }

    private r(boolean z10) {
        this(b1.r(0));
        s();
    }

    private r(b1 b1Var) {
        this.f12766a = b1Var;
        s();
    }
}
