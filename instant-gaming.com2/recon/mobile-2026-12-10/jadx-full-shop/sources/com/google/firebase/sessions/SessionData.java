package com.google.firebase.sessions;

import h9.o;
import h9.y;
import h9.z;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionData {
    private final Time backgroundTime;
    private final Map<String, ProcessData> processDataMap;
    private final SessionDetails sessionDetails;
    public static final Companion Companion = new Companion(null);
    private static final z7.f[] $childSerializers = {null, null, kotlin.a.a(LazyThreadSafetyMode.PUBLICATION, new m8.a() { // from class: com.google.firebase.sessions.l
        @Override // m8.a
        public final Object invoke() {
            return SessionData._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public final d9.b serializer() {
            return SessionData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }
    }

    public /* synthetic */ SessionData(int i10, SessionDetails sessionDetails, Time time, Map map, y yVar) {
        if (1 != (i10 & 1)) {
            o.a(i10, 1, SessionData$$serializer.INSTANCE.getDescriptor());
        }
        this.sessionDetails = sessionDetails;
        if ((i10 & 2) == 0) {
            this.backgroundTime = null;
        } else {
            this.backgroundTime = time;
        }
        if ((i10 & 4) == 0) {
            this.processDataMap = null;
        } else {
            this.processDataMap = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ d9.b _childSerializers$_anonymous_() {
        return new h9.i(z.f13642a, ProcessData$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionData copy$default(SessionData sessionData, SessionDetails sessionDetails, Time time, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sessionDetails = sessionData.sessionDetails;
        }
        if ((i10 & 2) != 0) {
            time = sessionData.backgroundTime;
        }
        if ((i10 & 4) != 0) {
            map = sessionData.processDataMap;
        }
        return sessionData.copy(sessionDetails, time, map);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(SessionData sessionData, g9.d dVar, f9.d dVar2) {
        z7.f[] fVarArr = $childSerializers;
        dVar.n(dVar2, 0, SessionDetails$$serializer.INSTANCE, sessionData.sessionDetails);
        if (dVar.j(dVar2, 1) || sessionData.backgroundTime != null) {
            dVar.o(dVar2, 1, Time$$serializer.INSTANCE, sessionData.backgroundTime);
        }
        if (!dVar.j(dVar2, 2) && sessionData.processDataMap == null) {
            return;
        }
        dVar.o(dVar2, 2, (d9.c) fVarArr[2].getValue(), sessionData.processDataMap);
    }

    public final SessionDetails component1() {
        return this.sessionDetails;
    }

    public final Time component2() {
        return this.backgroundTime;
    }

    public final Map<String, ProcessData> component3() {
        return this.processDataMap;
    }

    public final SessionData copy(SessionDetails sessionDetails, Time time, Map<String, ProcessData> map) {
        kotlin.jvm.internal.j.f(sessionDetails, "sessionDetails");
        return new SessionData(sessionDetails, time, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionData)) {
            return false;
        }
        SessionData sessionData = (SessionData) obj;
        return kotlin.jvm.internal.j.a(this.sessionDetails, sessionData.sessionDetails) && kotlin.jvm.internal.j.a(this.backgroundTime, sessionData.backgroundTime) && kotlin.jvm.internal.j.a(this.processDataMap, sessionData.processDataMap);
    }

    public final Time getBackgroundTime() {
        return this.backgroundTime;
    }

    public final Map<String, ProcessData> getProcessDataMap() {
        return this.processDataMap;
    }

    public final SessionDetails getSessionDetails() {
        return this.sessionDetails;
    }

    public int hashCode() {
        int iHashCode = this.sessionDetails.hashCode() * 31;
        Time time = this.backgroundTime;
        int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
        Map<String, ProcessData> map = this.processDataMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SessionData(sessionDetails=" + this.sessionDetails + ", backgroundTime=" + this.backgroundTime + ", processDataMap=" + this.processDataMap + ')';
    }

    public SessionData(SessionDetails sessionDetails, Time time, Map<String, ProcessData> map) {
        kotlin.jvm.internal.j.f(sessionDetails, "sessionDetails");
        this.sessionDetails = sessionDetails;
        this.backgroundTime = time;
        this.processDataMap = map;
    }

    public /* synthetic */ SessionData(SessionDetails sessionDetails, Time time, Map map, int i10, kotlin.jvm.internal.f fVar) {
        this(sessionDetails, (i10 & 2) != 0 ? null : time, (i10 & 4) != 0 ? null : map);
    }
}
