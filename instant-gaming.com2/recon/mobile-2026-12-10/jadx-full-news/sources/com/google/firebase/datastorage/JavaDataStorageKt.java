package com.google.firebase.datastorage;

import androidx.datastore.preferences.core.c;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(c cVar, c.a key, T t10) {
        k.f(cVar, "<this>");
        k.f(key, "key");
        T t11 = (T) cVar.c(key);
        return t11 == null ? t10 : t11;
    }
}
