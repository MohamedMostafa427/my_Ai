package kotlinx.serialization.json.internal;

import f8.a;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public enum WriteMode {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ a f15410j = kotlin.enums.a.a(a());
    public final char begin;
    public final char end;

    WriteMode(char c10, char c11) {
        this.begin = c10;
        this.end = c11;
    }

    public static a b() {
        return f15410j;
    }
}
