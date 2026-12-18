package i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0176a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f13627a;

        public C0176a(Object obj) {
            this.f13627a = obj;
        }

        public final Object a() {
            return this.f13627a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0176a b(Context context, Object obj) {
        k.f(context, "context");
        return null;
    }

    public abstract Object c(int i10, Intent intent);
}
