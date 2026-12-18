package com.google.firebase.sessions;

import h9.o;
import h9.y;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class ProcessData {
    public static final Companion Companion = new Companion(null);
    private final int pid;
    private final String uuid;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public final d9.b serializer() {
            return ProcessData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }
    }

    public /* synthetic */ ProcessData(int i10, int i11, String str, y yVar) {
        if (3 != (i10 & 3)) {
            o.a(i10, 3, ProcessData$$serializer.INSTANCE.getDescriptor());
        }
        this.pid = i11;
        this.uuid = str;
    }

    public static /* synthetic */ ProcessData copy$default(ProcessData processData, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = processData.pid;
        }
        if ((i11 & 2) != 0) {
            str = processData.uuid;
        }
        return processData.copy(i10, str);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(ProcessData processData, g9.d dVar, f9.d dVar2) {
        dVar.h(dVar2, 0, processData.pid);
        dVar.d(dVar2, 1, processData.uuid);
    }

    public final int component1() {
        return this.pid;
    }

    public final String component2() {
        return this.uuid;
    }

    public final ProcessData copy(int i10, String uuid) {
        kotlin.jvm.internal.j.f(uuid, "uuid");
        return new ProcessData(i10, uuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessData)) {
            return false;
        }
        ProcessData processData = (ProcessData) obj;
        return this.pid == processData.pid && kotlin.jvm.internal.j.a(this.uuid, processData.uuid);
    }

    public final int getPid() {
        return this.pid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (Integer.hashCode(this.pid) * 31) + this.uuid.hashCode();
    }

    public String toString() {
        return "ProcessData(pid=" + this.pid + ", uuid=" + this.uuid + ')';
    }

    public ProcessData(int i10, String uuid) {
        kotlin.jvm.internal.j.f(uuid, "uuid");
        this.pid = i10;
        this.uuid = uuid;
    }
}
