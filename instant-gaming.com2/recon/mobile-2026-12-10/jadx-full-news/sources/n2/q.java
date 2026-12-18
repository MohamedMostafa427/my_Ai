package n2;

import androidx.room.RoomDatabase;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15767b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15768a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a() {
            return kotlin.collections.k.l();
        }

        private a() {
        }
    }

    public q(RoomDatabase __db) {
        kotlin.jvm.internal.k.f(__db, "__db");
        this.f15768a = __db;
    }

    private final void e(final z1.b bVar, androidx.collection.a aVar) {
        Set setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            androidx.room.util.g.a(aVar, true, new m8.l() { // from class: n2.o
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return q.f(this.f15757a, bVar, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        androidx.room.util.n.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "toString(...)");
        z1.d dVarE0 = bVar.E0(string);
        Iterator it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            dVarE0.L(i10, (String) it.next());
            i10++;
        }
        try {
            int iC = androidx.room.util.j.c(dVarE0, "work_spec_id");
            if (iC == -1) {
                dVarE0.close();
                return;
            }
            while (dVarE0.A0()) {
                List list = (List) aVar.get(dVarE0.b0(iC));
                if (list != null) {
                    list.add(androidx.work.f.f5530b.a(dVarE0.getBlob(0)));
                }
            }
            dVarE0.close();
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m f(q qVar, z1.b bVar, androidx.collection.a _tmpMap) {
        kotlin.jvm.internal.k.f(_tmpMap, "_tmpMap");
        qVar.e(bVar, _tmpMap);
        return z7.m.f18828a;
    }

    private final void g(final z1.b bVar, androidx.collection.a aVar) {
        Set setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            androidx.room.util.g.a(aVar, true, new m8.l() { // from class: n2.p
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return q.h(this.f15763a, bVar, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        androidx.room.util.n.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "toString(...)");
        z1.d dVarE0 = bVar.E0(string);
        Iterator it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            dVarE0.L(i10, (String) it.next());
            i10++;
        }
        try {
            int iC = androidx.room.util.j.c(dVarE0, "work_spec_id");
            if (iC == -1) {
                dVarE0.close();
                return;
            }
            while (dVarE0.A0()) {
                List list = (List) aVar.get(dVarE0.b0(iC));
                if (list != null) {
                    list.add(dVarE0.b0(0));
                }
            }
            dVarE0.close();
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m h(q qVar, z1.b bVar, androidx.collection.a _tmpMap) {
        kotlin.jvm.internal.k.f(_tmpMap, "_tmpMap");
        qVar.g(bVar, _tmpMap);
        return z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(String str, androidx.room.b0 b0Var, q qVar, z1.b _connection) {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        kotlin.jvm.internal.k.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            b0Var.c().invoke(dVarE0);
            int iC = androidx.room.util.j.c(dVarE0, "id");
            int iC2 = androidx.room.util.j.c(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iC3 = androidx.room.util.j.c(dVarE0, "output");
            int iC4 = androidx.room.util.j.c(dVarE0, "initial_delay");
            int iC5 = androidx.room.util.j.c(dVarE0, "interval_duration");
            int iC6 = androidx.room.util.j.c(dVarE0, "flex_duration");
            int iC7 = androidx.room.util.j.c(dVarE0, "run_attempt_count");
            int iC8 = androidx.room.util.j.c(dVarE0, "backoff_policy");
            int iC9 = androidx.room.util.j.c(dVarE0, "backoff_delay_duration");
            int iC10 = androidx.room.util.j.c(dVarE0, "last_enqueue_time");
            int iC11 = androidx.room.util.j.c(dVarE0, "period_count");
            int iC12 = androidx.room.util.j.c(dVarE0, "generation");
            String str2 = "getValue(...)";
            int iC13 = androidx.room.util.j.c(dVarE0, "next_schedule_time_override");
            int iC14 = androidx.room.util.j.c(dVarE0, "stop_reason");
            int iC15 = androidx.room.util.j.c(dVarE0, "required_network_type");
            int iC16 = androidx.room.util.j.c(dVarE0, "required_network_request");
            int iC17 = androidx.room.util.j.c(dVarE0, "requires_charging");
            int iC18 = androidx.room.util.j.c(dVarE0, "requires_device_idle");
            int iC19 = androidx.room.util.j.c(dVarE0, "requires_battery_not_low");
            int iC20 = androidx.room.util.j.c(dVarE0, "requires_storage_not_low");
            int iC21 = androidx.room.util.j.c(dVarE0, "trigger_content_update_delay");
            int iC22 = androidx.room.util.j.c(dVarE0, "trigger_max_content_delay");
            int iC23 = androidx.room.util.j.c(dVarE0, "content_uri_triggers");
            androidx.collection.a aVar = new androidx.collection.a();
            int i13 = iC12;
            androidx.collection.a aVar2 = new androidx.collection.a();
            while (dVarE0.A0()) {
                int i14 = iC11;
                String strB0 = dVarE0.b0(iC);
                if (!aVar.containsKey(strB0)) {
                    aVar.put(strB0, new ArrayList());
                }
                String strB1 = dVarE0.b0(iC);
                if (!aVar2.containsKey(strB1)) {
                    aVar2.put(strB1, new ArrayList());
                }
                iC11 = i14;
                iC10 = iC10;
            }
            int i15 = iC10;
            int i16 = iC11;
            dVarE0.reset();
            qVar.g(_connection, aVar);
            qVar.e(_connection, aVar2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                if (iC == -1) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'id', found NULL value instead.");
                }
                String strB2 = dVarE0.b0(iC);
                if (iC2 == -1) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'state', found NULL value instead.");
                }
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iC2));
                if (iC3 == -1) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'output', found NULL value instead.");
                }
                androidx.work.f fVarA = androidx.work.f.f5530b.a(dVarE0.getBlob(iC3));
                long j10 = iC4 == -1 ? 0L : dVarE0.getLong(iC4);
                long j11 = iC5 == -1 ? 0L : dVarE0.getLong(iC5);
                long j12 = iC6 == -1 ? 0L : dVarE0.getLong(iC6);
                boolean z13 = false;
                int i17 = iC7 == -1 ? 0 : (int) dVarE0.getLong(iC7);
                if (iC8 == -1) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'backoff_policy', found NULL value instead.");
                }
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iC8));
                long j13 = iC9 == -1 ? 0L : dVarE0.getLong(iC9);
                int i18 = i15;
                long j14 = i18 == -1 ? 0L : dVarE0.getLong(i18);
                int i19 = i16;
                if (i19 == -1) {
                    i10 = 0;
                    i11 = -1;
                } else {
                    i10 = (int) dVarE0.getLong(i19);
                    i11 = -1;
                }
                int i20 = i13;
                int i21 = i20 == i11 ? 0 : (int) dVarE0.getLong(i20);
                int i22 = iC13;
                long j15 = i22 == i11 ? 0L : dVarE0.getLong(i22);
                int i23 = iC14;
                int i24 = i23 == i11 ? 0 : (int) dVarE0.getLong(i23);
                int i25 = iC15;
                if (i25 == i11) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'required_network_type', found NULL value instead.");
                }
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i25));
                int i26 = iC16;
                if (i26 == i11) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'required_network_request', found NULL value instead.");
                }
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i26));
                int i27 = iC17;
                if (i27 == i11) {
                    z10 = false;
                } else {
                    z10 = ((int) dVarE0.getLong(i27)) != 0;
                }
                int i28 = iC18;
                if (i28 == i11) {
                    z11 = false;
                } else {
                    z11 = ((int) dVarE0.getLong(i28)) != 0;
                }
                int i29 = iC19;
                if (i29 == i11) {
                    z12 = false;
                } else {
                    z12 = ((int) dVarE0.getLong(i29)) != 0;
                }
                int i30 = iC20;
                if (i30 == i11) {
                    i12 = i26;
                } else {
                    i12 = i26;
                    if (((int) dVarE0.getLong(i30)) != 0) {
                        z13 = true;
                    }
                }
                int i31 = iC21;
                boolean z14 = z13;
                long j16 = i31 == i11 ? 0L : dVarE0.getLong(i31);
                int i32 = iC22;
                long j17 = i32 == i11 ? 0L : dVarE0.getLong(i32);
                int i33 = iC23;
                if (i33 == i11) {
                    throw new IllegalStateException("Missing value for a NON-NULL column 'content_uri_triggers', found NULL value instead.");
                }
                androidx.work.d dVar = new androidx.work.d(c0VarL, networkTypeE, z10, z11, z12, z14, j16, j17, z1.b(dVarE0.getBlob(i33)));
                iC23 = i33;
                androidx.collection.a aVar3 = aVar;
                Object objI = kotlin.collections.w.i(aVar3, dVarE0.b0(iC));
                String str3 = str2;
                kotlin.jvm.internal.k.e(objI, str3);
                List list = (List) objI;
                Object objI2 = kotlin.collections.w.i(aVar2, dVarE0.b0(iC));
                kotlin.jvm.internal.k.e(objI2, str3);
                arrayList.add(new m0.c(strB2, stateG, fVarA, j10, j11, j12, dVar, i17, backoffPolicyD, j13, j14, i10, i21, j15, i24, list, (List) objI2));
                str2 = str3;
                iC21 = i31;
                iC22 = i32;
                aVar = aVar3;
                iC4 = iC4;
                iC5 = iC5;
                i16 = i19;
                iC14 = i23;
                iC15 = i25;
                iC17 = i27;
                iC18 = i28;
                iC13 = i22;
                iC19 = i29;
                iC2 = iC2;
                i13 = i20;
                iC16 = i12;
                iC20 = i30;
                iC3 = iC3;
                i15 = i18;
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    @Override // n2.m
    public List a(a2.f query) {
        kotlin.jvm.internal.k.f(query, "query");
        final androidx.room.b0 b0VarN = androidx.room.d0.f4675m.b(query).n();
        final String strD = b0VarN.d();
        return (List) androidx.room.util.a.c(this.f15768a, true, false, new m8.l() { // from class: n2.n
            @Override // m8.l
            public final Object invoke(Object obj) {
                return q.i(strD, b0VarN, this, (z1.b) obj);
            }
        });
    }
}
