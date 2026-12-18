package a4;

import android.content.SharedPreferences;
import com.facebook.internal.u0;
import com.facebook.z;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f259g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UUID f262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o f265f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = u0.a(z.m()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            o.f269c.a();
        }

        public final m b() {
            SharedPreferences sharedPreferencesA = u0.a(z.m());
            long j10 = sharedPreferencesA.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j11 = sharedPreferencesA.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = sharedPreferencesA.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j10 == 0 || j11 == 0 || string == null) {
                return null;
            }
            m mVar = new m(Long.valueOf(j10), Long.valueOf(j11), null, 4, null);
            mVar.f263d = sharedPreferencesA.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            mVar.l(o.f269c.b());
            mVar.i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            kotlin.jvm.internal.j.e(uuidFromString, "fromString(sessionIDStr)");
            mVar.j(uuidFromString);
            return mVar;
        }

        private a() {
        }
    }

    public m(Long l10, Long l11, UUID sessionId) {
        kotlin.jvm.internal.j.f(sessionId, "sessionId");
        this.f260a = l10;
        this.f261b = l11;
        this.f262c = sessionId;
    }

    public final Long b() {
        Long l10 = this.f264e;
        if (l10 == null) {
            return 0L;
        }
        return l10;
    }

    public final int c() {
        return this.f263d;
    }

    public final UUID d() {
        return this.f262c;
    }

    public final Long e() {
        return this.f261b;
    }

    public final long f() {
        Long l10;
        if (this.f260a == null || (l10 = this.f261b) == null) {
            return 0L;
        }
        if (l10 != null) {
            return l10.longValue() - this.f260a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final o g() {
        return this.f265f;
    }

    public final void h() {
        this.f263d++;
    }

    public final void i(Long l10) {
        this.f264e = l10;
    }

    public final void j(UUID uuid) {
        kotlin.jvm.internal.j.f(uuid, "<set-?>");
        this.f262c = uuid;
    }

    public final void k(Long l10) {
        this.f261b = l10;
    }

    public final void l(o oVar) {
        this.f265f = oVar;
    }

    public final void m() {
        SharedPreferences.Editor editorEdit = u0.a(z.m()).edit();
        Long l10 = this.f260a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 != null ? l10.longValue() : 0L);
        Long l11 = this.f261b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f263d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f262c.toString());
        editorEdit.apply();
        o oVar = this.f265f;
        if (oVar == null || oVar == null) {
            return;
        }
        oVar.a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m(Long l10, Long l11, UUID uuid, int i10, kotlin.jvm.internal.f fVar) {
        if ((i10 & 4) != 0) {
            uuid = UUID.randomUUID();
            kotlin.jvm.internal.j.e(uuid, "randomUUID()");
        }
        this(l10, l11, uuid);
    }
}
