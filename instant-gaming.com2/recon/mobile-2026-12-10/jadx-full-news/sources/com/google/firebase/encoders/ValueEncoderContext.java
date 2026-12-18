package com.google.firebase.encoders;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface ValueEncoderContext {
    ValueEncoderContext add(double d10);

    ValueEncoderContext add(float f10);

    ValueEncoderContext add(int i10);

    ValueEncoderContext add(long j10);

    ValueEncoderContext add(String str);

    ValueEncoderContext add(boolean z10);

    ValueEncoderContext add(byte[] bArr);
}
