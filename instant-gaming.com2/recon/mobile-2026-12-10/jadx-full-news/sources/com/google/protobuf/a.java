package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements k0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class AbstractC0154a implements k0.a {
        @Deprecated
        protected static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static void d(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        private String e(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException newUninitializedMessageException(k0 k0Var) {
            return new UninitializedMessageException(k0Var);
        }

        protected abstract AbstractC0154a internalMergeFrom(a aVar);

        public boolean mergeDelimitedFrom(InputStream inputStream, n nVar) throws IOException {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return false;
            }
            m16mergeFrom((InputStream) new C0155a(inputStream, h.y(i10, inputStream)), nVar);
            return true;
        }

        @Override // com.google.protobuf.k0.a
        public abstract AbstractC0154a mergeFrom(h hVar, n nVar);

        /* JADX INFO: renamed from: mergeFrom */
        public abstract AbstractC0154a m10mergeFrom(byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: mergeFrom */
        public abstract AbstractC0154a m11mergeFrom(byte[] bArr, int i10, int i11, n nVar);

        protected static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            v.a(iterable);
            if (!(iterable instanceof a0)) {
                if (iterable instanceof t0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    d(iterable, list);
                    return;
                }
            }
            List listK = ((a0) iterable).k();
            a0 a0Var = (a0) list;
            int size = list.size();
            for (Object obj : listK) {
                if (obj == null) {
                    String str = "Element at index " + (a0Var.size() - size) + " is null.";
                    for (int size2 = a0Var.size() - 1; size2 >= size; size2--) {
                        a0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    a0Var.E((ByteString) obj);
                } else {
                    a0Var.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static final class C0155a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f12591a;

            C0155a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f12591a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f12591a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f12591a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f12591a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) {
                int iSkip = (int) super.skip(Math.min(j10, this.f12591a));
                if (iSkip >= 0) {
                    this.f12591a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f12591a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f12591a -= i13;
                }
                return i13;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) {
            return mergeDelimitedFrom(inputStream, n.b());
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m14mergeFrom(h hVar) {
            return mergeFrom(hVar, n.b());
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m12mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                h hVarV = byteString.v();
                m14mergeFrom(hVarV);
                hVarV.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e("ByteString"), e11);
            }
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m13mergeFrom(ByteString byteString, n nVar) throws InvalidProtocolBufferException {
            try {
                h hVarV = byteString.v();
                mergeFrom(hVarV, nVar);
                hVarV.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e("ByteString"), e11);
            }
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m17mergeFrom(byte[] bArr) {
            return m10mergeFrom(bArr, 0, bArr.length);
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m18mergeFrom(byte[] bArr, n nVar) {
            return m11mergeFrom(bArr, 0, bArr.length, nVar);
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m15mergeFrom(InputStream inputStream) {
            h hVarG = h.g(inputStream);
            m14mergeFrom(hVarG);
            hVarG.a(0);
            return this;
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public AbstractC0154a m16mergeFrom(InputStream inputStream, n nVar) {
            h hVarG = h.g(inputStream);
            mergeFrom(hVarG, nVar);
            hVarG.a(0);
            return this;
        }

        @Override // com.google.protobuf.k0.a
        public AbstractC0154a mergeFrom(k0 k0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(k0Var)) {
                return internalMergeFrom((a) k0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    private String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Deprecated
    protected static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0154a.addAll((Iterable) iterable, (List) collection);
    }

    protected static void checkByteStringIsUtf8(ByteString byteString) {
        if (!byteString.s()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    abstract int getSerializedSize(y0 y0Var);

    UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamD0 = CodedOutputStream.d0(bArr);
            writeTo(codedOutputStreamD0);
            codedOutputStreamD0.d();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(a("byte array"), e10);
        }
    }

    public ByteString toByteString() {
        try {
            ByteString.g gVarU = ByteString.u(getSerializedSize());
            writeTo(gVarU.b());
            return gVarU.a();
        } catch (IOException e10) {
            throw new RuntimeException(a("ByteString"), e10);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamC0 = CodedOutputStream.c0(outputStream, CodedOutputStream.G(CodedOutputStream.U(serializedSize) + serializedSize));
        codedOutputStreamC0.V0(serializedSize);
        writeTo(codedOutputStreamC0);
        codedOutputStreamC0.Z();
    }

    public void writeTo(OutputStream outputStream) {
        CodedOutputStream codedOutputStreamC0 = CodedOutputStream.c0(outputStream, CodedOutputStream.G(getSerializedSize()));
        writeTo(codedOutputStreamC0);
        codedOutputStreamC0.Z();
    }

    protected static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0154a.addAll((Iterable) iterable, (List) list);
    }
}
