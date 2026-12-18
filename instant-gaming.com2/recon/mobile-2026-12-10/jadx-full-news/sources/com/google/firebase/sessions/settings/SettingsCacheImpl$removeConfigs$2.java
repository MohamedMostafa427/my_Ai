package com.google.firebase.sessions.settings;

import e8.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
@d(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$removeConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
final class SettingsCacheImpl$removeConfigs$2 extends SuspendLambda implements p {
    int label;

    SettingsCacheImpl$removeConfigs$2(c cVar) {
        super(2, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(Object obj, c cVar) {
        return new SettingsCacheImpl$removeConfigs$2(cVar);
    }

    @Override // m8.p
    public final Object invoke(SessionConfigs sessionConfigs, c cVar) {
        return ((SettingsCacheImpl$removeConfigs$2) create(sessionConfigs, cVar)).invokeSuspend(m.f18828a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        a.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        return SessionConfigsSerializer.INSTANCE.getDefaultValue();
    }
}
