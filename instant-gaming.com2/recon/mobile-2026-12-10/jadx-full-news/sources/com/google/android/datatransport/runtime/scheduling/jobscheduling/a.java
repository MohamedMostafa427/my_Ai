package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5.a f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9123b;

    a(h5.a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f9122a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f9123b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    h5.a e() {
        return this.f9122a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig) {
            SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
            if (this.f9122a.equals(schedulerConfig.e()) && this.f9123b.equals(schedulerConfig.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map h() {
        return this.f9123b;
    }

    public int hashCode() {
        return ((this.f9122a.hashCode() ^ 1000003) * 1000003) ^ this.f9123b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f9122a + ", values=" + this.f9123b + "}";
    }
}
