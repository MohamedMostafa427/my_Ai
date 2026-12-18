package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.g;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l0;
import m8.l;
import s8.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStoreSingletonDelegate implements o8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1.b f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f3039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l0 f3040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f3041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile g f3042f;

    public PreferenceDataStoreSingletonDelegate(String name, d1.b bVar, l produceMigrations, l0 scope) {
        j.f(name, "name");
        j.f(produceMigrations, "produceMigrations");
        j.f(scope, "scope");
        this.f3037a = name;
        this.f3038b = bVar;
        this.f3039c = produceMigrations;
        this.f3040d = scope;
        this.f3041e = new Object();
    }

    @Override // o8.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g a(Context thisRef, f property) {
        g gVar;
        j.f(thisRef, "thisRef");
        j.f(property, "property");
        g gVar2 = this.f3042f;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (this.f3041e) {
            try {
                if (this.f3042f == null) {
                    final Context applicationContext = thisRef.getApplicationContext();
                    PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.f3060a;
                    d1.b bVar = this.f3038b;
                    l lVar = this.f3039c;
                    j.e(applicationContext, "applicationContext");
                    this.f3042f = preferenceDataStoreFactory.b(bVar, (List) lVar.invoke(applicationContext), this.f3040d, new m8.a() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // m8.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final File invoke() {
                            Context applicationContext2 = applicationContext;
                            j.e(applicationContext2, "applicationContext");
                            return a.a(applicationContext2, this.f3037a);
                        }
                    });
                }
                gVar = this.f3042f;
                j.c(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }
}
