package a2;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
