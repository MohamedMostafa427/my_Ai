package com.google.gson;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f12215d = new c("", "", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f12216e = new c("\n", "  ", true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12219c;

    private c(String str, String str2, boolean z10) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f12217a = str;
        this.f12218b = str2;
        this.f12219c = z10;
    }

    public String a() {
        return this.f12218b;
    }

    public String b() {
        return this.f12217a;
    }

    public boolean c() {
        return this.f12219c;
    }
}
