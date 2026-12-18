package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.n;
import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.v;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends GeneratedMessageLite implements i0 {
    private static final a DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile p0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private v.d key_ = GeneratedMessageLite.q();
    private int primaryKeyId_;

    /* JADX INFO: renamed from: com.google.crypto.tink.proto.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class C0139a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11588a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f11588a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11588a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends GeneratedMessageLite.a implements i0 {
        /* synthetic */ b(C0139a c0139a) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h0.a
        public /* bridge */ /* synthetic */ h0 buildPartial() {
            return super.i();
        }

        public /* bridge */ /* synthetic */ Object clone() {
            return super.j();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0
        public /* bridge */ /* synthetic */ h0 getDefaultInstanceForType() {
            return super.m();
        }

        public b q(c cVar) {
            k();
            ((a) this.f11649c).T(cVar);
            return this;
        }

        public c r(int i10) {
            return ((a) this.f11649c).V(i10);
        }

        public int s() {
            return ((a) this.f11649c).W();
        }

        public List t() {
            return Collections.unmodifiableList(((a) this.f11649c).X());
        }

        public b u(int i10) {
            k();
            ((a) this.f11649c).c0(i10);
            return this;
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends GeneratedMessageLite implements i0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile p0 PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private KeyData keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* JADX INFO: renamed from: com.google.crypto.tink.proto.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0140a extends GeneratedMessageLite.a implements i0 {
            /* synthetic */ C0140a(C0139a c0139a) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.h0.a
            public /* bridge */ /* synthetic */ h0 buildPartial() {
                return super.i();
            }

            public /* bridge */ /* synthetic */ Object clone() {
                return super.j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.i0
            public /* bridge */ /* synthetic */ h0 getDefaultInstanceForType() {
                return super.m();
            }

            public C0140a q(KeyData keyData) {
                k();
                ((c) this.f11649c).b0(keyData);
                return this;
            }

            public C0140a r(int i10) {
                k();
                ((c) this.f11649c).c0(i10);
                return this;
            }

            public C0140a s(OutputPrefixType outputPrefixType) {
                k();
                ((c) this.f11649c).d0(outputPrefixType);
                return this;
            }

            public C0140a t(KeyStatusType keyStatusType) {
                k();
                ((c) this.f11649c).e0(keyStatusType);
                return this;
            }

            private C0140a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.M(c.class, cVar);
        }

        private c() {
        }

        public static C0140a a0() {
            return (C0140a) DEFAULT_INSTANCE.m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b0(KeyData keyData) {
            keyData.getClass();
            this.keyData_ = keyData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(int i10) {
            this.keyId_ = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d0(OutputPrefixType outputPrefixType) {
            this.outputPrefixType_ = outputPrefixType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e0(KeyStatusType keyStatusType) {
            this.status_ = keyStatusType.getNumber();
        }

        public KeyData V() {
            KeyData keyData = this.keyData_;
            return keyData == null ? KeyData.U() : keyData;
        }

        public int W() {
            return this.keyId_;
        }

        public OutputPrefixType X() {
            OutputPrefixType outputPrefixTypeA = OutputPrefixType.a(this.outputPrefixType_);
            return outputPrefixTypeA == null ? OutputPrefixType.UNRECOGNIZED : outputPrefixTypeA;
        }

        public KeyStatusType Y() {
            KeyStatusType keyStatusTypeA = KeyStatusType.a(this.status_);
            return keyStatusTypeA == null ? KeyStatusType.UNRECOGNIZED : keyStatusTypeA;
        }

        public boolean Z() {
            return this.keyData_ != null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0
        public /* bridge */ /* synthetic */ h0 getDefaultInstanceForType() {
            return super.s();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h0
        public /* bridge */ /* synthetic */ h0.a newBuilderForType() {
            return super.D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            p0 bVar;
            C0139a c0139a = null;
            switch (C0139a.f11588a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new C0140a(c0139a);
                case 3:
                    return GeneratedMessageLite.E(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    p0 p0Var = PARSER;
                    if (p0Var != null) {
                        return p0Var;
                    }
                    synchronized (c.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return bVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        GeneratedMessageLite.M(a.class, aVar);
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(c cVar) {
        cVar.getClass();
        U();
        this.key_.add(cVar);
    }

    private void U() {
        v.d dVar = this.key_;
        if (dVar.d()) {
            return;
        }
        this.key_ = GeneratedMessageLite.C(dVar);
    }

    public static b Z() {
        return (b) DEFAULT_INSTANCE.m();
    }

    public static a a0(InputStream inputStream, n nVar) {
        return (a) GeneratedMessageLite.H(DEFAULT_INSTANCE, inputStream, nVar);
    }

    public static a b0(byte[] bArr, n nVar) {
        return (a) GeneratedMessageLite.I(DEFAULT_INSTANCE, bArr, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(int i10) {
        this.primaryKeyId_ = i10;
    }

    public c V(int i10) {
        return (c) this.key_.get(i10);
    }

    public int W() {
        return this.key_.size();
    }

    public List X() {
        return this.key_;
    }

    public int Y() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.i0
    public /* bridge */ /* synthetic */ h0 getDefaultInstanceForType() {
        return super.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public /* bridge */ /* synthetic */ h0.a newBuilderForType() {
        return super.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        p0 bVar;
        C0139a c0139a = null;
        switch (C0139a.f11588a[methodToInvoke.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(c0139a);
            case 3:
                return GeneratedMessageLite.E(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                p0 p0Var = PARSER;
                if (p0Var != null) {
                    return p0Var;
                }
                synchronized (a.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
