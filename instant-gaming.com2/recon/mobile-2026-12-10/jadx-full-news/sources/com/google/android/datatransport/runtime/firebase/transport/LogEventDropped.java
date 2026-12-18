package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogEventDropped f9103c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f9105b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Reason implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9114a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f9115b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.f9114a, this.f9115b);
        }

        public a b(long j10) {
            this.f9114a = j10;
            return this;
        }

        public a c(Reason reason) {
            this.f9115b = reason;
            return this;
        }
    }

    LogEventDropped(long j10, Reason reason) {
        this.f9104a = j10;
        this.f9105b = reason;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f9104a;
    }

    public Reason b() {
        return this.f9105b;
    }
}
