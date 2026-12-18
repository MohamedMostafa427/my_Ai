package f5;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13407c;

    public w0(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        this.f13405a = aVar;
        this.f13406b = aVar2;
        this.f13407c = aVar3;
    }

    public static w0 a(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        return new w0(aVar, aVar2, aVar3);
    }

    public static v0 c(Context context, String str, int i10) {
        return new v0(context, str, i10);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c((Context) this.f13405a.get(), (String) this.f13406b.get(), ((Integer) this.f13407c.get()).intValue());
    }
}
