package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final o f3260d = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f3261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3263c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3265b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f3265b = iArr;
            try {
                iArr[WireFormat.FieldType.f3148a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3265b[WireFormat.FieldType.f3149c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3265b[WireFormat.FieldType.f3150e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3265b[WireFormat.FieldType.f3151h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3265b[WireFormat.FieldType.f3152i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3265b[WireFormat.FieldType.f3153j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3265b[WireFormat.FieldType.f3154k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3265b[WireFormat.FieldType.f3155l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3265b[WireFormat.FieldType.f3157n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3265b[WireFormat.FieldType.f3158o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3265b[WireFormat.FieldType.f3156m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3265b[WireFormat.FieldType.f3159p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3265b[WireFormat.FieldType.f3160q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3265b[WireFormat.FieldType.f3162s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3265b[WireFormat.FieldType.f3163t.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3265b[WireFormat.FieldType.f3164u.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3265b[WireFormat.FieldType.f3165v.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3265b[WireFormat.FieldType.f3161r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f3264a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3264a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3264a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3264a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3264a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3264a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3264a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3264a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f3264a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b extends Comparable {
        boolean e();

        WireFormat.FieldType f();

        int getNumber();

        boolean p();
    }

    private o() {
        this.f3261a = s0.r();
    }

    static int b(WireFormat.FieldType fieldType, int i10, Object obj) {
        int iO = CodedOutputStream.O(i10);
        if (fieldType == WireFormat.FieldType.f3157n) {
            iO *= 2;
        }
        return iO + c(fieldType, obj);
    }

    static int c(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f3265b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.i(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.q(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.x(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.v(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.o(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.d(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.s((c0) obj);
            case 10:
                return CodedOutputStream.A((c0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.N((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.e((byte[]) obj);
            case 13:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.F(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.H(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.J(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.L(((Long) obj).longValue());
            case 18:
                return CodedOutputStream.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        WireFormat.FieldType fieldTypeF = bVar.f();
        int number = bVar.getNumber();
        if (!bVar.e()) {
            return b(fieldTypeF, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.p()) {
            int iB = 0;
            while (i10 < size) {
                iB += b(fieldTypeF, number, list.get(i10));
                i10++;
            }
            return iB;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iC = 0;
        while (i10 < size) {
            iC += c(fieldTypeF, list.get(i10));
            i10++;
        }
        return CodedOutputStream.O(number) + iC + CodedOutputStream.Q(iC);
    }

    private int g(Map.Entry entry) {
        android.support.v4.media.a.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.b();
    }

    private static boolean l(Map.Entry entry) {
        android.support.v4.media.a.a(entry.getKey());
        throw null;
    }

    private static boolean m(WireFormat.FieldType fieldType, Object obj) {
        q.a(obj);
        switch (a.f3264a[fieldType.a().ordinal()]) {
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
                return obj instanceof Integer;
            case 9:
                return obj instanceof c0;
            default:
                return false;
        }
    }

    private void q(Map.Entry entry) {
        android.support.v4.media.a.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static o r() {
        return new o();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.f(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.f().a(), obj.getClass().getName()));
        }
    }

    static void u(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) {
        if (fieldType == WireFormat.FieldType.f3157n) {
            codedOutputStream.q0(i10, (c0) obj);
        } else {
            codedOutputStream.M0(i10, i(fieldType, false));
            v(codedOutputStream, fieldType, obj);
        }
    }

    static void v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.f3265b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.h0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.p0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.x0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.Q0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.v0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.n0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.l0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.b0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.s0((c0) obj);
                break;
            case 10:
                codedOutputStream.z0((c0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.L0((String) obj);
                } else {
                    codedOutputStream.f0((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.c0((byte[]) obj);
                } else {
                    codedOutputStream.f0((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.O0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.D0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.F0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.H0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.J0(((Long) obj).longValue());
                break;
            case 18:
                codedOutputStream.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public o clone() {
        o oVarR = r();
        int iL = this.f3261a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry entryK = this.f3261a.k(i10);
            android.support.v4.media.a.a(entryK.getKey());
            oVarR.s(null, entryK.getValue());
        }
        for (Map.Entry entry : this.f3261a.n()) {
            android.support.v4.media.a.a(entry.getKey());
            oVarR.s(null, entry.getValue());
        }
        oVarR.f3263c = this.f3263c;
        return oVarR;
    }

    Iterator e() {
        if (j()) {
            return Collections.emptyIterator();
        }
        return this.f3263c ? new r(this.f3261a.i().iterator()) : this.f3261a.i().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return this.f3261a.equals(((o) obj).f3261a);
        }
        return false;
    }

    public int f() {
        int iL = this.f3261a.l();
        int iG = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iG += g(this.f3261a.k(i10));
        }
        Iterator it = this.f3261a.n().iterator();
        while (it.hasNext()) {
            iG += g((Map.Entry) it.next());
        }
        return iG;
    }

    public int h() {
        int iL = this.f3261a.l();
        int iD = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry entryK = this.f3261a.k(i10);
            android.support.v4.media.a.a(entryK.getKey());
            iD += d(null, entryK.getValue());
        }
        for (Map.Entry entry : this.f3261a.n()) {
            android.support.v4.media.a.a(entry.getKey());
            iD += d(null, entry.getValue());
        }
        return iD;
    }

    public int hashCode() {
        return this.f3261a.hashCode();
    }

    boolean j() {
        return this.f3261a.isEmpty();
    }

    public boolean k() {
        int iL = this.f3261a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            if (!l(this.f3261a.k(i10))) {
                return false;
            }
        }
        Iterator it = this.f3261a.n().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        if (j()) {
            return Collections.emptyIterator();
        }
        return this.f3263c ? new r(this.f3261a.entrySet().iterator()) : this.f3261a.entrySet().iterator();
    }

    public void o() {
        if (this.f3262b) {
            return;
        }
        int iL = this.f3261a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry entryK = this.f3261a.k(i10);
            if (entryK.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryK.getValue()).z();
            }
        }
        this.f3261a.q();
        this.f3262b = true;
    }

    public void p(o oVar) {
        int iL = oVar.f3261a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            q(oVar.f3261a.k(i10));
        }
        Iterator it = oVar.f3261a.n().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.e()) {
            t(bVar, obj);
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
                t(bVar, obj2);
            }
            obj = arrayList;
        }
        this.f3261a.s(bVar, obj);
    }

    private o(boolean z10) {
        this(s0.r());
        o();
    }

    private o(s0 s0Var) {
        this.f3261a = s0Var;
        o();
    }
}
