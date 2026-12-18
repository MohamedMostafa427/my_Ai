package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f16987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16990d;

    private y(a0 a0Var, d7.b bVar, d7.a aVar, Integer num) {
        this.f16987a = a0Var;
        this.f16988b = bVar;
        this.f16989c = aVar;
        this.f16990d = num;
    }

    public static y a(a0.a aVar, d7.b bVar, Integer num) throws GeneralSecurityException {
        a0.a aVar2 = a0.a.f16877d;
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
        if (a0Var.b() == a0.a.f16877d) {
            return d7.a.a(new byte[0]);
        }
        if (a0Var.b() == a0.a.f16876c) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (a0Var.b() == a0.a.f16875b) {
            return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + a0Var.b());
    }
}
