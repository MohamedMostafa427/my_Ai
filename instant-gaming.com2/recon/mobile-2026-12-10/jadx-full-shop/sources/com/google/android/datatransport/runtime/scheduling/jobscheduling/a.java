package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5.a f9136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9137b;

    a(h5.a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f9136a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f9137b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    h5.a e() {
        return this.f9136a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig) {
            SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
            if (this.f9136a.equals(schedulerConfig.e()) && this.f9137b.equals(schedulerConfig.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map h() {
        return this.f9137b;
    }

    public int hashCode() {
        return ((this.f9136a.hashCode() ^ 1000003) * 1000003) ^ this.f9137b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f9136a + ", values=" + this.f9137b + "}";
    }
}
