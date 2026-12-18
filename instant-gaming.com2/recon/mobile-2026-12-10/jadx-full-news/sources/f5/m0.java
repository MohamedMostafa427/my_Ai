package f5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m0 implements f5.d, g5.a, f5.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final v4.c f13350j = v4.c.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f13351a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h5.a f13352c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h5.a f13353e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f13354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y7.a f13355i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f13356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f13357b;

        private c(String str, String str2) {
            this.f13356a = str;
            this.f13357b = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface d {
        Object a();
    }

    m0(h5.a aVar, h5.a aVar2, e eVar, v0 v0Var, y7.a aVar3) {
        this.f13351a = v0Var;
        this.f13352c = aVar;
        this.f13353e = aVar2;
        this.f13354h = eVar;
        this.f13355i = aVar3;
    }

    public static /* synthetic */ Object E(long j10, x4.p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(i5.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(i5.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] F(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private LogEventDropped.Reason G0(int i10) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i10 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i10 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i10 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i10 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i10 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i10 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i10 == reason7.getNumber()) {
            return reason7;
        }
        b5.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return reason;
    }

    private void H0(final SQLiteDatabase sQLiteDatabase) {
        Y0(new d() { // from class: f5.w
            @Override // f5.m0.d
            public final Object a() {
                return m0.c0(sQLiteDatabase);
            }
        }, new b() { // from class: f5.e0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.f0((Throwable) obj);
            }
        });
    }

    private long I0(SQLiteDatabase sQLiteDatabase, x4.p pVar) {
        Long lP0 = P0(sQLiteDatabase, pVar);
        if (lP0 != null) {
            return lP0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(i5.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ List J(SQLiteDatabase sQLiteDatabase) {
        return (List) b1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: f5.z
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.n((Cursor) obj);
            }
        });
    }

    private a5.b L0() {
        return a5.b.b().b(a5.d.c().b(J0()).c(e.f13331a.f()).a()).a();
    }

    private long M0() {
        return K0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long N0() {
        return K0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private a5.e O0() {
        final long jA = this.f13352c.a();
        return (a5.e) Q0(new b() { // from class: f5.b0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.z0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long P0(SQLiteDatabase sQLiteDatabase, x4.p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(i5.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) b1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: f5.u
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.d0((Cursor) obj);
            }
        });
    }

    private boolean R0() {
        return M0() * N0() >= this.f13354h.f();
    }

    private List S0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k kVar = (k) listIterator.next();
            if (map.containsKey(Long.valueOf(kVar.c()))) {
                x4.i.a aVarP = kVar.b().p();
                for (c cVar : (Set) map.get(Long.valueOf(kVar.c()))) {
                    aVarP.c(cVar.f13356a, cVar.f13357b);
                }
                listIterator.set(k.a(kVar.c(), kVar.d(), aVarP.d()));
            }
        }
        return list;
    }

    private List T0(SQLiteDatabase sQLiteDatabase, final x4.p pVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lP0 = P0(sQLiteDatabase, pVar);
        if (lP0 == null) {
            return arrayList;
        }
        b1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", FirebaseAnalytics.Param.PRODUCT_ID, "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lP0.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: f5.q
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.s0(this.f13368a, arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ a5.a U(m0 m0Var, Map map, a5.a.C0012a c0012a, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonG0 = m0Var.G0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(reasonG0).b(j10).a());
        }
        m0Var.W0(c0012a, map);
        return c0012a.e(m0Var.O0()).d(m0Var.L0()).c((String) m0Var.f13355i.get()).b();
    }

    private Map U0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb.append(((k) list.get(i10)).c());
            if (i10 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        b1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", AppMeasurementSdk.ConditionalUserProperty.NAME, "value"}, sb.toString(), null, null, null, null), new b() { // from class: f5.s
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.j0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] V0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void W0(a5.a.C0012a c0012a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0012a.a(a5.c.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] X0(long j10) {
        return (byte[]) b1(K0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: f5.a0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.F((Cursor) obj);
            }
        });
    }

    private Object Y0(d dVar, b bVar) {
        long jA = this.f13353e.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f13353e.a() >= ((long) this.f13354h.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public static /* synthetic */ Long Z(m0 m0Var, x4.i iVar, x4.p pVar, SQLiteDatabase sQLiteDatabase) {
        if (m0Var.R0()) {
            m0Var.d(1L, LogEventDropped.Reason.CACHE_FULL, iVar.n());
            return -1L;
        }
        long jI0 = m0Var.I0(sQLiteDatabase, pVar);
        int iE = m0Var.f13354h.e();
        byte[] bArrA = iVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jI0));
        contentValues.put("transport_name", iVar.n());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.o()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        contentValues.put(FirebaseAnalytics.Param.PRODUCT_ID, iVar.l());
        contentValues.put("pseudonymous_id", iVar.m());
        contentValues.put("experiment_ids_clear_blob", iVar.g());
        contentValues.put("experiment_ids_encrypted_blob", iVar.h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    private static v4.c Z0(String str) {
        return str == null ? f13350j : v4.c.b(str);
    }

    private static String a1(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((k) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object b1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object c0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long d0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ a5.e f(long j10, Cursor cursor) {
        cursor.moveToNext();
        return a5.e.c().c(cursor.getLong(0)).b(j10).a();
    }

    public static /* synthetic */ Object f0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object i0(String str, LogEventDropped.Reason reason, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) b1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: f5.r
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(reason.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object j0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ List k(m0 m0Var, x4.p pVar, SQLiteDatabase sQLiteDatabase) {
        List listT0 = m0Var.T0(sQLiteDatabase, pVar, m0Var.f13354h.d());
        for (Priority priority : Priority.values()) {
            if (priority != pVar.d()) {
                int iD = m0Var.f13354h.d() - listT0.size();
                if (iD <= 0) {
                    break;
                }
                listT0.addAll(m0Var.T0(sQLiteDatabase, pVar.f(priority), iD));
            }
        }
        return m0Var.S0(listT0, m0Var.U0(sQLiteDatabase, listT0));
    }

    public static /* synthetic */ List n(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(x4.p.a().b(cursor.getString(1)).d(i5.a.b(cursor.getInt(2))).c(V0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object o(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.d(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ SQLiteDatabase p(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Integer q0(final m0 m0Var, long j10, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = {String.valueOf(j10)};
        b1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: f5.c0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.x(this.f13329a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object s0(m0 m0Var, List list, x4.p pVar, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            x4.i.a aVarO = x4.i.a().n(cursor.getString(1)).i(cursor.getLong(2)).o(cursor.getLong(3));
            if (z10) {
                aVarO.h(new x4.h(Z0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarO.h(new x4.h(Z0(cursor.getString(4)), m0Var.X0(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarO.g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarO.l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarO.m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarO.j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarO.k(cursor.getBlob(11));
            }
            list.add(k.a(j10, pVar, aVarO.d()));
        }
        return null;
    }

    public static /* synthetic */ Object u0(m0 m0Var, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m0Var.f13352c.a()).execute();
        return null;
    }

    public static /* synthetic */ a5.a w0(final m0 m0Var, String str, final Map map, final a5.a.C0012a c0012a, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        return (a5.a) b1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: f5.x
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.U(this.f13391a, map, c0012a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object x(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.d(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object y(final m0 m0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        b1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: f5.p
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.o(this.f13367a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Long y0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ Boolean z(m0 m0Var, x4.p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lP0 = m0Var.P0(sQLiteDatabase, pVar);
        return lP0 == null ? Boolean.FALSE : (Boolean) b1(m0Var.K0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lP0.toString()}), new b() { // from class: f5.o
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ a5.e z0(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (a5.e) b1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: f5.d0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.f(j10, (Cursor) obj);
            }
        });
    }

    @Override // f5.d
    public void D(final x4.p pVar, final long j10) {
        Q0(new b() { // from class: f5.j0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.E(j10, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    long J0() {
        return M0() * N0();
    }

    @Override // f5.d
    public Iterable K() {
        return (Iterable) Q0(new b() { // from class: f5.t
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.J((SQLiteDatabase) obj);
            }
        });
    }

    SQLiteDatabase K0() {
        final v0 v0Var = this.f13351a;
        Objects.requireNonNull(v0Var);
        return (SQLiteDatabase) Y0(new d() { // from class: f5.g0
            @Override // f5.m0.d
            public final Object a() {
                return v0Var.getWritableDatabase();
            }
        }, new b() { // from class: f5.h0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.p((Throwable) obj);
            }
        });
    }

    Object Q0(b bVar) {
        SQLiteDatabase sQLiteDatabaseK0 = K0();
        sQLiteDatabaseK0.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseK0);
            sQLiteDatabaseK0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseK0.endTransaction();
        }
    }

    @Override // f5.d
    public k R(final x4.p pVar, final x4.i iVar) {
        b5.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), iVar.n(), pVar.b());
        long jLongValue = ((Long) Q0(new b() { // from class: f5.v
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.Z(this.f13372a, iVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, pVar, iVar);
    }

    @Override // f5.d
    public Iterable W(final x4.p pVar) {
        return (Iterable) Q0(new b() { // from class: f5.f0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.k(this.f13332a, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // f5.c
    public void a() {
        Q0(new b() { // from class: f5.k0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.u0(this.f13343a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // f5.c
    public a5.a b() {
        final a5.a.C0012a c0012aE = a5.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (a5.a) Q0(new b() { // from class: f5.n
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.w0(this.f13358a, str, map, c0012aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13351a.close();
    }

    @Override // f5.c
    public void d(final long j10, final LogEventDropped.Reason reason, final String str) {
        Q0(new b() { // from class: f5.l0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.i0(str, reason, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // g5.a
    public Object e(g5.a.InterfaceC0171a interfaceC0171a) {
        SQLiteDatabase sQLiteDatabaseK0 = K0();
        H0(sQLiteDatabaseK0);
        try {
            Object objC = interfaceC0171a.c();
            sQLiteDatabaseK0.setTransactionSuccessful();
            return objC;
        } finally {
            sQLiteDatabaseK0.endTransaction();
        }
    }

    @Override // f5.d
    public boolean l0(final x4.p pVar) {
        return ((Boolean) Q0(new b() { // from class: f5.i0
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.z(this.f13338a, pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // f5.d
    public long m0(x4.p pVar) {
        return ((Long) b1(K0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(i5.a.a(pVar.d()))}), new b() { // from class: f5.m
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.y0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // f5.d
    public int r() {
        final long jA = this.f13352c.a() - this.f13354h.c();
        return ((Integer) Q0(new b() { // from class: f5.y
            @Override // f5.m0.b
            public final Object apply(Object obj) {
                return m0.q0(this.f13394a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // f5.d
    public void s(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            K0().compileStatement("DELETE FROM events WHERE _id in " + a1(iterable)).execute();
        }
    }

    @Override // f5.d
    public void x0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + a1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            Q0(new b() { // from class: f5.l
                @Override // f5.m0.b
                public final Object apply(Object obj) {
                    return m0.y(this.f13344a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }
}
