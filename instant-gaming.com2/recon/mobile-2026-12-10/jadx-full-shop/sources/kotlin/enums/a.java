package kotlin.enums;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final f8.a a(Enum[] entries) {
        j.f(entries, "entries");
        return new EnumEntriesList(entries);
    }
}
