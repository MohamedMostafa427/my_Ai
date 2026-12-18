package com.google.firebase.sessions.settings;

import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.R;
import e8.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
@d(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle}, m = "removeConfigs$com_google_firebase_firebase_sessions")
final class SettingsCacheImpl$removeConfigs$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsCacheImpl$removeConfigs$1(SettingsCacheImpl settingsCacheImpl, c cVar) {
        super(cVar);
        this.this$0 = settingsCacheImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= RecyclerView.UNDEFINED_DURATION;
        return this.this$0.removeConfigs$com_google_firebase_firebase_sessions(this);
    }
}
