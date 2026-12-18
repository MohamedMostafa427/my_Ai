package j9;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {
    public static final f9.d a(f9.d dVar, k9.b module) {
        f9.d dVarA;
        kotlin.jvm.internal.j.f(dVar, "<this>");
        kotlin.jvm.internal.j.f(module, "module");
        if (!kotlin.jvm.internal.j.a(dVar.e(), f9.f.a.f13423a)) {
            return dVar.isInline() ? a(dVar.i(0), module) : dVar;
        }
        f9.d dVarB = f9.a.b(module, dVar);
        return (dVarB == null || (dVarA = a(dVarB, module)) == null) ? dVar : dVarA;
    }

    public static final WriteMode b(i9.a aVar, f9.d desc) {
        kotlin.jvm.internal.j.f(aVar, "<this>");
        kotlin.jvm.internal.j.f(desc, "desc");
        f9.f fVarE = desc.e();
        if (fVarE instanceof f9.b) {
            return WriteMode.POLY_OBJ;
        }
        if (kotlin.jvm.internal.j.a(fVarE, f9.g.b.f13426a)) {
            return WriteMode.LIST;
        }
        if (!kotlin.jvm.internal.j.a(fVarE, f9.g.c.f13427a)) {
            return WriteMode.OBJ;
        }
        f9.d dVarA = a(desc.i(0), aVar.d());
        f9.f fVarE2 = dVarA.e();
        if ((fVarE2 instanceof f9.c) || kotlin.jvm.internal.j.a(fVarE2, f9.f.b.f13424a)) {
            return WriteMode.MAP;
        }
        if (aVar.c().c()) {
            return WriteMode.LIST;
        }
        throw m.b(dVarA);
    }
}
