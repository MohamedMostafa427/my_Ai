package v4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
