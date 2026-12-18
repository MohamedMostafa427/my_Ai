package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class p extends o {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12776a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f12776a = iArr;
            try {
                iArr[WireFormat.FieldType.f12573a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12776a[WireFormat.FieldType.f12574c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12776a[WireFormat.FieldType.f12575e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12776a[WireFormat.FieldType.f12576h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12776a[WireFormat.FieldType.f12577i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12776a[WireFormat.FieldType.f12578j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12776a[WireFormat.FieldType.f12579k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12776a[WireFormat.FieldType.f12580l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12776a[WireFormat.FieldType.f12585q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12776a[WireFormat.FieldType.f12587s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12776a[WireFormat.FieldType.f12588t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12776a[WireFormat.FieldType.f12589u.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12776a[WireFormat.FieldType.f12590v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12776a[WireFormat.FieldType.f12586r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12776a[WireFormat.FieldType.f12584p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f12776a[WireFormat.FieldType.f12581m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f12776a[WireFormat.FieldType.f12582n.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f12776a[WireFormat.FieldType.f12583o.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    p() {
    }

    @Override // com.google.protobuf.o
    int a(Map.Entry entry) {
        return ((GeneratedMessageLite.c) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.o
    Object b(n nVar, k0 k0Var, int i10) {
        return nVar.a(k0Var, i10);
    }

    @Override // com.google.protobuf.o
    r c(Object obj) {
        android.support.v4.media.a.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.o
    r d(Object obj) {
        android.support.v4.media.a.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.o
    boolean e(k0 k0Var) {
        return false;
    }

    @Override // com.google.protobuf.o
    void f(Object obj) {
        c(obj).s();
    }

    @Override // com.google.protobuf.o
    Object g(Object obj, x0 x0Var, Object obj2, n nVar, r rVar, Object obj3, e1 e1Var) {
        Object objValueOf;
        Object objH;
        ArrayList arrayList;
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj2;
        int iD = dVar.d();
        if (dVar.f12551d.e() && dVar.f12551d.p()) {
            switch (a.f12776a[dVar.b().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    x0Var.F(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    x0Var.A(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    x0Var.m(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    x0Var.k(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    x0Var.o(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    x0Var.I(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    x0Var.r(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    x0Var.u(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    x0Var.g(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    x0Var.e(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    x0Var.n(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    x0Var.b(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    x0Var.f(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    x0Var.p(arrayList);
                    obj3 = a1.z(obj, iD, arrayList, dVar.f12551d.b(), obj3, e1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.f12551d.f());
            }
            rVar.w(dVar.f12551d, arrayList);
            return obj3;
        }
        if (dVar.b() != WireFormat.FieldType.f12586r) {
            switch (a.f12776a[dVar.b().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(x0Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(x0Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(x0Var.G());
                    break;
                case 4:
                    objValueOf = Long.valueOf(x0Var.c());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(x0Var.B());
                    break;
                case 6:
                    objValueOf = Long.valueOf(x0Var.d());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(x0Var.h());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(x0Var.i());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(x0Var.l());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(x0Var.D());
                    break;
                case 11:
                    objValueOf = Long.valueOf(x0Var.j());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(x0Var.s());
                    break;
                case 13:
                    objValueOf = Long.valueOf(x0Var.t());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = x0Var.z();
                    break;
                case 16:
                    objValueOf = x0Var.v();
                    break;
                case 17:
                    if (!dVar.e()) {
                        Object objH2 = rVar.h(dVar.f12551d);
                        if (objH2 instanceof GeneratedMessageLite) {
                            y0 y0VarD = u0.a().d(objH2);
                            if (!((GeneratedMessageLite) objH2).isMutable()) {
                                Object objF = y0VarD.f();
                                y0VarD.a(objF, objH2);
                                rVar.w(dVar.f12551d, objF);
                                objH2 = objF;
                            }
                            x0Var.L(objH2, y0VarD, nVar);
                            return obj3;
                        }
                    }
                    objValueOf = x0Var.N(dVar.c().getClass(), nVar);
                    break;
                case 18:
                    if (!dVar.e()) {
                        Object objH3 = rVar.h(dVar.f12551d);
                        if (objH3 instanceof GeneratedMessageLite) {
                            y0 y0VarD2 = u0.a().d(objH3);
                            if (!((GeneratedMessageLite) objH3).isMutable()) {
                                Object objF2 = y0VarD2.f();
                                y0VarD2.a(objF2, objH3);
                                rVar.w(dVar.f12551d, objF2);
                                objH3 = objF2;
                            }
                            x0Var.O(objH3, y0VarD2, nVar);
                            return obj3;
                        }
                    }
                    objValueOf = x0Var.K(dVar.c().getClass(), nVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iB = x0Var.B();
            if (dVar.f12551d.b().findValueByNumber(iB) == null) {
                return a1.J(obj, iD, iB, obj3, e1Var);
            }
            objValueOf = Integer.valueOf(iB);
        }
        if (dVar.e()) {
            rVar.a(dVar.f12551d, objValueOf);
            return obj3;
        }
        int i10 = a.f12776a[dVar.b().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objH = rVar.h(dVar.f12551d)) != null) {
            objValueOf = v.h(objH, objValueOf);
        }
        rVar.w(dVar.f12551d, objValueOf);
        return obj3;
    }

    @Override // com.google.protobuf.o
    void h(x0 x0Var, Object obj, n nVar, r rVar) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        rVar.w(dVar.f12551d, x0Var.K(dVar.c().getClass(), nVar));
    }

    @Override // com.google.protobuf.o
    void i(ByteString byteString, Object obj, n nVar, r rVar) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        k0.a aVarNewBuilderForType = dVar.c().newBuilderForType();
        h hVarV = byteString.v();
        aVarNewBuilderForType.mergeFrom(hVarV, nVar);
        rVar.w(dVar.f12551d, aVarNewBuilderForType.buildPartial());
        hVarV.a(0);
    }

    @Override // com.google.protobuf.o
    void j(Writer writer, Map.Entry entry) {
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) entry.getKey();
        if (!cVar.e()) {
            switch (a.f12776a[cVar.f().ordinal()]) {
                case 1:
                    writer.e(cVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.A(cVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.n(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.l(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.r(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.h(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.d(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.o(cVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.b(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.p(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.u(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.H(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.z(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.r(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.N(cVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.k(cVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.M(cVar.getNumber(), entry.getValue(), u0.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.L(cVar.getNumber(), entry.getValue(), u0.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f12776a[cVar.f().ordinal()]) {
            case 1:
                a1.O(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 2:
                a1.S(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 3:
                a1.V(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 4:
                a1.d0(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 5:
                a1.U(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 6:
                a1.R(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 7:
                a1.Q(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 8:
                a1.M(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 9:
                a1.c0(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 10:
                a1.X(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 11:
                a1.Y(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 12:
                a1.Z(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 13:
                a1.a0(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 14:
                a1.U(cVar.getNumber(), (List) entry.getValue(), writer, cVar.p());
                break;
            case 15:
                a1.N(cVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                a1.b0(cVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    a1.T(cVar.getNumber(), (List) entry.getValue(), writer, u0.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    a1.W(cVar.getNumber(), (List) entry.getValue(), writer, u0.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
