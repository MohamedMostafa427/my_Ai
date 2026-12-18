package kotlinx.serialization.json.internal;

import f9.d;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class JsonElementMarker$origin$1 extends FunctionReferenceImpl implements p {
    JsonElementMarker$origin$1(Object obj) {
        super(2, obj, JsonElementMarker.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }

    public final Boolean d(d p10, int i10) {
        j.f(p10, "p0");
        return Boolean.valueOf(((JsonElementMarker) this.receiver).e(p10, i10));
    }

    @Override // m8.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return d((d) obj, ((Number) obj2).intValue());
    }
}
