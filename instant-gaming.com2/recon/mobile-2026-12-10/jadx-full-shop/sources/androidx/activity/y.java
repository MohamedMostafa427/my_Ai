package androidx.activity;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class y extends x {
    @Override // androidx.activity.u, androidx.activity.z, androidx.activity.a0
    public void b(Window window) {
        kotlin.jvm.internal.j.f(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
