package v4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static d f(Object obj) {
        return new a(null, obj, Priority.DEFAULT, null, null);
    }

    public static d g(Object obj, f fVar) {
        return new a(null, obj, Priority.DEFAULT, fVar, null);
    }

    public static d h(Object obj) {
        return new a(null, obj, Priority.HIGHEST, null, null);
    }

    public abstract Integer a();

    public abstract e b();

    public abstract Object c();

    public abstract Priority d();

    public abstract f e();
}
