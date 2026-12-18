package i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0177a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f13644a;

        public C0177a(Object obj) {
            this.f13644a = obj;
        }

        public final Object a() {
            return this.f13644a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0177a b(Context context, Object obj) {
        j.f(context, "context");
        return null;
    }

    public abstract Object c(int i10, Intent intent);
}
