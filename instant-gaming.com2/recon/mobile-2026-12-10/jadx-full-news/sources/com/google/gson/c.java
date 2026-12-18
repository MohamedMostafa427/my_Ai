package com.google.gson;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f12201d = new c("", "", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f12202e = new c("\n", "  ", true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12205c;

    private c(String str, String str2, boolean z10) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f12203a = str;
        this.f12204b = str2;
        this.f12205c = z10;
    }

    public String a() {
        return this.f12204b;
    }

    public String b() {
        return this.f12203a;
    }

    public boolean c() {
        return this.f12205c;
    }
}
