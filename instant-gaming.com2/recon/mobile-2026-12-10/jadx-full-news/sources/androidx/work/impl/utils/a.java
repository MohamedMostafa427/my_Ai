package androidx.work.impl.utils;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5778a = new a();

    private a() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        kotlin.jvm.internal.k.e(processName, "getProcessName(...)");
        return processName;
    }
}
