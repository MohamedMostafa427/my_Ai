package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f17003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f17004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f17005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f17006d;

    private y(a0 a0Var, d7.b bVar, d7.a aVar, Integer num) {
        this.f17003a = a0Var;
        this.f17004b = bVar;
        this.f17005c = aVar;
        this.f17006d = num;
    }

    public static y a(a0.a aVar, d7.b bVar, Integer num) throws GeneralSecurityException {
        a0.a aVar2 = a0.a.f16893d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.b() == 32) {
            a0 a0VarA = a0.a(aVar);
            return new y(a0VarA, bVar, b(a0VarA, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.b());
    }

    private static d7.a b(a0 a0Var, Integer num) {
        if (a0Var.b() == a0.a.f16893d) {
            return d7.a.a(new byte[0]);
        }
        if (a0Var.b() == a0.a.f16892c) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (a0Var.b() == a0.a.f16891b) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + a0Var.b());
    }
}
