package v1;

import a2.c;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a(c cVar);

    default void b(z1.b connection) {
        k.f(connection, "connection");
        if (connection instanceof androidx.room.driver.a) {
            a(((androidx.room.driver.a) connection).a());
        }
    }
}
