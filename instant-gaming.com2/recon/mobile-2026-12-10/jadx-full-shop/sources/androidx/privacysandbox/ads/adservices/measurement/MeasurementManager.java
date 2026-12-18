package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MeasurementManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f4045a = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final MeasurementManager a(final Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            r1.b bVar = r1.b.f17098a;
            bVar.a();
            if (bVar.a() >= 5) {
                return new f(context);
            }
            if (bVar.b() >= 9) {
                return (MeasurementManager) r1.c.f17101a.a(context, "MeasurementManager", new m8.l() { // from class: androidx.privacysandbox.ads.adservices.measurement.MeasurementManager$Companion$obtain$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // m8.l
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final c invoke(Context it) {
                        kotlin.jvm.internal.j.f(it, "it");
                        return new c(context);
                    }
                });
            }
            return null;
        }

        private Companion() {
        }
    }

    public abstract Object a(a aVar, e8.c cVar);

    public abstract Object b(e8.c cVar);

    public abstract Object c(Uri uri, InputEvent inputEvent, e8.c cVar);

    public abstract Object d(k kVar, e8.c cVar);

    public abstract Object e(Uri uri, e8.c cVar);

    public abstract Object f(l lVar, e8.c cVar);

    public abstract Object g(m mVar, e8.c cVar);
}
