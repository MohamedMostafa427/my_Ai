package n2;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface u1 {
    void a(t1 t1Var);

    List b(String str);

    default void c(String id, Set tags) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(tags, "tags");
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            a(new t1((String) it.next(), id));
        }
    }

    void d(String str);
}
