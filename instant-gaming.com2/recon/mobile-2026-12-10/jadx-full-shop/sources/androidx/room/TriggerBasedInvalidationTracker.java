package androidx.room;

import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.perf.FirebasePerformance;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class TriggerBasedInvalidationTracker {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f4567l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f4568m = {"INSERT", "UPDATE", FirebasePerformance.HttpMethod.DELETE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f4569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m8.l f4573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f4575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ObservedTableStates f4576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ObservedTableVersions f4577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f4578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m8.a f4579k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }

        private a() {
        }
    }

    public TriggerBasedInvalidationTracker(RoomDatabase database, Map shadowTablesMap, Map viewTables, String[] tableNames, boolean z10, m8.l onInvalidatedTablesIds) {
        String lowerCase;
        kotlin.jvm.internal.j.f(database, "database");
        kotlin.jvm.internal.j.f(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.j.f(viewTables, "viewTables");
        kotlin.jvm.internal.j.f(tableNames, "tableNames");
        kotlin.jvm.internal.j.f(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.f4569a = database;
        this.f4570b = shadowTablesMap;
        this.f4571c = viewTables;
        this.f4572d = z10;
        this.f4573e = onInvalidatedTablesIds;
        this.f4578j = new AtomicBoolean(false);
        this.f4579k = new m8.a() { // from class: androidx.room.l0
            @Override // m8.a
            public final Object invoke() {
                return Boolean.valueOf(TriggerBasedInvalidationTracker.o());
            }
        };
        this.f4574f = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            kotlin.jvm.internal.j.e(lowerCase2, "toLowerCase(...)");
            this.f4574f.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.f4570b.get(tableNames[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                kotlin.jvm.internal.j.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.f4575g = strArr;
        for (Map.Entry entry : this.f4570b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            kotlin.jvm.internal.j.e(lowerCase3, "toLowerCase(...)");
            if (this.f4574f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                kotlin.jvm.internal.j.e(lowerCase4, "toLowerCase(...)");
                Map map = this.f4574f;
                map.put(lowerCase4, kotlin.collections.w.i(map, lowerCase3));
            }
        }
        this.f4576h = new ObservedTableStates(this.f4575g.length);
        this.f4577i = new ObservedTableVersions(this.f4575g.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(o oVar, e8.c cVar) throws Throwable {
        TriggerBasedInvalidationTracker$checkInvalidatedTables$1 triggerBasedInvalidationTracker$checkInvalidatedTables$1;
        if (cVar instanceof TriggerBasedInvalidationTracker$checkInvalidatedTables$1) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = (TriggerBasedInvalidationTracker$checkInvalidatedTables$1) cVar;
            int i10 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(this, cVar);
            }
        } else {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(this, cVar);
        }
        Object objA = triggerBasedInvalidationTracker$checkInvalidatedTables$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.label;
        if (i11 == 0) {
            kotlin.d.b(objA);
            m8.l lVar = new m8.l() { // from class: androidx.room.k0
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return TriggerBasedInvalidationTracker.k((z1.d) obj);
                }
            };
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0 = oVar;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = 1;
            objA = oVar.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", lVar, triggerBasedInvalidationTracker$checkInvalidatedTables$1);
            if (objA != objF) {
            }
            return objF;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0;
            kotlin.d.b(objA);
            return set;
        }
        oVar = (o) triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0;
        kotlin.d.b(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0 = set2;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = 2;
            if (j0.b(oVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", triggerBasedInvalidationTracker$checkInvalidatedTables$1) == objF) {
                return objF;
            }
        }
        return set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(z1.d statement) {
        kotlin.jvm.internal.j.f(statement, "statement");
        Set setB = kotlin.collections.c0.b();
        while (statement.A0()) {
            setB.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return kotlin.collections.c0.a(setB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(e8.c cVar) throws Throwable {
        TriggerBasedInvalidationTracker$notifyInvalidation$1 triggerBasedInvalidationTracker$notifyInvalidation$1;
        u1.a aVar;
        Throwable th;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
        if (cVar instanceof TriggerBasedInvalidationTracker$notifyInvalidation$1) {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = (TriggerBasedInvalidationTracker$notifyInvalidation$1) cVar;
            int i10 = triggerBasedInvalidationTracker$notifyInvalidation$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                triggerBasedInvalidationTracker$notifyInvalidation$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(this, cVar);
            }
        } else {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(this, cVar);
        }
        Object obj = triggerBasedInvalidationTracker$notifyInvalidation$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = triggerBasedInvalidationTracker$notifyInvalidation$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            u1.a aVarS = this.f4569a.s();
            if (!aVarS.a()) {
                return kotlin.collections.c0.e();
            }
            try {
                if (!this.f4578j.compareAndSet(true, false)) {
                    Set setE = kotlin.collections.c0.e();
                    aVarS.c();
                    return setE;
                }
                if (!((Boolean) this.f4579k.invoke()).booleanValue()) {
                    Set setE2 = kotlin.collections.c0.e();
                    aVarS.c();
                    return setE2;
                }
                RoomDatabase roomDatabase = this.f4569a;
                TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1(this, null);
                triggerBasedInvalidationTracker$notifyInvalidation$1.L$0 = this;
                triggerBasedInvalidationTracker$notifyInvalidation$1.L$1 = aVarS;
                triggerBasedInvalidationTracker$notifyInvalidation$1.label = 1;
                Object objQ = roomDatabase.Q(false, triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1, triggerBasedInvalidationTracker$notifyInvalidation$1);
                if (objQ == objF) {
                    return objF;
                }
                aVar = aVarS;
                obj = objQ;
                triggerBasedInvalidationTracker = this;
            } catch (Throwable th2) {
                aVar = aVarS;
                th = th2;
                aVar.c();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (u1.a) triggerBasedInvalidationTracker$notifyInvalidation$1.L$1;
            triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) triggerBasedInvalidationTracker$notifyInvalidation$1.L$0;
            try {
                kotlin.d.b(obj);
            } catch (Throwable th3) {
                th = th3;
                aVar.c();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            triggerBasedInvalidationTracker.f4577i.b(set);
            triggerBasedInvalidationTracker.f4573e.invoke(set);
        }
        aVar.c();
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o() {
        return true;
    }

    private final String[] t(String[] strArr) {
        Set setB = kotlin.collections.c0.b();
        for (String str : strArr) {
            Map map = this.f4571c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.j.e(lowerCase, "toLowerCase(...)");
            Set set = (Set) map.get(lowerCase);
            if (set != null) {
                setB.addAll(set);
            } else {
                setB.add(str);
            }
        }
        return (String[]) kotlin.collections.c0.a(setB).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:30:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ff, code lost:
    
        if (androidx.room.j0.b(r11, r3, r4) == r5) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ff -> B:29:0x0102). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(androidx.room.o r18, int r19, e8.c r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker.v(androidx.room.o, int, e8.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(androidx.room.o r10, int r11, e8.c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.L$0
            androidx.room.o r5 = (androidx.room.o) r5
            kotlin.d.b(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            kotlin.d.b(r12)
            java.lang.String[] r12 = r9.f4575g
            r11 = r12[r11]
            java.lang.String[] r12 = androidx.room.TriggerBasedInvalidationTracker.f4568m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            androidx.room.TriggerBasedInvalidationTracker$a r6 = androidx.room.TriggerBasedInvalidationTracker.f4567l
            java.lang.String r5 = androidx.room.TriggerBasedInvalidationTracker.a.a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r2
            r0.I$0 = r4
            r0.I$1 = r10
            r0.label = r3
            java.lang.Object r5 = androidx.room.j0.b(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            z7.m r10 = z7.m.f18844a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker.w(androidx.room.o, int, e8.c):java.lang.Object");
    }

    public final void l(z1.b connection) throws Exception {
        kotlin.jvm.internal.j.f(connection, "connection");
        z1.d dVarE0 = connection.E0("PRAGMA query_only");
        try {
            dVarE0.A0();
            boolean zI = dVarE0.I(0);
            k8.a.a(dVarE0, null);
            if (zI) {
                return;
            }
            z1.a.a(connection, "PRAGMA temp_store = MEMORY");
            z1.a.a(connection, "PRAGMA recursive_triggers = 1");
            z1.a.a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.f4572d) {
                z1.a.a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                z1.a.a(connection, kotlin.text.f.H("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.f4576h.a();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    public final kotlinx.coroutines.flow.b m(String[] resolvedTableNames, int[] tableIds, boolean z10) {
        kotlin.jvm.internal.j.f(resolvedTableNames, "resolvedTableNames");
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        return kotlinx.coroutines.flow.d.p(new TriggerBasedInvalidationTracker$createFlow$1(this, tableIds, z10, resolvedTableNames, null));
    }

    public final boolean p(int[] tableIds) {
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        return this.f4576h.c(tableIds);
    }

    public final boolean q(int[] tableIds) {
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        return this.f4576h.d(tableIds);
    }

    public final void r(m8.a onRefreshScheduled, m8.a onRefreshCompleted) {
        kotlin.jvm.internal.j.f(onRefreshScheduled, "onRefreshScheduled");
        kotlin.jvm.internal.j.f(onRefreshCompleted, "onRefreshCompleted");
        if (this.f4578j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            kotlinx.coroutines.i.d(this.f4569a.t(), new kotlinx.coroutines.k0("Room Invalidation Tracker Refresh"), null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(this, onRefreshCompleted, null), 2, null);
        }
    }

    public final void s() {
        this.f4576h.e();
    }

    public final void u(m8.a aVar) {
        kotlin.jvm.internal.j.f(aVar, "<set-?>");
        this.f4579k = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(e8.c cVar) throws Throwable {
        TriggerBasedInvalidationTracker$syncTriggers$1 triggerBasedInvalidationTracker$syncTriggers$1;
        u1.a aVar;
        Throwable th;
        if (cVar instanceof TriggerBasedInvalidationTracker$syncTriggers$1) {
            triggerBasedInvalidationTracker$syncTriggers$1 = (TriggerBasedInvalidationTracker$syncTriggers$1) cVar;
            int i10 = triggerBasedInvalidationTracker$syncTriggers$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                triggerBasedInvalidationTracker$syncTriggers$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, cVar);
            }
        } else {
            triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, cVar);
        }
        Object obj = triggerBasedInvalidationTracker$syncTriggers$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = triggerBasedInvalidationTracker$syncTriggers$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            u1.a aVarS = this.f4569a.s();
            if (aVarS.a()) {
                try {
                    RoomDatabase roomDatabase = this.f4569a;
                    TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this, null);
                    triggerBasedInvalidationTracker$syncTriggers$1.L$0 = aVarS;
                    triggerBasedInvalidationTracker$syncTriggers$1.label = 1;
                    if (roomDatabase.Q(false, triggerBasedInvalidationTracker$syncTriggers$2$1, triggerBasedInvalidationTracker$syncTriggers$1) == objF) {
                        return objF;
                    }
                    aVar = aVarS;
                    aVar.c();
                } catch (Throwable th2) {
                    aVar = aVarS;
                    th = th2;
                    aVar.c();
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (u1.a) triggerBasedInvalidationTracker$syncTriggers$1.L$0;
            try {
                kotlin.d.b(obj);
                aVar.c();
            } catch (Throwable th3) {
                th = th3;
                aVar.c();
                throw th;
            }
        }
        return z7.m.f18844a;
    }

    public final Pair y(String[] names) {
        kotlin.jvm.internal.j.f(names, "names");
        String[] strArrT = t(names);
        int length = strArrT.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrT[i10];
            Map map = this.f4574f;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.j.e(lowerCase, "toLowerCase(...)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i10] = num.intValue();
        }
        return z7.g.a(strArrT, iArr);
    }
}
