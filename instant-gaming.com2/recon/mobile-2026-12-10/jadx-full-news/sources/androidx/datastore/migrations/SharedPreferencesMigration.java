package androidx.datastore.migrations;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.core.f;
import androidx.recyclerview.widget.RecyclerView;
import e8.c;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.k;
import m8.p;
import m8.q;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesMigration implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f3032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z7.f f3035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f3036f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @d(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p {
        int label;

        AnonymousClass3(c cVar) {
            super(2, cVar);
        }

        @Override // m8.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, c cVar) {
            return ((AnonymousClass3) create(obj, cVar)).invokeSuspend(m.f18828a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c create(Object obj, c cVar) {
            return new AnonymousClass3(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return kotlin.coroutines.jvm.internal.a.a(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3037a = new a();

        private a() {
        }

        public static final boolean a(Context context, String name) {
            k.f(context, "context");
            k.f(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    private SharedPreferencesMigration(m8.a aVar, Set set, p pVar, q qVar, Context context, String str) {
        this.f3031a = pVar;
        this.f3032b = qVar;
        this.f3033c = context;
        this.f3034d = str;
        this.f3035e = kotlin.a.b(aVar);
        this.f3036f = set == androidx.datastore.migrations.a.a() ? null : kotlin.collections.k.n0(set);
    }

    private final void d(Context context, String str) {
        a.a(context, str);
    }

    private final SharedPreferences e() {
        return (SharedPreferences) this.f3035e.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.f
    public Object a(Object obj, c cVar) throws Throwable {
        SharedPreferencesMigration$shouldMigrate$1 sharedPreferencesMigration$shouldMigrate$1;
        SharedPreferencesMigration sharedPreferencesMigration;
        if (cVar instanceof SharedPreferencesMigration$shouldMigrate$1) {
            sharedPreferencesMigration$shouldMigrate$1 = (SharedPreferencesMigration$shouldMigrate$1) cVar;
            int i10 = sharedPreferencesMigration$shouldMigrate$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                sharedPreferencesMigration$shouldMigrate$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                sharedPreferencesMigration$shouldMigrate$1 = new SharedPreferencesMigration$shouldMigrate$1(this, cVar);
            }
        } else {
            sharedPreferencesMigration$shouldMigrate$1 = new SharedPreferencesMigration$shouldMigrate$1(this, cVar);
        }
        Object objInvoke = sharedPreferencesMigration$shouldMigrate$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = sharedPreferencesMigration$shouldMigrate$1.label;
        boolean z10 = true;
        if (i11 == 0) {
            kotlin.d.b(objInvoke);
            p pVar = this.f3031a;
            sharedPreferencesMigration$shouldMigrate$1.L$0 = this;
            sharedPreferencesMigration$shouldMigrate$1.label = 1;
            objInvoke = pVar.invoke(obj, sharedPreferencesMigration$shouldMigrate$1);
            if (objInvoke == objF) {
                return objF;
            }
            sharedPreferencesMigration = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sharedPreferencesMigration = (SharedPreferencesMigration) sharedPreferencesMigration$shouldMigrate$1.L$0;
            kotlin.d.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return kotlin.coroutines.jvm.internal.a.a(false);
        }
        Set set = sharedPreferencesMigration.f3036f;
        if (set == null) {
            Map<String, ?> all = sharedPreferencesMigration.e().getAll();
            k.e(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            SharedPreferences sharedPreferencesE = sharedPreferencesMigration.e();
            if (set == null || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesE.contains((String) it.next())) {
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
        }
        return kotlin.coroutines.jvm.internal.a.a(z10);
    }

    @Override // androidx.datastore.core.f
    public Object b(Object obj, c cVar) {
        return this.f3032b.invoke(new b(e(), this.f3036f), obj, cVar);
    }

    @Override // androidx.datastore.core.f
    public Object c(c cVar) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = e().edit();
        Set set = this.f3036f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (e().getAll().isEmpty() && (context = this.f3033c) != null && (str = this.f3034d) != null) {
            d(context, str);
        }
        Set set2 = this.f3036f;
        if (set2 != null) {
            set2.clear();
        }
        return m.f18828a;
    }

    public /* synthetic */ SharedPreferencesMigration(Context context, String str, Set set, p pVar, q qVar, int i10, kotlin.jvm.internal.f fVar) {
        this(context, str, (i10 & 4) != 0 ? androidx.datastore.migrations.a.a() : set, (i10 & 8) != 0 ? new AnonymousClass3(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(final Context context, final String sharedPreferencesName, Set keysToMigrate, p shouldRunMigration, q migrate) {
        this(new m8.a() { // from class: androidx.datastore.migrations.SharedPreferencesMigration.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences invoke() {
                SharedPreferences sharedPreferences = context.getSharedPreferences(sharedPreferencesName, 0);
                k.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
            }
        }, keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        k.f(context, "context");
        k.f(sharedPreferencesName, "sharedPreferencesName");
        k.f(keysToMigrate, "keysToMigrate");
        k.f(shouldRunMigration, "shouldRunMigration");
        k.f(migrate, "migrate");
    }
}
