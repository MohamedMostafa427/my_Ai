package com.facebook.internal;

import android.content.Intent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CallbackManagerImpl implements com.facebook.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7900b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f7901c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7902a = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum RequestCodeOffset {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8),
        GamingFriendFinder(9),
        GamingGroupIntegration(10),
        Referral(11),
        GamingContextCreate(12),
        GamingContextSwitch(13),
        GamingContextChoose(14),
        TournamentShareDialog(15),
        TournamentJoinDialog(16);

        private final int offset;

        RequestCodeOffset(int i10) {
            this.offset = i10;
        }

        public final int b() {
            return com.facebook.z.t() + this.offset;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        boolean a(int i10, Intent intent);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final synchronized a b(int i10) {
            return (a) CallbackManagerImpl.f7901c.get(Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(int i10, int i11, Intent intent) {
            a aVarB = b(i10);
            if (aVarB != null) {
                return aVarB.a(i11, intent);
            }
            return false;
        }

        public final synchronized void c(int i10, a callback) {
            kotlin.jvm.internal.k.f(callback, "callback");
            if (CallbackManagerImpl.f7901c.containsKey(Integer.valueOf(i10))) {
                return;
            }
            CallbackManagerImpl.f7901c.put(Integer.valueOf(i10), callback);
        }

        private b() {
        }
    }

    @Override // com.facebook.m
    public boolean a(int i10, int i11, Intent intent) {
        a aVar = (a) this.f7902a.get(Integer.valueOf(i10));
        return aVar != null ? aVar.a(i11, intent) : f7900b.d(i10, i11, intent);
    }

    public final void c(int i10, a callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        this.f7902a.put(Integer.valueOf(i10), callback);
    }

    public final void d(int i10) {
        this.f7902a.remove(Integer.valueOf(i10));
    }
}
