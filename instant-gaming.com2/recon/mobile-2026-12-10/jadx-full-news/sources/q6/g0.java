package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f16904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16907d;

    private g0(i0 i0Var, d7.b bVar, d7.a aVar, Integer num) {
        this.f16904a = i0Var;
        this.f16905b = bVar;
        this.f16906c = aVar;
        this.f16907d = num;
    }

    public static g0 a(i0.a aVar, d7.b bVar, Integer num) throws GeneralSecurityException {
        i0.a aVar2 = i0.a.f16925d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.b() == 32) {
            i0 i0VarA = i0.a(aVar);
            return new g0(i0VarA, bVar, b(i0VarA, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.b());
    }

    private static d7.a b(i0 i0Var, Integer num) {
        if (i0Var.b() == i0.a.f16925d) {
            return d7.a.a(new byte[0]);
        }
        if (i0Var.b() == i0.a.f16924c) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (i0Var.b() == i0.a.f16923b) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + i0Var.b());
    }
}
