package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static j a(ViewGroup viewGroup) {
        android.support.v4.media.a.a(viewGroup.getTag(h.f5013c));
        return null;
    }

    static void b(ViewGroup viewGroup, j jVar) {
        viewGroup.setTag(h.f5013c, jVar);
    }
}
