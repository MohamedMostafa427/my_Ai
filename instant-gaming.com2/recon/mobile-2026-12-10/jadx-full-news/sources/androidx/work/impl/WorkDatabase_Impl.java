package androidx.work.impl;

import androidx.room.InvalidationTracker;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n2.r1;
import n2.u1;
import n2.y1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final z7.f f5553o = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.s0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.n0(this.f5766a);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final z7.f f5554p = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.t0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.h0(this.f5768a);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z7.f f5555q = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.u0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.o0(this.f5769a);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final z7.f f5556r = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.v0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.k0(this.f5870a);
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final z7.f f5557s = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.w0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.l0(this.f5875a);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final z7.f f5558t = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.x0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.m0(this.f5877a);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final z7.f f5559u = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.y0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.i0(this.f5879a);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final z7.f f5560v = kotlin.a.b(new m8.a() { // from class: androidx.work.impl.z0
        @Override // m8.a
        public final Object invoke() {
            return WorkDatabase_Impl.j0(this.f5882a);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends androidx.room.y {
        a() {
            super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        }

        @Override // androidx.room.y
        public void a(z1.b connection) throws Exception {
            kotlin.jvm.internal.k.f(connection, "connection");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            z1.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            z1.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            z1.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
        }

        @Override // androidx.room.y
        public void b(z1.b connection) throws Exception {
            kotlin.jvm.internal.k.f(connection, "connection");
            z1.a.a(connection, "DROP TABLE IF EXISTS `Dependency`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `WorkSpec`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `WorkTag`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `SystemIdInfo`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `WorkName`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `WorkProgress`");
            z1.a.a(connection, "DROP TABLE IF EXISTS `Preference`");
        }

        @Override // androidx.room.y
        public void f(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
        }

        @Override // androidx.room.y
        public void g(z1.b connection) throws Exception {
            kotlin.jvm.internal.k.f(connection, "connection");
            z1.a.a(connection, "PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.J(connection);
        }

        @Override // androidx.room.y
        public void h(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
        }

        @Override // androidx.room.y
        public void i(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            androidx.room.util.a.a(connection);
        }

        @Override // androidx.room.y
        public androidx.room.y.a j(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("work_spec_id", new androidx.room.util.o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap.put("prerequisite_id", new androidx.room.util.o.a("prerequisite_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("id")));
            linkedHashSet.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("prerequisite_id"), kotlin.collections.k.e("id")));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new androidx.room.util.o.d("index_Dependency_work_spec_id", false, kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("ASC")));
            linkedHashSet2.add(new androidx.room.util.o.d("index_Dependency_prerequisite_id", false, kotlin.collections.k.e("prerequisite_id"), kotlin.collections.k.e("ASC")));
            androidx.room.util.o oVar = new androidx.room.util.o("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
            androidx.room.util.o.b bVar = androidx.room.util.o.f4798e;
            androidx.room.util.o oVarA = bVar.a(connection, "Dependency");
            if (!oVar.equals(oVarA)) {
                return new androidx.room.y.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + oVar + "\n Found:\n" + oVarA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("id", new androidx.room.util.o.a("id", "TEXT", true, 1, null, 1));
            linkedHashMap2.put(RemoteConfigConstants.ResponseFieldKey.STATE, new androidx.room.util.o.a(RemoteConfigConstants.ResponseFieldKey.STATE, "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("worker_class_name", new androidx.room.util.o.a("worker_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input_merger_class_name", new androidx.room.util.o.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input", new androidx.room.util.o.a("input", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("output", new androidx.room.util.o.a("output", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("initial_delay", new androidx.room.util.o.a("initial_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("interval_duration", new androidx.room.util.o.a("interval_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("flex_duration", new androidx.room.util.o.a("flex_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_attempt_count", new androidx.room.util.o.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_policy", new androidx.room.util.o.a("backoff_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_delay_duration", new androidx.room.util.o.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("last_enqueue_time", new androidx.room.util.o.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            linkedHashMap2.put("minimum_retention_duration", new androidx.room.util.o.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("schedule_requested_at", new androidx.room.util.o.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_in_foreground", new androidx.room.util.o.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("out_of_quota_policy", new androidx.room.util.o.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("period_count", new androidx.room.util.o.a("period_count", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("generation", new androidx.room.util.o.a("generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("next_schedule_time_override", new androidx.room.util.o.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            linkedHashMap2.put("next_schedule_time_override_generation", new androidx.room.util.o.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("stop_reason", new androidx.room.util.o.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            linkedHashMap2.put("trace_tag", new androidx.room.util.o.a("trace_tag", "TEXT", false, 0, null, 1));
            linkedHashMap2.put("backoff_on_system_interruptions", new androidx.room.util.o.a("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
            linkedHashMap2.put("required_network_type", new androidx.room.util.o.a("required_network_type", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("required_network_request", new androidx.room.util.o.a("required_network_request", "BLOB", true, 0, "x''", 1));
            linkedHashMap2.put("requires_charging", new androidx.room.util.o.a("requires_charging", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_device_idle", new androidx.room.util.o.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_battery_not_low", new androidx.room.util.o.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_storage_not_low", new androidx.room.util.o.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_content_update_delay", new androidx.room.util.o.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_max_content_delay", new androidx.room.util.o.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("content_uri_triggers", new androidx.room.util.o.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new androidx.room.util.o.d("index_WorkSpec_schedule_requested_at", false, kotlin.collections.k.e("schedule_requested_at"), kotlin.collections.k.e("ASC")));
            linkedHashSet4.add(new androidx.room.util.o.d("index_WorkSpec_last_enqueue_time", false, kotlin.collections.k.e("last_enqueue_time"), kotlin.collections.k.e("ASC")));
            androidx.room.util.o oVar2 = new androidx.room.util.o("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
            androidx.room.util.o oVarA2 = bVar.a(connection, "WorkSpec");
            if (!oVar2.equals(oVarA2)) {
                return new androidx.room.y.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + oVar2 + "\n Found:\n" + oVarA2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("tag", new androidx.room.util.o.a("tag", "TEXT", true, 1, null, 1));
            linkedHashMap3.put("work_spec_id", new androidx.room.util.o.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("id")));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new androidx.room.util.o.d("index_WorkTag_work_spec_id", false, kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("ASC")));
            androidx.room.util.o oVar3 = new androidx.room.util.o("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
            androidx.room.util.o oVarA3 = bVar.a(connection, "WorkTag");
            if (!oVar3.equals(oVarA3)) {
                return new androidx.room.y.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + oVar3 + "\n Found:\n" + oVarA3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("work_spec_id", new androidx.room.util.o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap4.put("generation", new androidx.room.util.o.a("generation", "INTEGER", true, 2, "0", 1));
            linkedHashMap4.put("system_id", new androidx.room.util.o.a("system_id", "INTEGER", true, 0, null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("id")));
            androidx.room.util.o oVar4 = new androidx.room.util.o("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
            androidx.room.util.o oVarA4 = bVar.a(connection, "SystemIdInfo");
            if (!oVar4.equals(oVarA4)) {
                return new androidx.room.y.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + oVar4 + "\n Found:\n" + oVarA4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put(AppMeasurementSdk.ConditionalUserProperty.NAME, new androidx.room.util.o.a(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT", true, 1, null, 1));
            linkedHashMap5.put("work_spec_id", new androidx.room.util.o.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("id")));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new androidx.room.util.o.d("index_WorkName_work_spec_id", false, kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("ASC")));
            androidx.room.util.o oVar5 = new androidx.room.util.o("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
            androidx.room.util.o oVarA5 = bVar.a(connection, "WorkName");
            if (!oVar5.equals(oVarA5)) {
                return new androidx.room.y.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + oVar5 + "\n Found:\n" + oVarA5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("work_spec_id", new androidx.room.util.o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap6.put("progress", new androidx.room.util.o.a("progress", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new androidx.room.util.o.c("WorkSpec", "CASCADE", "CASCADE", kotlin.collections.k.e("work_spec_id"), kotlin.collections.k.e("id")));
            androidx.room.util.o oVar6 = new androidx.room.util.o("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
            androidx.room.util.o oVarA6 = bVar.a(connection, "WorkProgress");
            if (!oVar6.equals(oVarA6)) {
                return new androidx.room.y.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + oVar6 + "\n Found:\n" + oVarA6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("key", new androidx.room.util.o.a("key", "TEXT", true, 1, null, 1));
            linkedHashMap7.put("long_value", new androidx.room.util.o.a("long_value", "INTEGER", false, 0, null, 1));
            androidx.room.util.o oVar7 = new androidx.room.util.o("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
            androidx.room.util.o oVarA7 = bVar.a(connection, "Preference");
            if (oVar7.equals(oVarA7)) {
                return new androidx.room.y.a(true, null);
            }
            return new androidx.room.y.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + oVar7 + "\n Found:\n" + oVarA7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.g h0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.g(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.l i0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.l(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.q j0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.q(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.x k0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.x(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.e0 l0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.e0(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2.k0 m0(WorkDatabase_Impl workDatabase_Impl) {
        return new n2.k0(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 n0(WorkDatabase_Impl workDatabase_Impl) {
        return new r1(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y1 o0(WorkDatabase_Impl workDatabase_Impl) {
        return new y1(workDatabase_Impl);
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.b R() {
        return (n2.b) this.f5554p.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.i S() {
        return (n2.i) this.f5559u.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.m T() {
        return (n2.m) this.f5560v.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.s U() {
        return (n2.s) this.f5556r.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.b0 V() {
        return (n2.b0) this.f5557s.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.g0 W() {
        return (n2.g0) this.f5558t.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public n2.n0 X() {
        return (n2.n0) this.f5553o.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public u1 Y() {
        return (u1) this.f5555q.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public List j(Map autoMigrationSpecs) {
        kotlin.jvm.internal.k.f(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j0());
        arrayList.add(new k0());
        arrayList.add(new l0());
        arrayList.add(new m0());
        arrayList.add(new n0());
        arrayList.add(new o0());
        arrayList.add(new p0());
        arrayList.add(new q0());
        arrayList.add(new r0());
        return arrayList;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker m() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public androidx.room.y n() {
        return new a();
    }

    @Override // androidx.room.RoomDatabase
    public Set x() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map z() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.n0.class), r1.f15779d.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.b.class), n2.g.f15675c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(u1.class), y1.f15815c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.s.class), n2.x.f15806c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.b0.class), n2.e0.f15664c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.g0.class), n2.k0.f15696c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.i.class), n2.l.f15702c.a());
        linkedHashMap.put(kotlin.jvm.internal.m.b(n2.m.class), n2.q.f15767b.a());
        return linkedHashMap;
    }
}
