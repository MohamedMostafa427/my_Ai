package kotlin.enums;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final f8.a a(Enum[] entries) {
        k.f(entries, "entries");
        return new EnumEntriesList(entries);
    }
}
