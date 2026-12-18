package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f11134a;

    static synchronized c a(Context context) {
        try {
            if (f11134a == null) {
                i1 i1Var = new i1(null);
                i1Var.b(new j4(c6.e.a(context)));
                f11134a = i1Var.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11134a;
    }
}
