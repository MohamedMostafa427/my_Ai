package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static j a(ViewGroup viewGroup) {
        android.support.v4.media.a.a(viewGroup.getTag(h.f5008c));
        return null;
    }

    static void b(ViewGroup viewGroup, j jVar) {
        viewGroup.setTag(h.f5008c, jVar);
    }
}
