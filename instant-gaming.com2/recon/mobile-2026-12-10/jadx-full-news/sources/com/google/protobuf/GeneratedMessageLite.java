package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite extends com.google.protobuf.a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected f1 unknownFields = f1.c();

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
    public static abstract class a extends com.google.protobuf.a.AbstractC0154a {
        private final GeneratedMessageLite defaultInstance;
        protected GeneratedMessageLite instance;

        protected a(GeneratedMessageLite generatedMessageLite) {
            this.defaultInstance = generatedMessageLite;
            if (generatedMessageLite.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = g();
        }

        private static void f(Object obj, Object obj2) {
            u0.a().d(obj).a(obj, obj2);
        }

        private GeneratedMessageLite g() {
            return this.defaultInstance.newMutableInstance();
        }

        protected final void copyOnWrite() {
            if (this.instance.isMutable()) {
                return;
            }
            copyOnWriteInternal();
        }

        protected void copyOnWriteInternal() {
            GeneratedMessageLite generatedMessageLiteG = g();
            f(generatedMessageLiteG, this.instance);
            this.instance = generatedMessageLiteG;
        }

        @Override // com.google.protobuf.l0
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.instance, false);
        }

        @Override // com.google.protobuf.k0.a
        public final GeneratedMessageLite build() {
            GeneratedMessageLite generatedMessageLiteBuildPartial = buildPartial();
            if (generatedMessageLiteBuildPartial.isInitialized()) {
                return generatedMessageLiteBuildPartial;
            }
            throw com.google.protobuf.a.AbstractC0154a.newUninitializedMessageException(generatedMessageLiteBuildPartial);
        }

        @Override // com.google.protobuf.k0.a
        public GeneratedMessageLite buildPartial() {
            if (!this.instance.isMutable()) {
                return this.instance;
            }
            this.instance.makeImmutable();
            return this.instance;
        }

        /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] */
        public final a m6clear() {
            if (this.defaultInstance.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = g();
            return this;
        }

        @Override // com.google.protobuf.l0
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.a.AbstractC0154a
        public a internalMergeFrom(GeneratedMessageLite generatedMessageLite) {
            return mergeFrom(generatedMessageLite);
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a m9clone() {
            a aVarNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            aVarNewBuilderForType.instance = buildPartial();
            return aVarNewBuilderForType;
        }

        public a mergeFrom(GeneratedMessageLite generatedMessageLite) {
            if (getDefaultInstanceForType().equals(generatedMessageLite)) {
                return this;
            }
            copyOnWrite();
            f(this.instance, generatedMessageLite);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0154a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public a m11mergeFrom(byte[] bArr, int i10, int i11, n nVar) throws InvalidProtocolBufferException {
            copyOnWrite();
            try {
                u0.a().d(this.instance).j(this.instance, bArr, i10, i10 + i11, new e.a(nVar));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.m();
            }
        }

        @Override // com.google.protobuf.a.AbstractC0154a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public a m10mergeFrom(byte[] bArr, int i10, int i11) {
            return m11mergeFrom(bArr, i10, i11, n.b());
        }

        @Override // com.google.protobuf.k0.a
        public a mergeFrom(h hVar, n nVar) throws IOException {
            copyOnWrite();
            try {
                u0.a().d(this.instance).i(this.instance, i.Q(hVar), nVar);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    protected static class b extends com.google.protobuf.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final GeneratedMessageLite f12528b;

        public b(GeneratedMessageLite generatedMessageLite) {
            this.f12528b = generatedMessageLite;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class c implements r.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v.d f12529a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f12530c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final WireFormat.FieldType f12531e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final boolean f12532h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final boolean f12533i;

        c(v.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, boolean z11) {
            this.f12529a = dVar;
            this.f12530c = i10;
            this.f12531e = fieldType;
            this.f12532h = z10;
            this.f12533i = z11;
        }

        @Override // com.google.protobuf.r.b
        public k0.a J(k0.a aVar, k0 k0Var) {
            return ((a) aVar).mergeFrom((GeneratedMessageLite) k0Var);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f12530c - cVar.f12530c;
        }

        public v.d b() {
            return this.f12529a;
        }

        @Override // com.google.protobuf.r.b
        public boolean e() {
            return this.f12532h;
        }

        @Override // com.google.protobuf.r.b
        public WireFormat.FieldType f() {
            return this.f12531e;
        }

        @Override // com.google.protobuf.r.b
        public int getNumber() {
            return this.f12530c;
        }

        @Override // com.google.protobuf.r.b
        public boolean p() {
            return this.f12533i;
        }

        @Override // com.google.protobuf.r.b
        public WireFormat.JavaType w0() {
            return this.f12531e.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k0 f12534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f12535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k0 f12536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final c f12537d;

        d(k0 k0Var, Object obj, k0 k0Var2, c cVar, Class cls) {
            if (k0Var == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (cVar.f() == WireFormat.FieldType.f12569o && k0Var2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f12534a = k0Var;
            this.f12535b = obj;
            this.f12536c = k0Var2;
            this.f12537d = cVar;
        }

        public WireFormat.FieldType b() {
            return this.f12537d.f();
        }

        public k0 c() {
            return this.f12536c;
        }

        public int d() {
            return this.f12537d.getNumber();
        }

        public boolean e() {
            return this.f12537d.f12532h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d b(l lVar) {
        if (lVar.a()) {
            return (d) lVar;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static GeneratedMessageLite c(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.isInitialized()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.newUninitializedMessageException().a().k(generatedMessageLite);
    }

    private int d(y0 y0Var) {
        return y0Var == null ? u0.a().d(this).e(this) : y0Var.e(this);
    }

    private void e() {
        if (this.unknownFields == f1.c()) {
            this.unknownFields = f1.o();
        }
    }

    protected static v.a emptyBooleanList() {
        return f.i();
    }

    protected static v.b emptyDoubleList() {
        return k.i();
    }

    protected static v.f emptyFloatList() {
        return s.i();
    }

    protected static v.g emptyIntList() {
        return u.h();
    }

    protected static v.i emptyLongList() {
        return c0.i();
    }

    protected static <E> v.j emptyProtobufList() {
        return v0.f();
    }

    private static GeneratedMessageLite f(GeneratedMessageLite generatedMessageLite, InputStream inputStream, n nVar) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            h hVarG = h.g(new com.google.protobuf.a.AbstractC0154a.C0155a(inputStream, h.y(i10, inputStream)));
            GeneratedMessageLite partialFrom = parsePartialFrom(generatedMessageLite, hVarG, nVar);
            try {
                hVarG.a(0);
                return partialFrom;
            } catch (InvalidProtocolBufferException e10) {
                throw e10.k(partialFrom);
            }
        } catch (InvalidProtocolBufferException e11) {
            if (e11.a()) {
                throw new InvalidProtocolBufferException(e11);
            }
            throw e11;
        } catch (IOException e12) {
            throw new InvalidProtocolBufferException(e12);
        }
    }

    private static GeneratedMessageLite g(GeneratedMessageLite generatedMessageLite, ByteString byteString, n nVar) throws InvalidProtocolBufferException {
        h hVarV = byteString.v();
        GeneratedMessageLite partialFrom = parsePartialFrom(generatedMessageLite, hVarV, nVar);
        try {
            hVarV.a(0);
            return partialFrom;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.k(partialFrom);
        }
    }

    static <T extends GeneratedMessageLite> T getDefaultInstance(Class<T> cls) {
        T t10 = (T) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) ((GeneratedMessageLite) i1.l(cls)).getDefaultInstanceForType();
        if (t11 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t11);
        return t11;
    }

    static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GeneratedMessageLite h(GeneratedMessageLite generatedMessageLite, byte[] bArr, int i10, int i11, n nVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLiteNewMutableInstance = generatedMessageLite.newMutableInstance();
        try {
            y0 y0VarD = u0.a().d(generatedMessageLiteNewMutableInstance);
            y0VarD.j(generatedMessageLiteNewMutableInstance, bArr, i10, i10 + i11, new e.a(nVar));
            y0VarD.b(generatedMessageLiteNewMutableInstance);
            return generatedMessageLiteNewMutableInstance;
        } catch (InvalidProtocolBufferException e10) {
            InvalidProtocolBufferException invalidProtocolBufferException = e10;
            if (invalidProtocolBufferException.a()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException(invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.k(generatedMessageLiteNewMutableInstance);
        } catch (UninitializedMessageException e11) {
            throw e11.a().k(generatedMessageLiteNewMutableInstance);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).k(generatedMessageLiteNewMutableInstance);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m().k(generatedMessageLiteNewMutableInstance);
        }
    }

    static Object invokeOrDie(Method method, Object obj, Object... objArr) {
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

    protected static v.g mutableCopy(v.g gVar) {
        int size = gVar.size();
        return gVar.a(size == 0 ? 10 : size * 2);
    }

    protected static Object newMessageInfo(k0 k0Var, String str, Object[] objArr) {
        return new w0(k0Var, str, objArr);
    }

    public static <ContainingType extends k0, Type> d newRepeatedGeneratedExtension(ContainingType containingtype, k0 k0Var, v.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, Class cls) {
        return new d(containingtype, Collections.EMPTY_LIST, k0Var, new c(dVar, i10, fieldType, true, z10), cls);
    }

    public static <ContainingType extends k0, Type> d newSingularGeneratedExtension(ContainingType containingtype, Type type, k0 k0Var, v.d dVar, int i10, WireFormat.FieldType fieldType, Class cls) {
        return new d(containingtype, type, k0Var, new c(dVar, i10, fieldType, false, false), cls);
    }

    protected static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t10, InputStream inputStream) {
        return (T) c(f(t10, inputStream, n.b()));
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteBuffer byteBuffer, n nVar) {
        return (T) c(parseFrom(t10, h.i(byteBuffer), nVar));
    }

    static <T extends GeneratedMessageLite> T parsePartialFrom(T t10, h hVar, n nVar) throws InvalidProtocolBufferException {
        T t11 = (T) t10.newMutableInstance();
        try {
            y0 y0VarD = u0.a().d(t11);
            y0VarD.i(t11, i.Q(hVar), nVar);
            y0VarD.b(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(t11);
        } catch (UninitializedMessageException e11) {
            throw e11.a().k(t11);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).k(t11);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    protected static <T extends GeneratedMessageLite> void registerDefaultInstance(Class<T> cls, T t10) {
        t10.markImmutable();
        defaultInstanceMap.put(cls, t10);
    }

    Object buildMessageInfo() {
        return dynamicMethod(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    int computeHashCode() {
        return u0.a().d(this).g(this);
    }

    protected final <MessageType extends GeneratedMessageLite, BuilderType extends a> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    protected Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj) {
        return dynamicMethod(methodToInvoke, obj, null);
    }

    protected abstract Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return u0.a().d(this).d(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final s0 getParserForType() {
        return (s0) dynamicMethod(MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.protobuf.a
    int getSerializedSize(y0 y0Var) {
        if (!isMutable()) {
            if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
                return getMemoizedSerializedSize();
            }
            int iD = d(y0Var);
            setMemoizedSerializedSize(iD);
            return iD;
        }
        int iD2 = d(y0Var);
        if (iD2 >= 0) {
            return iD2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iD2);
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    @Override // com.google.protobuf.l0
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void makeImmutable() {
        u0.a().d(this).b(this);
        markImmutable();
    }

    void markImmutable() {
        this.memoizedSerializedSize &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    protected void mergeLengthDelimitedField(int i10, ByteString byteString) {
        e();
        this.unknownFields.l(i10, byteString);
    }

    protected final void mergeUnknownFields(f1 f1Var) {
        this.unknownFields = f1.n(this.unknownFields, f1Var);
    }

    protected void mergeVarintField(int i10, int i11) {
        e();
        this.unknownFields.m(i10, i11);
    }

    GeneratedMessageLite newMutableInstance() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    protected boolean parseUnknownField(int i10, h hVar) {
        if (WireFormat.b(i10) == 4) {
            return false;
        }
        e();
        return this.unknownFields.i(i10, hVar);
    }

    void setMemoizedHashCode(int i10) {
        this.memoizedHashCode = i10;
    }

    void setMemoizedSerializedSize(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Api.BaseClientBuilder.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    public String toString() {
        return m0.f(this, super.toString());
    }

    @Override // com.google.protobuf.k0
    public void writeTo(CodedOutputStream codedOutputStream) {
        u0.a().d(this).h(this, j.P(codedOutputStream));
    }

    protected static final <T extends GeneratedMessageLite> boolean isInitialized(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.dynamicMethod(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = u0.a().d(t10).c(t10);
        if (z10) {
            t10.dynamicMethod(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zC ? t10 : null);
        }
        return zC;
    }

    protected final <MessageType extends GeneratedMessageLite, BuilderType extends a> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((GeneratedMessageLite) messagetype);
    }

    protected Object dynamicMethod(MethodToInvoke methodToInvoke) {
        return dynamicMethod(methodToInvoke, null, null);
    }

    @Override // com.google.protobuf.l0
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.k0
    public final a newBuilderForType() {
        return (a) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    @Override // com.google.protobuf.k0
    public final a toBuilder() {
        return ((a) dynamicMethod(MethodToInvoke.NEW_BUILDER)).mergeFrom(this);
    }

    protected static v.i mutableCopy(v.i iVar) {
        int size = iVar.size();
        return iVar.a(size == 0 ? 10 : size * 2);
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteBuffer byteBuffer) {
        return (T) parseFrom(t10, byteBuffer, n.b());
    }

    protected static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t10, InputStream inputStream, n nVar) {
        return (T) c(f(t10, inputStream, nVar));
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteString byteString) {
        return (T) c(parseFrom(t10, byteString, n.b()));
    }

    protected static v.f mutableCopy(v.f fVar) {
        int size = fVar.size();
        return fVar.a(size == 0 ? 10 : size * 2);
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteString byteString, n nVar) {
        return (T) c(g(t10, byteString, nVar));
    }

    protected static v.b mutableCopy(v.b bVar) {
        int size = bVar.size();
        return bVar.a(size == 0 ? 10 : size * 2);
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, byte[] bArr) {
        return (T) c(h(t10, bArr, 0, bArr.length, n.b()));
    }

    @Override // com.google.protobuf.k0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    protected static v.a mutableCopy(v.a aVar) {
        int size = aVar.size();
        return aVar.a(size == 0 ? 10 : size * 2);
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, byte[] bArr, n nVar) {
        return (T) c(h(t10, bArr, 0, bArr.length, nVar));
    }

    protected static <E> v.j mutableCopy(v.j jVar) {
        int size = jVar.size();
        return jVar.a(size == 0 ? 10 : size * 2);
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, InputStream inputStream) {
        return (T) c(parsePartialFrom(t10, h.g(inputStream), n.b()));
    }

    protected static <T extends GeneratedMessageLite> T parsePartialFrom(T t10, h hVar) {
        return (T) parsePartialFrom(t10, hVar, n.b());
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, InputStream inputStream, n nVar) {
        return (T) c(parsePartialFrom(t10, h.g(inputStream), nVar));
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, h hVar) {
        return (T) parseFrom(t10, hVar, n.b());
    }

    protected static <T extends GeneratedMessageLite> T parseFrom(T t10, h hVar, n nVar) {
        return (T) c(parsePartialFrom(t10, hVar, nVar));
    }
}
