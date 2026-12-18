package com.google.firebase.datastorage;

import androidx.datastore.preferences.core.c;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(c cVar, c.a key, T t10) {
        j.f(cVar, "<this>");
        j.f(key, "key");
        T t11 = (T) cVar.c(key);
        return t11 == null ? t10 : t11;
    }
}
