package r1;

import android.content.Context;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17085a = new c();

    private c() {
    }

    public final Object a(Context context, String tag, l manager) {
        k.f(context, "context");
        k.f(tag, "tag");
        k.f(manager, "manager");
        try {
            return manager.invoke(context);
        } catch (NoClassDefFoundError unused) {
            b.f17082a.b();
            return null;
        }
    }
}
