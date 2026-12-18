package com.google.android.play.core.review;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f11236a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f11236a = new HashMap();
        new i6.i("PlayCoreVersion");
    }

    public static synchronized Map a() {
        Map map;
        map = f11236a;
        map.put("java", 20002);
        return map;
    }
}
