package com.google.firebase.platforminfo;

import z7.d;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return d.f18821j.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
