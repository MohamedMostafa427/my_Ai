package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f12214a;

    public a(Field field) {
        Objects.requireNonNull(field);
        this.f12214a = field;
    }

    public String toString() {
        return this.f12214a.toString();
    }
}
