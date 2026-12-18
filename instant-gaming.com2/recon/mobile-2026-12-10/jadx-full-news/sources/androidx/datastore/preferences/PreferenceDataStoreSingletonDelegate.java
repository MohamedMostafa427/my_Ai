package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.g;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.l0;
import m8.l;
import s8.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStoreSingletonDelegate implements o8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1.b f3043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f3044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l0 f3045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f3046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile g f3047f;

    public PreferenceDataStoreSingletonDelegate(String name, d1.b bVar, l produceMigrations, l0 scope) {
        k.f(name, "name");
        k.f(produceMigrations, "produceMigrations");
        k.f(scope, "scope");
        this.f3042a = name;
        this.f3043b = bVar;
        this.f3044c = produceMigrations;
        this.f3045d = scope;
        this.f3046e = new Object();
    }

    @Override // o8.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g a(Context thisRef, f property) {
        g gVar;
        k.f(thisRef, "thisRef");
        k.f(property, "property");
        g gVar2 = this.f3047f;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (this.f3046e) {
            try {
                if (this.f3047f == null) {
                    final Context applicationContext = thisRef.getApplicationContext();
                    PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.f3065a;
                    d1.b bVar = this.f3043b;
                    l lVar = this.f3044c;
                    k.e(applicationContext, "applicationContext");
                    this.f3047f = preferenceDataStoreFactory.b(bVar, (List) lVar.invoke(applicationContext), this.f3045d, new m8.a() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // m8.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final File invoke() {
                            Context applicationContext2 = applicationContext;
                            k.e(applicationContext2, "applicationContext");
                            return a.a(applicationContext2, this.f3042a);
                        }
                    });
                }
                gVar = this.f3047f;
                k.c(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }
}
