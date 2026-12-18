package k9;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f14933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f14936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f14937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        j.f(class2ContextualFactory, "class2ContextualFactory");
        j.f(polyBase2Serializers, "polyBase2Serializers");
        j.f(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        j.f(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        j.f(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f14932a = class2ContextualFactory;
        this.f14933b = polyBase2Serializers;
        this.f14934c = polyBase2DefaultSerializerProvider;
        this.f14935d = polyBase2NamedSerializers;
        this.f14936e = polyBase2DefaultDeserializerProvider;
        this.f14937f = z10;
    }

    @Override // k9.b
    public d9.b a(s8.c kClass, List typeArgumentsSerializers) {
        j.f(kClass, "kClass");
        j.f(typeArgumentsSerializers, "typeArgumentsSerializers");
        android.support.v4.media.a.a(this.f14932a.get(kClass));
        return null;
    }
}
