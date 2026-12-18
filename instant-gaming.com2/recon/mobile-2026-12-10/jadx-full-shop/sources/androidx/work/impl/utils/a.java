package androidx.work.impl.utils;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5773a = new a();

    private a() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        kotlin.jvm.internal.j.e(processName, "getProcessName(...)");
        return processName;
    }
}
