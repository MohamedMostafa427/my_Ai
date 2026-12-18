package com.google.crypto.tink;

import b7.t;
import b7.z;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.n;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p6.j;
import w6.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.proto.a f11506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z6.a f11508c = z6.a.f18807b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11509a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f11509a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11509a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11509a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p6.f f11510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p6.h f11511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f11513d;

        /* synthetic */ b(p6.f fVar, p6.h hVar, int i10, boolean z10, a aVar) {
            this(fVar, hVar, i10, z10);
        }

        public p6.f a() {
            return this.f11510a;
        }

        private b(p6.f fVar, p6.h hVar, int i10, boolean z10) {
            this.f11510a = fVar;
            this.f11511b = hVar;
            this.f11512c = i10;
            this.f11513d = z10;
        }
    }

    private e(com.google.crypto.tink.proto.a aVar, List list) {
        this.f11506a = aVar;
        this.f11507b = list;
    }

    private static void a(t tVar) throws GeneralSecurityException {
        if (tVar == null || tVar.T().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static void b(com.google.crypto.tink.proto.a aVar) throws GeneralSecurityException {
        if (aVar == null || aVar.W() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static com.google.crypto.tink.proto.a c(t tVar, p6.a aVar, byte[] bArr) throws GeneralSecurityException {
        try {
            com.google.crypto.tink.proto.a aVarB0 = com.google.crypto.tink.proto.a.b0(aVar.b(tVar.T().w(), bArr), n.b());
            b(aVarB0);
            return aVarB0;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static t d(com.google.crypto.tink.proto.a aVar, p6.a aVar2, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrA = aVar2.a(aVar.f(), bArr);
        try {
            if (com.google.crypto.tink.proto.a.b0(aVar2.b(bArrA, bArr), n.b()).equals(aVar)) {
                return (t) t.U().q(ByteString.h(bArrA)).r(i.b(aVar)).h();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    static final e e(com.google.crypto.tink.proto.a aVar) throws GeneralSecurityException {
        b(aVar);
        return new e(aVar, f(aVar));
    }

    private static List f(com.google.crypto.tink.proto.a aVar) {
        ArrayList arrayList = new ArrayList(aVar.W());
        for (com.google.crypto.tink.proto.a.c cVar : aVar.X()) {
            int iW = cVar.W();
            try {
                arrayList.add(new b(w6.i.a().d(q(cVar), p6.e.a()), m(cVar.Y()), iW, iW == aVar.Y(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private Object g(p6.f fVar, Class cls) {
        try {
            return h.c(fVar, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    private static Object j(com.google.crypto.tink.proto.a.c cVar, Class cls) throws GeneralSecurityException {
        try {
            return h.e(cVar.V(), cls);
        } catch (GeneralSecurityException e10) {
            if (e10.getMessage().contains("No key manager found for key type ") || e10.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e10;
        }
    }

    private Object l(Class cls, Class cls2) throws GeneralSecurityException {
        i.d(this.f11506a);
        g.b bVarJ = g.j(cls2);
        bVarJ.e(this.f11508c);
        for (int i10 = 0; i10 < p(); i10++) {
            com.google.crypto.tink.proto.a.c cVarV = this.f11506a.V(i10);
            if (cVarV.Y().equals(KeyStatusType.ENABLED)) {
                Object objJ = j(cVarV, cls2);
                Object objG = this.f11507b.get(i10) != null ? g(((b) this.f11507b.get(i10)).a(), cls2) : null;
                if (cVarV.W() == this.f11506a.Y()) {
                    bVarJ.b(objG, objJ, cVarV);
                } else {
                    bVarJ.a(objG, objJ, cVarV);
                }
            }
        }
        return h.o(bVarJ.d(), cls);
    }

    private static p6.h m(KeyStatusType keyStatusType) throws GeneralSecurityException {
        int i10 = a.f11509a[keyStatusType.ordinal()];
        if (i10 == 1) {
            return p6.h.f16607b;
        }
        if (i10 == 2) {
            return p6.h.f16608c;
        }
        if (i10 == 3) {
            return p6.h.f16609d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    public static final e n(p6.i iVar, p6.a aVar) {
        return o(iVar, aVar, new byte[0]);
    }

    public static final e o(p6.i iVar, p6.a aVar, byte[] bArr) throws GeneralSecurityException {
        t tVarA = iVar.a();
        a(tVarA);
        return e(c(tVarA, aVar, bArr));
    }

    private static o q(com.google.crypto.tink.proto.a.c cVar) {
        try {
            return o.b(cVar.V().W(), cVar.V().X(), cVar.V().V(), cVar.X(), cVar.X() == OutputPrefixType.RAW ? null : Integer.valueOf(cVar.W()));
        } catch (GeneralSecurityException e10) {
            throw new TinkBugException("Creating a protokey serialization failed", e10);
        }
    }

    com.google.crypto.tink.proto.a h() {
        return this.f11506a;
    }

    public z i() {
        return i.b(this.f11506a);
    }

    public Object k(Class cls) throws GeneralSecurityException {
        Class clsD = h.d(cls);
        if (clsD != null) {
            return l(cls, clsD);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    public int p() {
        return this.f11506a.W();
    }

    public void r(j jVar, p6.a aVar) {
        s(jVar, aVar, new byte[0]);
    }

    public void s(j jVar, p6.a aVar, byte[] bArr) {
        jVar.b(d(this.f11506a, aVar, bArr));
    }

    public String toString() {
        return i().toString();
    }
}
