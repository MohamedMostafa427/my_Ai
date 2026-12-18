package a2;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {
    g B(String str);

    default void G() {
        q();
    }

    void N();

    void O(String str, Object[] objArr);

    void P();

    int Q(String str, int i10, ContentValues contentValues, String str2, Object[] objArr);

    void Y();

    Cursor e0(f fVar);

    boolean isOpen();

    String n0();

    boolean p0();

    void q();

    List t();

    void v(String str);

    boolean v0();
}
