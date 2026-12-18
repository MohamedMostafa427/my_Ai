package com.google.android.play.core.review;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f11250a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f11250a = new HashMap();
        new i6.i("PlayCoreVersion");
    }

    public static synchronized Map a() {
        Map map;
        map = f11250a;
        map.put("java", 20002);
        return map;
    }
}
