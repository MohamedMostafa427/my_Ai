package j9;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {
    public static final f9.d a(f9.d dVar, k9.b module) {
        f9.d dVarA;
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(module, "module");
        if (!kotlin.jvm.internal.k.a(dVar.e(), f9.f.a.f13406a)) {
            return dVar.isInline() ? a(dVar.i(0), module) : dVar;
        }
        f9.d dVarB = f9.a.b(module, dVar);
        return (dVarB == null || (dVarA = a(dVarB, module)) == null) ? dVar : dVarA;
    }

    public static final WriteMode b(i9.a aVar, f9.d desc) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        kotlin.jvm.internal.k.f(desc, "desc");
        f9.f fVarE = desc.e();
        if (fVarE instanceof f9.b) {
            return WriteMode.POLY_OBJ;
        }
        if (kotlin.jvm.internal.k.a(fVarE, f9.g.b.f13409a)) {
            return WriteMode.LIST;
        }
        if (!kotlin.jvm.internal.k.a(fVarE, f9.g.c.f13410a)) {
            return WriteMode.OBJ;
        }
        f9.d dVarA = a(desc.i(0), aVar.d());
        f9.f fVarE2 = dVarA.e();
        if ((fVarE2 instanceof f9.c) || kotlin.jvm.internal.k.a(fVarE2, f9.f.b.f13407a)) {
            return WriteMode.MAP;
        }
        if (aVar.c().c()) {
            return WriteMode.LIST;
        }
        throw m.b(dVarA);
    }
}
