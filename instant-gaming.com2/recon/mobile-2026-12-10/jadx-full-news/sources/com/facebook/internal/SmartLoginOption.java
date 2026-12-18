package com.facebook.internal;

import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public enum SmartLoginOption {
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7983a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final EnumSet f7984c;
    private final long value;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnumSet a(long j10) {
            EnumSet result = EnumSet.noneOf(SmartLoginOption.class);
            for (SmartLoginOption smartLoginOption : SmartLoginOption.f7984c) {
                if ((smartLoginOption.c() & j10) != 0) {
                    result.add(smartLoginOption);
                }
            }
            kotlin.jvm.internal.k.e(result, "result");
            return result;
        }

        private a() {
        }
    }

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(SmartLoginOption.class);
        kotlin.jvm.internal.k.e(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f7984c = enumSetAllOf;
    }

    SmartLoginOption(long j10) {
        this.value = j10;
    }

    public final long c() {
        return this.value;
    }
}
