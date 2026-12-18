package com.facebook.appevents;

import android.content.Context;
import com.facebook.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import r3.e0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f7339a = new HashMap();

    private final synchronized e0 e(AccessTokenAppIdPair accessTokenAppIdPair) {
        Context contextM;
        com.facebook.internal.b bVarF;
        e0 e0Var = (e0) this.f7339a.get(accessTokenAppIdPair);
        if (e0Var == null && (bVarF = com.facebook.internal.b.f8051h.f((contextM = z.m()))) != null) {
            e0Var = new e0(bVarF, AppEventsLogger.f7308b.b(contextM));
        }
        if (e0Var == null) {
            return null;
        }
        this.f7339a.put(accessTokenAppIdPair, e0Var);
        return e0Var;
    }

    public final synchronized void a(AccessTokenAppIdPair accessTokenAppIdPair, AppEvent appEvent) {
        k.f(accessTokenAppIdPair, "accessTokenAppIdPair");
        k.f(appEvent, "appEvent");
        e0 e0VarE = e(accessTokenAppIdPair);
        if (e0VarE != null) {
            e0VarE.a(appEvent);
        }
    }

    public final synchronized void b(PersistedEvents persistedEvents) {
        if (persistedEvents == null) {
            return;
        }
        for (Map.Entry entry : persistedEvents.b()) {
            e0 e0VarE = e((AccessTokenAppIdPair) entry.getKey());
            if (e0VarE != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    e0VarE.a((AppEvent) it.next());
                }
            }
        }
    }

    public final synchronized e0 c(AccessTokenAppIdPair accessTokenAppIdPair) {
        k.f(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (e0) this.f7339a.get(accessTokenAppIdPair);
    }

    public final synchronized int d() {
        int iD;
        Iterator it = this.f7339a.values().iterator();
        iD = 0;
        while (it.hasNext()) {
            iD += ((e0) it.next()).d();
        }
        return iD;
    }

    public final synchronized Set f() {
        Set setKeySet;
        setKeySet = this.f7339a.keySet();
        k.e(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
