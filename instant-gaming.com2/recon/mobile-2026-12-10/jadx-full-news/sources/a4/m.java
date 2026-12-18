package a4;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.z;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f264g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UUID f267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o f270f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(z.m()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            o.f274c.a();
        }

        public final m b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(z.m());
            long j10 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j11 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j10 == 0 || j11 == 0 || string == null) {
                return null;
            }
            m mVar = new m(Long.valueOf(j10), Long.valueOf(j11), null, 4, null);
            mVar.f268d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            mVar.l(o.f274c.b());
            mVar.i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            kotlin.jvm.internal.k.e(uuidFromString, "fromString(sessionIDStr)");
            mVar.j(uuidFromString);
            return mVar;
        }

        private a() {
        }
    }

    public m(Long l10, Long l11, UUID sessionId) {
        kotlin.jvm.internal.k.f(sessionId, "sessionId");
        this.f265a = l10;
        this.f266b = l11;
        this.f267c = sessionId;
    }

    public final Long b() {
        Long l10 = this.f269e;
        if (l10 == null) {
            return 0L;
        }
        return l10;
    }

    public final int c() {
        return this.f268d;
    }

    public final UUID d() {
        return this.f267c;
    }

    public final Long e() {
        return this.f266b;
    }

    public final long f() {
        Long l10;
        if (this.f265a == null || (l10 = this.f266b) == null) {
            return 0L;
        }
        if (l10 != null) {
            return l10.longValue() - this.f265a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final o g() {
        return this.f270f;
    }

    public final void h() {
        this.f268d++;
    }

    public final void i(Long l10) {
        this.f269e = l10;
    }

    public final void j(UUID uuid) {
        kotlin.jvm.internal.k.f(uuid, "<set-?>");
        this.f267c = uuid;
    }

    public final void k(Long l10) {
        this.f266b = l10;
    }

    public final void l(o oVar) {
        this.f270f = oVar;
    }

    public final void m() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(z.m()).edit();
        Long l10 = this.f265a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 != null ? l10.longValue() : 0L);
        Long l11 = this.f266b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f268d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f267c.toString());
        editorEdit.apply();
        o oVar = this.f270f;
        if (oVar == null || oVar == null) {
            return;
        }
        oVar.a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m(Long l10, Long l11, UUID uuid, int i10, kotlin.jvm.internal.f fVar) {
        if ((i10 & 4) != 0) {
            uuid = UUID.randomUUID();
            kotlin.jvm.internal.k.e(uuid, "randomUUID()");
        }
        this(l10, l11, uuid);
    }
}
