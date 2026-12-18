package n2;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface u1 {
    void a(t1 t1Var);

    List b(String str);

    default void c(String id, Set tags) {
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(tags, "tags");
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            a(new t1((String) it.next(), id));
        }
    }

    void d(String str);
}
