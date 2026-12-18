package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f11148a;

    static synchronized c a(Context context) {
        try {
            if (f11148a == null) {
                i1 i1Var = new i1(null);
                i1Var.b(new j4(c6.e.a(context)));
                f11148a = i1Var.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11148a;
    }
}
