package j9;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final void a(i9.a json, l writer, d9.c serializer, Object obj) {
        kotlin.jvm.internal.j.f(json, "json");
        kotlin.jvm.internal.j.f(writer, "writer");
        kotlin.jvm.internal.j.f(serializer, "serializer");
        new u(writer, json, WriteMode.OBJ, new i9.d[WriteMode.b().size()]).p(serializer, obj);
    }
}
