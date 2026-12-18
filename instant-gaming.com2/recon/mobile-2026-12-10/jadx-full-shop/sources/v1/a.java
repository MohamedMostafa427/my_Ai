package v1;

import a2.c;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a(c cVar);

    default void b(z1.b connection) {
        j.f(connection, "connection");
        if (connection instanceof androidx.room.driver.a) {
            a(((androidx.room.driver.a) connection).a());
        }
    }
}
