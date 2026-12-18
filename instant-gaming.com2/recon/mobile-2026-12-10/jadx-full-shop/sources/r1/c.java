package r1;

import android.content.Context;
import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17101a = new c();

    private c() {
    }

    public final Object a(Context context, String tag, l manager) {
        j.f(context, "context");
        j.f(tag, "tag");
        j.f(manager, "manager");
        try {
            return manager.invoke(context);
        } catch (NoClassDefFoundError unused) {
            b.f17098a.b();
            return null;
        }
    }
}
