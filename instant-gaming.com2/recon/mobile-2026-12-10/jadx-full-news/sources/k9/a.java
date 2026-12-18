package k9;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f14916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f14919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f14920f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        k.f(class2ContextualFactory, "class2ContextualFactory");
        k.f(polyBase2Serializers, "polyBase2Serializers");
        k.f(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        k.f(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        k.f(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f14915a = class2ContextualFactory;
        this.f14916b = polyBase2Serializers;
        this.f14917c = polyBase2DefaultSerializerProvider;
        this.f14918d = polyBase2NamedSerializers;
        this.f14919e = polyBase2DefaultDeserializerProvider;
        this.f14920f = z10;
    }

    @Override // k9.b
    public d9.b a(s8.c kClass, List typeArgumentsSerializers) {
        k.f(kClass, "kClass");
        k.f(typeArgumentsSerializers, "typeArgumentsSerializers");
        android.support.v4.media.a.a(this.f14915a.get(kClass));
        return null;
    }
}
