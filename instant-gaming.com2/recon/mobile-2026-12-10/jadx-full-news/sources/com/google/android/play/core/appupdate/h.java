package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f10722a;

    static synchronized e a(Context context) {
        try {
            if (f10722a == null) {
                g gVar = new g(null);
                gVar.b(new n(b6.e0.a(context)));
                f10722a = gVar.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10722a;
    }
}
