package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogEventDropped f9117c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f9119b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9128a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f9129b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.f9128a, this.f9129b);
        }

        public a b(long j10) {
            this.f9128a = j10;
            return this;
        }

        public a c(Reason reason) {
            this.f9129b = reason;
            return this;
        }
    }

    LogEventDropped(long j10, Reason reason) {
        this.f9118a = j10;
        this.f9119b = reason;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f9118a;
    }

    public Reason b() {
        return this.f9119b;
    }
}
