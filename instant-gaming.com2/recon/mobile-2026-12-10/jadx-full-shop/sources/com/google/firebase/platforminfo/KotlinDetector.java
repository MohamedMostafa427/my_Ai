package com.google.firebase.platforminfo;

import z7.d;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return d.f18837j.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
