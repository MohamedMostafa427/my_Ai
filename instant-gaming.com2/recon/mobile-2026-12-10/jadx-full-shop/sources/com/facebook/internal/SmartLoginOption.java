package com.facebook.internal;

import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public enum SmartLoginOption {
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7996a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final EnumSet f7997c;
    private final long value;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnumSet a(long j10) {
            EnumSet result = EnumSet.noneOf(SmartLoginOption.class);
            for (SmartLoginOption smartLoginOption : SmartLoginOption.f7997c) {
                if ((smartLoginOption.c() & j10) != 0) {
                    result.add(smartLoginOption);
                }
            }
            kotlin.jvm.internal.j.e(result, "result");
            return result;
        }

        private a() {
        }
    }

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(SmartLoginOption.class);
        kotlin.jvm.internal.j.e(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f7997c = enumSetAllOf;
    }

    SmartLoginOption(long j10) {
        this.value = j10;
    }

    public final long c() {
        return this.value;
    }
}
