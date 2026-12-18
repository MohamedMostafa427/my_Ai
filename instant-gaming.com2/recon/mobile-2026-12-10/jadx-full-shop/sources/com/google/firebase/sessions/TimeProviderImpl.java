package com.google.firebase.sessions;

import android.os.SystemClock;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class TimeProviderImpl implements TimeProvider {
    public static final TimeProviderImpl INSTANCE = new TimeProviderImpl();

    private TimeProviderImpl() {
    }

    @Override // com.google.firebase.sessions.TimeProvider
    public Time currentTime() {
        return new Time(System.currentTimeMillis());
    }

    @Override // com.google.firebase.sessions.TimeProvider
    /* JADX INFO: renamed from: elapsedRealtime-UwyO8pc */
    public long mo2elapsedRealtimeUwyO8pc() {
        v8.a.C0258a c0258a = v8.a.f17765c;
        return v8.c.p(SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS);
    }
}
