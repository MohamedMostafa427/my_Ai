package n2;

import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r1 implements n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f15795d = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.room.f f15798c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, m0 entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.f15723a);
            statement.j(2, z1.k(entity.f15724b));
            statement.L(3, entity.f15725c);
            statement.L(4, entity.f15726d);
            androidx.work.f.b bVar = androidx.work.f.f5525b;
            statement.l(5, bVar.e(entity.f15727e));
            statement.l(6, bVar.e(entity.f15728f));
            statement.j(7, entity.f15729g);
            statement.j(8, entity.f15730h);
            statement.j(9, entity.f15731i);
            statement.j(10, entity.f15733k);
            statement.j(11, z1.a(entity.f15734l));
            statement.j(12, entity.f15735m);
            statement.j(13, entity.f15736n);
            statement.j(14, entity.f15737o);
            statement.j(15, entity.f15738p);
            statement.j(16, entity.f15739q ? 1L : 0L);
            statement.j(17, z1.i(entity.f15740r));
            statement.j(18, entity.j());
            statement.j(19, entity.g());
            statement.j(20, entity.h());
            statement.j(21, entity.i());
            statement.j(22, entity.k());
            String strL = entity.l();
            if (strL == null) {
                statement.m(23);
            } else {
                statement.L(23, strL);
            }
            Boolean boolF = entity.f();
            Integer numValueOf = boolF != null ? Integer.valueOf(boolF.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.m(24);
            } else {
                statement.j(24, numValueOf.intValue());
            }
            androidx.work.d dVar = entity.f15732j;
            statement.j(25, z1.h(dVar.f()));
            statement.l(26, z1.c(dVar.e()));
            statement.j(27, dVar.i() ? 1L : 0L);
            statement.j(28, dVar.j() ? 1L : 0L);
            statement.j(29, dVar.h() ? 1L : 0L);
            statement.j(30, dVar.k() ? 1L : 0L);
            statement.j(31, dVar.b());
            statement.j(32, dVar.a());
            statement.l(33, z1.j(dVar.c()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends androidx.room.f {
        b() {
        }

        @Override // androidx.room.f
        protected String b() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, m0 entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.f15723a);
            statement.j(2, z1.k(entity.f15724b));
            statement.L(3, entity.f15725c);
            statement.L(4, entity.f15726d);
            androidx.work.f.b bVar = androidx.work.f.f5525b;
            statement.l(5, bVar.e(entity.f15727e));
            statement.l(6, bVar.e(entity.f15728f));
            statement.j(7, entity.f15729g);
            statement.j(8, entity.f15730h);
            statement.j(9, entity.f15731i);
            statement.j(10, entity.f15733k);
            statement.j(11, z1.a(entity.f15734l));
            statement.j(12, entity.f15735m);
            statement.j(13, entity.f15736n);
            statement.j(14, entity.f15737o);
            statement.j(15, entity.f15738p);
            statement.j(16, entity.f15739q ? 1L : 0L);
            statement.j(17, z1.i(entity.f15740r));
            statement.j(18, entity.j());
            statement.j(19, entity.g());
            statement.j(20, entity.h());
            statement.j(21, entity.i());
            statement.j(22, entity.k());
            String strL = entity.l();
            if (strL == null) {
                statement.m(23);
            } else {
                statement.L(23, strL);
            }
            Boolean boolF = entity.f();
            Integer numValueOf = boolF != null ? Integer.valueOf(boolF.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.m(24);
            } else {
                statement.j(24, numValueOf.intValue());
            }
            androidx.work.d dVar = entity.f15732j;
            statement.j(25, z1.h(dVar.f()));
            statement.l(26, z1.c(dVar.e()));
            statement.j(27, dVar.i() ? 1L : 0L);
            statement.j(28, dVar.j() ? 1L : 0L);
            statement.j(29, dVar.h() ? 1L : 0L);
            statement.j(30, dVar.k() ? 1L : 0L);
            statement.j(31, dVar.b());
            statement.j(32, dVar.a());
            statement.l(33, z1.j(dVar.c()));
            statement.L(34, entity.f15723a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a() {
            return kotlin.collections.k.l();
        }

        private c() {
        }
    }

    public r1(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15796a = __db;
        this.f15797b = new a();
        this.f15798c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m B0(String str, String str2, int i10, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.j(2, i10);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m E0(String str, long j10, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, j10);
            dVarE0.L(2, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m F0(String str, androidx.work.f fVar, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.l(1, androidx.work.f.f5525b.e(fVar));
            dVarE0.L(2, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int G0(String str, WorkInfo.State state, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, z1.k(state));
            dVarE0.L(2, str2);
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m H0(String str, int i10, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, i10);
            dVarE0.L(2, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m I0(r1 r1Var, m0 m0Var, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        r1Var.f15798c.c(_connection, m0Var);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            return dVarE0.A0() ? (int) dVarE0.getLong(0) : 0;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m h0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(String str, int i10, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, i10);
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i11 = iD13;
                int i12 = iD14;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i13 = (int) dVarE0.getLong(iD10);
                int i14 = iD;
                int i15 = iD2;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(i11);
                long j15 = dVarE0.getLong(i12);
                int i16 = iD15;
                long j16 = dVarE0.getLong(i16);
                iD15 = i16;
                int i17 = iD16;
                int i18 = iD3;
                boolean z10 = ((int) dVarE0.getLong(i17)) != 0;
                int i19 = iD17;
                int i20 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i19));
                int i21 = iD18;
                int i22 = (int) dVarE0.getLong(i21);
                int i23 = iD19;
                int i24 = (int) dVarE0.getLong(i23);
                int i25 = iD20;
                long j17 = dVarE0.getLong(i25);
                int i26 = iD21;
                int i27 = (int) dVarE0.getLong(i26);
                iD21 = i26;
                iD22 = iD22;
                int i28 = (int) dVarE0.getLong(iD22);
                int i29 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i29) ? null : dVarE0.b0(i29);
                int i30 = iD24;
                Integer numValueOf = dVarE0.isNull(i30) ? null : Integer.valueOf((int) dVarE0.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i31 = iD25;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i31));
                int i32 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i32));
                int i33 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i33)) != 0;
                int i34 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i34)) != 0;
                int i35 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i35)) != 0;
                iD29 = i35;
                int i36 = iD30;
                int i37 = iD31;
                int i38 = iD32;
                iD31 = i37;
                int i39 = iD33;
                arrayList.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i36)) != 0, dVarE0.getLong(i37), dVarE0.getLong(i38), z1.b(dVarE0.getBlob(i39))), i13, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i22, i24, j17, i27, i28, strB3, bool));
                iD28 = i34;
                iD4 = i20;
                iD17 = i19;
                iD18 = i21;
                iD19 = i23;
                iD20 = i25;
                iD23 = i29;
                iD24 = i30;
                iD25 = i31;
                iD26 = i32;
                iD27 = i33;
                iD33 = i39;
                iD32 = i38;
                iD30 = i36;
                iD = i14;
                iD13 = i11;
                iD14 = i12;
                iD2 = i15;
                iD3 = i18;
                iD16 = i17;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(dVarE0.b0(0));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k0(String str, int i10, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, i10);
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i11 = iD13;
                int i12 = iD14;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i13 = (int) dVarE0.getLong(iD10);
                int i14 = iD;
                int i15 = iD2;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(i11);
                long j15 = dVarE0.getLong(i12);
                int i16 = iD15;
                long j16 = dVarE0.getLong(i16);
                iD15 = i16;
                int i17 = iD16;
                int i18 = iD3;
                boolean z10 = ((int) dVarE0.getLong(i17)) != 0;
                int i19 = iD17;
                int i20 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i19));
                int i21 = iD18;
                int i22 = (int) dVarE0.getLong(i21);
                int i23 = iD19;
                int i24 = (int) dVarE0.getLong(i23);
                int i25 = iD20;
                long j17 = dVarE0.getLong(i25);
                int i26 = iD21;
                int i27 = (int) dVarE0.getLong(i26);
                iD21 = i26;
                iD22 = iD22;
                int i28 = (int) dVarE0.getLong(iD22);
                int i29 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i29) ? null : dVarE0.b0(i29);
                int i30 = iD24;
                Integer numValueOf = dVarE0.isNull(i30) ? null : Integer.valueOf((int) dVarE0.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i31 = iD25;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i31));
                int i32 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i32));
                int i33 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i33)) != 0;
                int i34 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i34)) != 0;
                int i35 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i35)) != 0;
                iD29 = i35;
                int i36 = iD30;
                int i37 = iD31;
                int i38 = iD32;
                iD31 = i37;
                int i39 = iD33;
                arrayList.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i36)) != 0, dVarE0.getLong(i37), dVarE0.getLong(i38), z1.b(dVarE0.getBlob(i39))), i13, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i22, i24, j17, i27, i28, strB3, bool));
                iD28 = i34;
                iD4 = i20;
                iD17 = i19;
                iD18 = i21;
                iD19 = i23;
                iD20 = i25;
                iD23 = i29;
                iD24 = i30;
                iD25 = i31;
                iD26 = i32;
                iD27 = i33;
                iD33 = i39;
                iD32 = i38;
                iD30 = i36;
                iD = i14;
                iD13 = i11;
                iD14 = i12;
                iD2 = i15;
                iD3 = i18;
                iD16 = i17;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i10 = iD14;
                ArrayList arrayList2 = arrayList;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i11 = (int) dVarE0.getLong(iD10);
                int i12 = iD2;
                int i13 = iD3;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(iD13);
                long j15 = dVarE0.getLong(i10);
                int i14 = iD15;
                long j16 = dVarE0.getLong(i14);
                int i15 = iD;
                int i16 = iD16;
                boolean z10 = ((int) dVarE0.getLong(i16)) != 0;
                int i17 = iD17;
                int i18 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i17));
                int i19 = iD18;
                int i20 = iD5;
                int i21 = (int) dVarE0.getLong(i19);
                int i22 = iD19;
                int i23 = (int) dVarE0.getLong(i22);
                int i24 = iD20;
                long j17 = dVarE0.getLong(i24);
                int i25 = iD21;
                int i26 = (int) dVarE0.getLong(i25);
                int i27 = iD22;
                int i28 = (int) dVarE0.getLong(i27);
                int i29 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i29) ? null : dVarE0.b0(i29);
                int i30 = iD24;
                Integer numValueOf = dVarE0.isNull(i30) ? null : Integer.valueOf((int) dVarE0.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iD25;
                Boolean bool = boolValueOf;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i31));
                int i32 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i32));
                iD25 = i31;
                iD26 = i32;
                int i33 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i33)) != 0;
                iD27 = i33;
                int i34 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i34)) != 0;
                int i35 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i35)) != 0;
                iD29 = i35;
                int i36 = iD30;
                int i37 = iD31;
                int i38 = iD32;
                int i39 = iD33;
                iD33 = i39;
                arrayList2.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i36)) != 0, dVarE0.getLong(i37), dVarE0.getLong(i38), z1.b(dVarE0.getBlob(i39))), i11, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i21, i23, j17, i26, i28, strB3, bool));
                iD30 = i36;
                iD4 = i18;
                iD17 = i17;
                iD19 = i22;
                iD22 = i27;
                iD24 = i30;
                iD31 = i37;
                iD32 = i38;
                iD2 = i12;
                iD14 = i10;
                iD3 = i13;
                arrayList = arrayList2;
                iD = i15;
                iD15 = i14;
                iD16 = i16;
                iD20 = i24;
                iD21 = i25;
                iD23 = i29;
                iD28 = i34;
                iD5 = i20;
                iD18 = i19;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(androidx.work.f.f5525b.a(dVarE0.getBlob(0)));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n0(String str, long j10, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, j10);
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i10 = iD13;
                int i11 = iD14;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j11 = dVarE0.getLong(iD7);
                long j12 = dVarE0.getLong(iD8);
                long j13 = dVarE0.getLong(iD9);
                int i12 = (int) dVarE0.getLong(iD10);
                int i13 = iD;
                int i14 = iD2;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j14 = dVarE0.getLong(iD12);
                long j15 = dVarE0.getLong(i10);
                long j16 = dVarE0.getLong(i11);
                int i15 = iD15;
                long j17 = dVarE0.getLong(i15);
                iD15 = i15;
                int i16 = iD16;
                int i17 = iD3;
                boolean z10 = ((int) dVarE0.getLong(i16)) != 0;
                int i18 = iD17;
                int i19 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i18));
                int i20 = iD18;
                int i21 = (int) dVarE0.getLong(i20);
                int i22 = iD19;
                int i23 = (int) dVarE0.getLong(i22);
                int i24 = iD20;
                long j18 = dVarE0.getLong(i24);
                int i25 = iD21;
                int i26 = (int) dVarE0.getLong(i25);
                iD21 = i25;
                iD22 = iD22;
                int i27 = (int) dVarE0.getLong(iD22);
                int i28 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i28) ? null : dVarE0.b0(i28);
                int i29 = iD24;
                Integer numValueOf = dVarE0.isNull(i29) ? null : Integer.valueOf((int) dVarE0.getLong(i29));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i30 = iD25;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i30));
                int i31 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i31));
                int i32 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i32)) != 0;
                int i33 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i33)) != 0;
                int i34 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i34)) != 0;
                iD29 = i34;
                int i35 = iD30;
                int i36 = iD31;
                int i37 = iD32;
                iD31 = i36;
                int i38 = iD33;
                arrayList.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j11, j12, j13, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i35)) != 0, dVarE0.getLong(i36), dVarE0.getLong(i37), z1.b(dVarE0.getBlob(i38))), i12, backoffPolicyD, j14, j15, j16, j17, z10, outOfQuotaPolicyF, i21, i23, j18, i26, i27, strB3, bool));
                iD4 = i19;
                iD17 = i18;
                iD18 = i20;
                iD19 = i22;
                iD20 = i24;
                iD23 = i28;
                iD24 = i29;
                iD25 = i30;
                iD26 = i31;
                iD27 = i32;
                iD28 = i33;
                iD33 = i38;
                iD32 = i37;
                iD30 = i35;
                iD = i13;
                iD13 = i10;
                iD14 = i11;
                iD2 = i14;
                iD3 = i17;
                iD16 = i16;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i10 = iD14;
                ArrayList arrayList2 = arrayList;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i11 = (int) dVarE0.getLong(iD10);
                int i12 = iD2;
                int i13 = iD3;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(iD13);
                long j15 = dVarE0.getLong(i10);
                int i14 = iD15;
                long j16 = dVarE0.getLong(i14);
                int i15 = iD;
                int i16 = iD16;
                boolean z10 = ((int) dVarE0.getLong(i16)) != 0;
                int i17 = iD17;
                int i18 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i17));
                int i19 = iD18;
                int i20 = iD5;
                int i21 = (int) dVarE0.getLong(i19);
                int i22 = iD19;
                int i23 = (int) dVarE0.getLong(i22);
                int i24 = iD20;
                long j17 = dVarE0.getLong(i24);
                int i25 = iD21;
                int i26 = (int) dVarE0.getLong(i25);
                int i27 = iD22;
                int i28 = (int) dVarE0.getLong(i27);
                int i29 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i29) ? null : dVarE0.b0(i29);
                int i30 = iD24;
                Integer numValueOf = dVarE0.isNull(i30) ? null : Integer.valueOf((int) dVarE0.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iD25;
                Boolean bool = boolValueOf;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i31));
                int i32 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i32));
                iD25 = i31;
                iD26 = i32;
                int i33 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i33)) != 0;
                iD27 = i33;
                int i34 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i34)) != 0;
                int i35 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i35)) != 0;
                iD29 = i35;
                int i36 = iD30;
                int i37 = iD31;
                int i38 = iD32;
                int i39 = iD33;
                iD33 = i39;
                arrayList2.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i36)) != 0, dVarE0.getLong(i37), dVarE0.getLong(i38), z1.b(dVarE0.getBlob(i39))), i11, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i21, i23, j17, i26, i28, strB3, bool));
                iD30 = i36;
                iD4 = i18;
                iD17 = i17;
                iD19 = i22;
                iD22 = i27;
                iD24 = i30;
                iD31 = i37;
                iD32 = i38;
                iD2 = i12;
                iD14 = i10;
                iD3 = i13;
                arrayList = arrayList2;
                iD = i15;
                iD15 = i14;
                iD16 = i16;
                iD20 = i24;
                iD21 = i25;
                iD23 = i29;
                iD28 = i34;
                iD5 = i20;
                iD18 = i19;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                int i10 = iD14;
                ArrayList arrayList2 = arrayList;
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i11 = (int) dVarE0.getLong(iD10);
                int i12 = iD2;
                int i13 = iD3;
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(iD13);
                long j15 = dVarE0.getLong(i10);
                int i14 = iD15;
                long j16 = dVarE0.getLong(i14);
                int i15 = iD;
                int i16 = iD16;
                boolean z10 = ((int) dVarE0.getLong(i16)) != 0;
                int i17 = iD17;
                int i18 = iD4;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(i17));
                int i19 = iD18;
                int i20 = iD5;
                int i21 = (int) dVarE0.getLong(i19);
                int i22 = iD19;
                int i23 = (int) dVarE0.getLong(i22);
                int i24 = iD20;
                long j17 = dVarE0.getLong(i24);
                int i25 = iD21;
                int i26 = (int) dVarE0.getLong(i25);
                int i27 = iD22;
                int i28 = (int) dVarE0.getLong(i27);
                int i29 = iD23;
                Boolean boolValueOf = null;
                String strB3 = dVarE0.isNull(i29) ? null : dVarE0.b0(i29);
                int i30 = iD24;
                Integer numValueOf = dVarE0.isNull(i30) ? null : Integer.valueOf((int) dVarE0.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iD25;
                Boolean bool = boolValueOf;
                NetworkType networkTypeE = z1.e((int) dVarE0.getLong(i31));
                int i32 = iD26;
                androidx.work.impl.utils.c0 c0VarL = z1.l(dVarE0.getBlob(i32));
                iD25 = i31;
                iD26 = i32;
                int i33 = iD27;
                boolean z11 = ((int) dVarE0.getLong(i33)) != 0;
                iD27 = i33;
                int i34 = iD28;
                boolean z12 = ((int) dVarE0.getLong(i34)) != 0;
                int i35 = iD29;
                boolean z13 = ((int) dVarE0.getLong(i35)) != 0;
                iD29 = i35;
                int i36 = iD30;
                int i37 = iD31;
                int i38 = iD32;
                int i39 = iD33;
                iD33 = i39;
                arrayList2.add(new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(c0VarL, networkTypeE, z11, z12, z13, ((int) dVarE0.getLong(i36)) != 0, dVarE0.getLong(i37), dVarE0.getLong(i38), z1.b(dVarE0.getBlob(i39))), i11, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i21, i23, j17, i26, i28, strB3, bool));
                iD30 = i36;
                iD4 = i18;
                iD17 = i17;
                iD19 = i22;
                iD22 = i27;
                iD24 = i30;
                iD31 = i37;
                iD32 = i38;
                iD2 = i12;
                iD14 = i10;
                iD3 = i13;
                arrayList = arrayList2;
                iD = i15;
                iD15 = i14;
                iD16 = i16;
                iD20 = i24;
                iD21 = i25;
                iD23 = i29;
                iD28 = i34;
                iD5 = i20;
                iD18 = i19;
            }
            return arrayList;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkInfo.State q0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            WorkInfo.State stateG = null;
            if (dVarE0.A0()) {
                Integer numValueOf = dVarE0.isNull(0) ? null : Integer.valueOf((int) dVarE0.getLong(0));
                if (numValueOf != null) {
                    stateG = z1.g(numValueOf.intValue());
                }
            }
            return stateG;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(dVarE0.b0(0));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(dVarE0.b0(0));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 t0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            int iD = androidx.room.util.j.d(dVarE0, "id");
            int iD2 = androidx.room.util.j.d(dVarE0, RemoteConfigConstants.ResponseFieldKey.STATE);
            int iD3 = androidx.room.util.j.d(dVarE0, "worker_class_name");
            int iD4 = androidx.room.util.j.d(dVarE0, "input_merger_class_name");
            int iD5 = androidx.room.util.j.d(dVarE0, "input");
            int iD6 = androidx.room.util.j.d(dVarE0, "output");
            int iD7 = androidx.room.util.j.d(dVarE0, "initial_delay");
            int iD8 = androidx.room.util.j.d(dVarE0, "interval_duration");
            int iD9 = androidx.room.util.j.d(dVarE0, "flex_duration");
            int iD10 = androidx.room.util.j.d(dVarE0, "run_attempt_count");
            int iD11 = androidx.room.util.j.d(dVarE0, "backoff_policy");
            int iD12 = androidx.room.util.j.d(dVarE0, "backoff_delay_duration");
            int iD13 = androidx.room.util.j.d(dVarE0, "last_enqueue_time");
            int iD14 = androidx.room.util.j.d(dVarE0, "minimum_retention_duration");
            int iD15 = androidx.room.util.j.d(dVarE0, "schedule_requested_at");
            int iD16 = androidx.room.util.j.d(dVarE0, "run_in_foreground");
            int iD17 = androidx.room.util.j.d(dVarE0, "out_of_quota_policy");
            int iD18 = androidx.room.util.j.d(dVarE0, "period_count");
            int iD19 = androidx.room.util.j.d(dVarE0, "generation");
            int iD20 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override");
            int iD21 = androidx.room.util.j.d(dVarE0, "next_schedule_time_override_generation");
            int iD22 = androidx.room.util.j.d(dVarE0, "stop_reason");
            int iD23 = androidx.room.util.j.d(dVarE0, "trace_tag");
            int iD24 = androidx.room.util.j.d(dVarE0, "backoff_on_system_interruptions");
            int iD25 = androidx.room.util.j.d(dVarE0, "required_network_type");
            int iD26 = androidx.room.util.j.d(dVarE0, "required_network_request");
            int iD27 = androidx.room.util.j.d(dVarE0, "requires_charging");
            int iD28 = androidx.room.util.j.d(dVarE0, "requires_device_idle");
            int iD29 = androidx.room.util.j.d(dVarE0, "requires_battery_not_low");
            int iD30 = androidx.room.util.j.d(dVarE0, "requires_storage_not_low");
            int iD31 = androidx.room.util.j.d(dVarE0, "trigger_content_update_delay");
            int iD32 = androidx.room.util.j.d(dVarE0, "trigger_max_content_delay");
            int iD33 = androidx.room.util.j.d(dVarE0, "content_uri_triggers");
            m0 m0Var = null;
            Boolean boolValueOf = null;
            if (dVarE0.A0()) {
                String strB0 = dVarE0.b0(iD);
                WorkInfo.State stateG = z1.g((int) dVarE0.getLong(iD2));
                String strB1 = dVarE0.b0(iD3);
                String strB2 = dVarE0.b0(iD4);
                byte[] blob = dVarE0.getBlob(iD5);
                androidx.work.f.b bVar = androidx.work.f.f5525b;
                androidx.work.f fVarA = bVar.a(blob);
                androidx.work.f fVarA2 = bVar.a(dVarE0.getBlob(iD6));
                long j10 = dVarE0.getLong(iD7);
                long j11 = dVarE0.getLong(iD8);
                long j12 = dVarE0.getLong(iD9);
                int i10 = (int) dVarE0.getLong(iD10);
                BackoffPolicy backoffPolicyD = z1.d((int) dVarE0.getLong(iD11));
                long j13 = dVarE0.getLong(iD12);
                long j14 = dVarE0.getLong(iD13);
                long j15 = dVarE0.getLong(iD14);
                long j16 = dVarE0.getLong(iD15);
                boolean z10 = ((int) dVarE0.getLong(iD16)) != 0;
                OutOfQuotaPolicy outOfQuotaPolicyF = z1.f((int) dVarE0.getLong(iD17));
                int i11 = (int) dVarE0.getLong(iD18);
                int i12 = (int) dVarE0.getLong(iD19);
                long j17 = dVarE0.getLong(iD20);
                int i13 = (int) dVarE0.getLong(iD21);
                int i14 = (int) dVarE0.getLong(iD22);
                String strB3 = dVarE0.isNull(iD23) ? null : dVarE0.b0(iD23);
                Integer numValueOf = dVarE0.isNull(iD24) ? null : Integer.valueOf((int) dVarE0.getLong(iD24));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                m0Var = new m0(strB0, stateG, strB1, strB2, fVarA, fVarA2, j10, j11, j12, new androidx.work.d(z1.l(dVarE0.getBlob(iD26)), z1.e((int) dVarE0.getLong(iD25)), ((int) dVarE0.getLong(iD27)) != 0, ((int) dVarE0.getLong(iD28)) != 0, ((int) dVarE0.getLong(iD29)) != 0, ((int) dVarE0.getLong(iD30)) != 0, dVarE0.getLong(iD31), dVarE0.getLong(iD32), z1.b(dVarE0.getBlob(iD33))), i10, backoffPolicyD, j13, j14, j15, j16, z10, outOfQuotaPolicyF, i11, i12, j17, i13, i14, strB3, boolValueOf);
            }
            return m0Var;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List u0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(new m0.b(dVarE0.b0(0), z1.g((int) dVarE0.getLong(1))));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            boolean z10 = false;
            if (dVarE0.A0() && ((int) dVarE0.getLong(0)) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m w0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x0(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m y0(r1 r1Var, m0 m0Var, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        r1Var.f15797b.c(_connection, m0Var);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int z0(String str, long j10, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.j(1, j10);
            dVarE0.L(2, str2);
            dVarE0.A0();
            return androidx.room.util.i.a(_connection);
        } finally {
            dVarE0.close();
        }
    }

    @Override // n2.n0
    public void A(final String id, final int i10) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.c1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.B0(str, id, i10, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List B(final int i10) {
        final String str = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.o1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.i0(str, i10, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public int C() {
        final String str = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.p1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.A0(str, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public void a(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "DELETE FROM workspec WHERE id=?";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.m1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.h0(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void b(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.f1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.w0(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public int c(final String id, final long j10) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.r0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.z0(str, j10, id, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public List d(final String name) {
        kotlin.jvm.internal.j.f(name, "name");
        final String str = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.q1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.u0(str, name, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public kotlinx.coroutines.flow.b e() {
        final String str = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1";
        return FlowUtil.a(this.f15796a, false, new String[]{"workspec"}, new m8.l() { // from class: n2.n1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r1.v0(str, (z1.b) obj));
            }
        });
    }

    @Override // n2.n0
    public List f(final long j10) {
        final String str = "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.h1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.n0(str, j10, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List g(final int i10) {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.q0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.k0(str, i10, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void h(final String id, final int i10) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET stop_reason=? WHERE id=?";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.k1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.H0(str, i10, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public int i(final WorkInfo.State state, final String id) {
        kotlin.jvm.internal.j.f(state, "state");
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET state=? WHERE id=?";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.t0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.G0(str, state, id, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public List j() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.p0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.p0(str, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void k(final String id, final androidx.work.f output) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(output, "output");
        final String str = "UPDATE workspec SET output=? WHERE id=?";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.a1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.F0(str, output, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void l(final m0 workSpec) {
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.d1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.I0(this.f15676a, workSpec, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void m(final String id, final long j10) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.b1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.E0(str, j10, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List n() {
        final String str = "SELECT * FROM workspec WHERE state=1";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.s0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.o0(str, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List o() {
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.u0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.j0(str, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public void p(final m0 workSpec) {
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.z0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.y0(this.f15836a, workSpec, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List q(final String name) {
        kotlin.jvm.internal.j.f(name, "name");
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.w0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.r0(str, name, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List r() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.j1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.l0(str, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public WorkInfo.State s(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT state FROM workspec WHERE id=?";
        return (WorkInfo.State) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.v0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.q0(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public m0 t(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT * FROM workspec WHERE id=?";
        return (m0) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.o0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.t0(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public int u(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.e1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.C0(str, id, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public int v(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.x0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.D0(str, id, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public List w(final String tag) {
        kotlin.jvm.internal.j.f(tag, "tag");
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.y0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.s0(str, tag, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public List x(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)";
        return (List) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.g1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r1.m0(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.n0
    public int y(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        return ((Number) androidx.room.util.a.c(this.f15796a, false, true, new m8.l() { // from class: n2.i1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.x0(str, id, (z1.b) obj));
            }
        })).intValue();
    }

    @Override // n2.n0
    public int z() {
        final String str = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)";
        return ((Number) androidx.room.util.a.c(this.f15796a, true, false, new m8.l() { // from class: n2.l1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(r1.g0(str, (z1.b) obj));
            }
        })).intValue();
    }
}
