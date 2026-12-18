package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface h0 extends i0 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a extends i0, Cloneable {
        h0 buildPartial();
    }

    void d(CodedOutputStream codedOutputStream);

    ByteString e();

    byte[] f();

    int getSerializedSize();

    a newBuilderForType();
}
