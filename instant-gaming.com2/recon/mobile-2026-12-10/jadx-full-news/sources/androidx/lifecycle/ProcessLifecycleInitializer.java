package androidx.lifecycle;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements d2.a {
    @Override // d2.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n a(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        kotlin.jvm.internal.k.e(aVarE, "getInstance(...)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        k.a(context);
        z.b bVar = z.f3979m;
        bVar.b(context);
        return bVar.a();
    }

    @Override // d2.a
    public List dependencies() {
        return kotlin.collections.k.l();
    }
}
