package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface h0 extends i0 {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a extends i0, Cloneable {
        h0 buildPartial();
    }

    void d(CodedOutputStream codedOutputStream);

    ByteString e();

    byte[] f();

    int getSerializedSize();

    a newBuilderForType();
}
