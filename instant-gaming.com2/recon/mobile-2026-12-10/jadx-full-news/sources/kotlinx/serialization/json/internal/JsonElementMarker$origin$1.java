package kotlinx.serialization.json.internal;

import f9.d;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class JsonElementMarker$origin$1 extends FunctionReferenceImpl implements p {
    JsonElementMarker$origin$1(Object obj) {
        super(2, obj, JsonElementMarker.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }

    public final Boolean d(d p10, int i10) {
        k.f(p10, "p0");
        return Boolean.valueOf(((JsonElementMarker) this.receiver).e(p10, i10));
    }

    @Override // m8.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return d((d) obj, ((Number) obj2).intValue());
    }
}
