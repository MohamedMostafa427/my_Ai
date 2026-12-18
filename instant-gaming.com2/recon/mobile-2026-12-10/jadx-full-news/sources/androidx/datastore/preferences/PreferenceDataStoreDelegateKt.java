package androidx.datastore.preferences;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.y0;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceDataStoreDelegateKt {
    public static final o8.a a(String name, d1.b bVar, l produceMigrations, l0 scope) {
        k.f(name, "name");
        k.f(produceMigrations, "produceMigrations");
        k.f(scope, "scope");
        return new PreferenceDataStoreSingletonDelegate(name, bVar, produceMigrations, scope);
    }

    public static /* synthetic */ o8.a b(String str, d1.b bVar, l lVar, l0 l0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            lVar = new l() { // from class: androidx.datastore.preferences.PreferenceDataStoreDelegateKt$preferencesDataStore$1
                @Override // m8.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final List invoke(Context it) {
                    k.f(it, "it");
                    return kotlin.collections.k.l();
                }
            };
        }
        if ((i10 & 8) != 0) {
            l0Var = m0.a(y0.b().f(m2.b(null, 1, null)));
        }
        return a(str, bVar, lVar, l0Var);
    }
}
