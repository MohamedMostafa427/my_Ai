package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f10736a;

    static synchronized e a(Context context) {
        try {
            if (f10736a == null) {
                g gVar = new g(null);
                gVar.b(new n(b6.e0.a(context)));
                f10736a = gVar.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10736a;
    }
}
