package com.google.firebase.sessions;

import android.os.SystemClock;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        v8.a.C0257a c0257a = v8.a.f17750c;
        return v8.c.p(SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS);
    }
}
