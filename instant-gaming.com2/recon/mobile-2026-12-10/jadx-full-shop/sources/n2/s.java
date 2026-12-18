package n2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface s {
    List a();

    void b(r rVar);

    default r c(z id) {
        kotlin.jvm.internal.j.f(id, "id");
        return e(id.b(), id.a());
    }

    void d(String str);

    r e(String str, int i10);
}
