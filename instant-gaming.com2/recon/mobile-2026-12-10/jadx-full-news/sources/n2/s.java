package n2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface s {
    List a();

    void b(r rVar);

    default r c(z id) {
        kotlin.jvm.internal.k.f(id, "id");
        return e(id.b(), id.a());
    }

    void d(String str);

    r e(String str, int i10);
}
