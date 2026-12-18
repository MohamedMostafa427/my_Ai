package androidx.lifecycle;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements d2.a {
    @Override // d2.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n a(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        kotlin.jvm.internal.j.e(aVarE, "getInstance(...)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        k.a(context);
        z.b bVar = z.f3974m;
        bVar.b(context);
        return bVar.a();
    }

    @Override // d2.a
    public List dependencies() {
        return kotlin.collections.k.l();
    }
}
