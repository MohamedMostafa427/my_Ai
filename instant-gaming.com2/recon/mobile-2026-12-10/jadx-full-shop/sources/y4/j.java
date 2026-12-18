package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18729b;

    public j(y7.a aVar, y7.a aVar2) {
        this.f18728a = aVar;
        this.f18729b = aVar2;
    }

    public static j a(y7.a aVar, y7.a aVar2) {
        return new j(aVar, aVar2);
    }

    public static i c(Context context, Object obj) {
        return new i(context, (g) obj);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f18728a.get(), this.f18729b.get());
    }
}
