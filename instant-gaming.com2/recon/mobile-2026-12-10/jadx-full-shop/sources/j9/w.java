package j9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final v a(i9.a json, String source) {
        kotlin.jvm.internal.j.f(json, "json");
        kotlin.jvm.internal.j.f(source, "source");
        return !json.c().a() ? new v(source) : new x(source);
    }
}
