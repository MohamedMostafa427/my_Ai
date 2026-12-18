package com.google.firebase.crashlytics.internal.network;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class HttpResponse {
    private final String body;
    private final int code;

    public HttpResponse(int i10, String str) {
        this.code = i10;
        this.body = str;
    }

    public String body() {
        return this.body;
    }

    public int code() {
        return this.code;
    }
}
