package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f5352a = new o();

    private o() {
    }

    private final boolean c(Activity activity, androidx.window.core.b bVar) {
        Rect rectA = c0.f5338a.a(activity).a();
        if (bVar.e()) {
            return false;
        }
        if (bVar.d() != rectA.width() && bVar.a() != rectA.height()) {
            return false;
        }
        if (bVar.d() >= rectA.width() || bVar.a() >= rectA.height()) {
            return (bVar.d() == rectA.width() && bVar.a() == rectA.height()) ? false : true;
        }
        return false;
    }

    public final p a(Activity activity, FoldingFeature oemFeature) {
        q.b bVarA;
        p.b bVar;
        kotlin.jvm.internal.j.f(activity, "activity");
        kotlin.jvm.internal.j.f(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            bVarA = q.b.f5365b.a();
        } else {
            if (type != 2) {
                return null;
            }
            bVarA = q.b.f5365b.b();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            bVar = p.b.f5358c;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = p.b.f5359d;
        }
        Rect bounds = oemFeature.getBounds();
        kotlin.jvm.internal.j.e(bounds, "oemFeature.bounds");
        if (!c(activity, new androidx.window.core.b(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        kotlin.jvm.internal.j.e(bounds2, "oemFeature.bounds");
        return new q(new androidx.window.core.b(bounds2), bVarA, bVar);
    }

    public final x b(Activity activity, WindowLayoutInfo info) {
        p pVarA;
        kotlin.jvm.internal.j.f(activity, "activity");
        kotlin.jvm.internal.j.f(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        kotlin.jvm.internal.j.e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                o oVar = f5352a;
                kotlin.jvm.internal.j.e(feature, "feature");
                pVarA = oVar.a(activity, feature);
            } else {
                pVarA = null;
            }
            if (pVarA != null) {
                arrayList.add(pVarA);
            }
        }
        return new x(arrayList);
    }
}
