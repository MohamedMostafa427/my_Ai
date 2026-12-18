package com.google.firebase.sessions;

import h9.o;
import h9.y;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class Time {
    public static final Companion Companion = new Companion(null);
    private final long ms;
    private final long seconds;
    private final long us;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public final d9.b serializer() {
            return Time$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }
    }

    public /* synthetic */ Time(int i10, long j10, long j11, long j12, y yVar) {
        if (1 != (i10 & 1)) {
            o.a(i10, 1, Time$$serializer.INSTANCE.getDescriptor());
        }
        this.ms = j10;
        this.us = (i10 & 2) == 0 ? ((long) 1000) * j10 : j11;
        if ((i10 & 4) == 0) {
            this.seconds = j10 / ((long) 1000);
        } else {
            this.seconds = j12;
        }
    }

    public static /* synthetic */ Time copy$default(Time time, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = time.ms;
        }
        return time.copy(j10);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(Time time, g9.d dVar, f9.d dVar2) {
        dVar.k(dVar2, 0, time.ms);
        if (dVar.j(dVar2, 1) || time.us != time.ms * ((long) 1000)) {
            dVar.k(dVar2, 1, time.us);
        }
        if (!dVar.j(dVar2, 2) && time.seconds == time.ms / ((long) 1000)) {
            return;
        }
        dVar.k(dVar2, 2, time.seconds);
    }

    public final long component1() {
        return this.ms;
    }

    public final Time copy(long j10) {
        return new Time(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Time) && this.ms == ((Time) obj).ms;
    }

    public final long getMs() {
        return this.ms;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public final long getUs() {
        return this.us;
    }

    public int hashCode() {
        return Long.hashCode(this.ms);
    }

    /* JADX INFO: renamed from: minus-5sfh64U, reason: not valid java name */
    public final long m1minus5sfh64U(Time time) {
        kotlin.jvm.internal.j.f(time, "time");
        v8.a.C0258a c0258a = v8.a.f17765c;
        return v8.c.p(this.ms - time.ms, DurationUnit.MILLISECONDS);
    }

    public String toString() {
        return "Time(ms=" + this.ms + ')';
    }

    public Time(long j10) {
        this.ms = j10;
        long j11 = 1000;
        this.us = j10 * j11;
        this.seconds = j10 / j11;
    }
}
