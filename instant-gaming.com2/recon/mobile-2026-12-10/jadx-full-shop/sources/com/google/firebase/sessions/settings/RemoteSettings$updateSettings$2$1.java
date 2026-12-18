package com.google.firebase.sessions.settings;

import android.util.Log;
import com.google.firebase.sessions.FirebaseSessions;
import com.karumi.dexter.R;
import e8.c;
import java.util.Objects;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.j;
import m8.p;
import org.json.JSONException;
import org.json.JSONObject;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
@d(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend")
final class RemoteSettings$updateSettings$2$1 extends SuspendLambda implements p {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, c cVar) {
        super(2, cVar);
        this.this$0 = remoteSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(Object obj, c cVar) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, cVar);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Boolean bool;
        Double d10;
        Integer num;
        SettingsCache settingsCache;
        int defaultCacheDuration;
        SessionConfigs sessionConfigs;
        Integer num2;
        Double d11;
        Object obj2;
        Object objF = a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            JSONObject jSONObject = (JSONObject) this.L$0;
            Objects.toString(jSONObject);
            Integer num3 = 0;
            Integer num4 = null;
            Boolean bool2 = null;
            if (jSONObject.has("app_quality")) {
                Object obj3 = jSONObject.get("app_quality");
                j.d(obj3, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) obj3;
                try {
                    Boolean bool3 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                    try {
                        d11 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                        try {
                            num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                            try {
                                num4 = jSONObject2.has("cache_duration") ? (Integer) jSONObject2.get("cache_duration") : null;
                                m mVar = m.f18844a;
                                num = num2;
                                d10 = d11;
                                bool = bool3;
                                num3 = num4;
                            } catch (JSONException e10) {
                                e = e10;
                                Integer num5 = num4;
                                bool2 = bool3;
                                obj2 = num5;
                                kotlin.coroutines.jvm.internal.a.b(Log.e(FirebaseSessions.TAG, "Error parsing the configs remotely fetched: ", e));
                                num = num2;
                                d10 = d11;
                                bool = bool2;
                                num3 = obj2;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            num2 = null;
                            bool2 = bool3;
                            obj2 = null;
                        }
                    } catch (JSONException e12) {
                        e = e12;
                        num2 = null;
                        d11 = null;
                        bool2 = bool3;
                        obj2 = d11;
                        kotlin.coroutines.jvm.internal.a.b(Log.e(FirebaseSessions.TAG, "Error parsing the configs remotely fetched: ", e));
                        num = num2;
                        d10 = d11;
                        bool = bool2;
                        num3 = obj2;
                        settingsCache = this.this$0.settingsCache;
                        if (num3 != 0) {
                            defaultCacheDuration = num3.intValue();
                        } else {
                            defaultCacheDuration = RemoteSettings.Companion.getDefaultCacheDuration();
                        }
                        sessionConfigs = new SessionConfigs(bool, d10, num, kotlin.coroutines.jvm.internal.a.b(defaultCacheDuration), kotlin.coroutines.jvm.internal.a.c(this.this$0.timeProvider.currentTime().getSeconds()));
                        this.label = 1;
                        if (settingsCache.updateConfigs(sessionConfigs, this) == objF) {
                            return objF;
                        }
                        return m.f18844a;
                    }
                } catch (JSONException e13) {
                    e = e13;
                    num2 = null;
                    d11 = null;
                }
            } else {
                bool = null;
                d10 = null;
                num = null;
            }
            settingsCache = this.this$0.settingsCache;
            if (num3 != 0) {
                defaultCacheDuration = num3.intValue();
            } else {
                defaultCacheDuration = RemoteSettings.Companion.getDefaultCacheDuration();
            }
            sessionConfigs = new SessionConfigs(bool, d10, num, kotlin.coroutines.jvm.internal.a.b(defaultCacheDuration), kotlin.coroutines.jvm.internal.a.c(this.this$0.timeProvider.currentTime().getSeconds()));
            this.label = 1;
            if (settingsCache.updateConfigs(sessionConfigs, this) == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return m.f18844a;
    }

    @Override // m8.p
    public final Object invoke(JSONObject jSONObject, c cVar) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, cVar)).invokeSuspend(m.f18844a);
    }
}
