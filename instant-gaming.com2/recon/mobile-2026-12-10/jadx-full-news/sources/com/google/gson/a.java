package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f12200a;

    public a(Field field) {
        Objects.requireNonNull(field);
        this.f12200a = field;
    }

    public String toString() {
        return this.f12200a.toString();
    }
}
