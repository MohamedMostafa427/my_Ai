package f5;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13353a;

    public h(y7.a aVar) {
        this.f13353a = aVar;
    }

    public static h a(y7.a aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) z4.d.d(f.b(context));
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f13353a.get());
    }
}
