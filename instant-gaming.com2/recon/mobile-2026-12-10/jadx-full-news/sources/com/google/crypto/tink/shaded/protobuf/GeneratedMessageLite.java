package com.google.crypto.tink.shaded.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite extends com.google.crypto.tink.shaded.protobuf.a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected b1 unknownFields = b1.c();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a extends com.google.crypto.tink.shaded.protobuf.a.AbstractC0141a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GeneratedMessageLite f11634a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected GeneratedMessageLite f11635c;

        protected a(GeneratedMessageLite generatedMessageLite) {
            this.f11634a = generatedMessageLite;
            if (generatedMessageLite.z()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f11635c = p();
        }

        private static void o(Object obj, Object obj2) {
            r0.a().d(obj).a(obj, obj2);
        }

        private GeneratedMessageLite p() {
            return this.f11634a.F();
        }

        public final GeneratedMessageLite h() {
            GeneratedMessageLite generatedMessageLiteI = i();
            if (generatedMessageLiteI.x()) {
                return generatedMessageLiteI;
            }
            throw com.google.crypto.tink.shaded.protobuf.a.AbstractC0141a.g(generatedMessageLiteI);
        }

        public GeneratedMessageLite i() {
            if (!this.f11635c.z()) {
                return this.f11635c;
            }
            this.f11635c.A();
            return this.f11635c;
        }

        public a j() {
            a aVarD = m().D();
            aVarD.f11635c = i();
            return aVarD;
        }

        protected final void k() {
            if (this.f11635c.z()) {
                return;
            }
            l();
        }

        protected void l() {
            GeneratedMessageLite generatedMessageLiteP = p();
            o(generatedMessageLiteP, this.f11635c);
            this.f11635c = generatedMessageLiteP;
        }

        public GeneratedMessageLite m() {
            return this.f11634a;
        }

        public a n(GeneratedMessageLite generatedMessageLite) {
            if (m().equals(generatedMessageLite)) {
                return this;
            }
            k();
            o(this.f11635c, generatedMessageLite);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    protected static class b extends com.google.crypto.tink.shaded.protobuf.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final GeneratedMessageLite f11636b;

        public b(GeneratedMessageLite generatedMessageLite) {
            this.f11636b = generatedMessageLite;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c extends l {
    }

    protected static v.d C(v.d dVar) {
        int size = dVar.size();
        return dVar.a(size == 0 ? 10 : size * 2);
    }

    protected static Object E(h0 h0Var, String str, Object[] objArr) {
        return new t0(h0Var, str, objArr);
    }

    protected static GeneratedMessageLite G(GeneratedMessageLite generatedMessageLite, ByteString byteString, n nVar) {
        return h(J(generatedMessageLite, byteString, nVar));
    }

    protected static GeneratedMessageLite H(GeneratedMessageLite generatedMessageLite, InputStream inputStream, n nVar) {
        return h(K(generatedMessageLite, h.f(inputStream), nVar));
    }

    protected static GeneratedMessageLite I(GeneratedMessageLite generatedMessageLite, byte[] bArr, n nVar) {
        return h(L(generatedMessageLite, bArr, 0, bArr.length, nVar));
    }

    private static GeneratedMessageLite J(GeneratedMessageLite generatedMessageLite, ByteString byteString, n nVar) throws InvalidProtocolBufferException {
        h hVarS = byteString.s();
        GeneratedMessageLite generatedMessageLiteK = K(generatedMessageLite, hVarS, nVar);
        try {
            hVarS.a(0);
            return generatedMessageLiteK;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.k(generatedMessageLiteK);
        }
    }

    static GeneratedMessageLite K(GeneratedMessageLite generatedMessageLite, h hVar, n nVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLiteF = generatedMessageLite.F();
        try {
            v0 v0VarD = r0.a().d(generatedMessageLiteF);
            v0VarD.j(generatedMessageLiteF, i.O(hVar), nVar);
            v0VarD.b(generatedMessageLiteF);
            return generatedMessageLiteF;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(generatedMessageLiteF);
        } catch (UninitializedMessageException e11) {
            throw e11.a().k(generatedMessageLiteF);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).k(generatedMessageLiteF);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    private static GeneratedMessageLite L(GeneratedMessageLite generatedMessageLite, byte[] bArr, int i10, int i11, n nVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLiteF = generatedMessageLite.F();
        try {
            v0 v0VarD = r0.a().d(generatedMessageLiteF);
            v0VarD.h(generatedMessageLiteF, bArr, i10, i10 + i11, new e.a(nVar));
            v0VarD.b(generatedMessageLiteF);
            return generatedMessageLiteF;
        } catch (InvalidProtocolBufferException e10) {
            InvalidProtocolBufferException invalidProtocolBufferException = e10;
            if (invalidProtocolBufferException.a()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException(invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.k(generatedMessageLiteF);
        } catch (UninitializedMessageException e11) {
            throw e11.a().k(generatedMessageLiteF);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).k(generatedMessageLiteF);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m().k(generatedMessageLiteF);
        }
    }

    protected static void M(Class cls, GeneratedMessageLite generatedMessageLite) {
        generatedMessageLite.B();
        defaultInstanceMap.put(cls, generatedMessageLite);
    }

    private static GeneratedMessageLite h(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.x()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.c().a().k(generatedMessageLite);
    }

    private int l(v0 v0Var) {
        return v0Var == null ? r0.a().d(this).e(this) : v0Var.e(this);
    }

    protected static v.d q() {
        return s0.f();
    }

    static GeneratedMessageLite r(Class cls) {
        GeneratedMessageLite generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (generatedMessageLite != null) {
            return generatedMessageLite;
        }
        GeneratedMessageLite generatedMessageLiteS = ((GeneratedMessageLite) e1.k(cls)).s();
        if (generatedMessageLiteS == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, generatedMessageLiteS);
        return generatedMessageLiteS;
    }

    static Object w(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final boolean y(GeneratedMessageLite generatedMessageLite, boolean z10) {
        byte bByteValue = ((Byte) generatedMessageLite.n(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = r0.a().d(generatedMessageLite).c(generatedMessageLite);
        if (z10) {
            generatedMessageLite.o(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zC ? generatedMessageLite : null);
        }
        return zC;
    }

    protected void A() {
        r0.a().d(this).b(this);
        B();
    }

    void B() {
        this.memoizedSerializedSize &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final a D() {
        return (a) n(MethodToInvoke.NEW_BUILDER);
    }

    GeneratedMessageLite F() {
        return (GeneratedMessageLite) n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    void N(int i10) {
        this.memoizedHashCode = i10;
    }

    void O(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Api.BaseClientBuilder.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    public final a P() {
        return ((a) n(MethodToInvoke.NEW_BUILDER)).n(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int a(v0 v0Var) {
        if (!z()) {
            if (u() != Integer.MAX_VALUE) {
                return u();
            }
            int iL = l(v0Var);
            O(iL);
            return iL;
        }
        int iL2 = l(v0Var);
        if (iL2 >= 0) {
            return iL2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iL2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public void d(CodedOutputStream codedOutputStream) {
        r0.a().d(this).i(this, j.P(codedOutputStream));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return r0.a().d(this).d(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    Object g() {
        return n(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public int getSerializedSize() {
        return a(null);
    }

    public int hashCode() {
        if (z()) {
            return k();
        }
        if (v()) {
            N(k());
        }
        return t();
    }

    void i() {
        this.memoizedHashCode = 0;
    }

    void j() {
        O(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    int k() {
        return r0.a().d(this).g(this);
    }

    protected final a m() {
        return (a) n(MethodToInvoke.NEW_BUILDER);
    }

    protected Object n(MethodToInvoke methodToInvoke) {
        return p(methodToInvoke, null, null);
    }

    protected Object o(MethodToInvoke methodToInvoke, Object obj) {
        return p(methodToInvoke, obj, null);
    }

    protected abstract Object p(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    public final GeneratedMessageLite s() {
        return (GeneratedMessageLite) n(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    int t() {
        return this.memoizedHashCode;
    }

    public String toString() {
        return j0.f(this, super.toString());
    }

    int u() {
        return this.memoizedSerializedSize & Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    boolean v() {
        return t() == 0;
    }

    public final boolean x() {
        return y(this, true);
    }

    boolean z() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }
}
