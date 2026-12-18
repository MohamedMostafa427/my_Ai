package androidx.activity;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final void a(View view, g0 onBackPressedDispatcherOwner) {
        kotlin.jvm.internal.j.f(view, "<this>");
        kotlin.jvm.internal.j.f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(h0.f467b, onBackPressedDispatcherOwner);
    }
}
