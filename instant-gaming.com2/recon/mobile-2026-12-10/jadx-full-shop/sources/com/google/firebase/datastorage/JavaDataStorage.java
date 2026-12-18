package com.google.firebase.datastorage;

import android.content.Context;
import android.os.Process;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.g;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.SharedPreferencesMigrationKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.datastore.preferences.core.c;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Map;
import kotlin.collections.k;
import kotlin.collections.w;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.h;
import kotlinx.coroutines.l0;
import m8.p;
import s8.f;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaDataStorage {
    static final /* synthetic */ f[] $$delegatedProperties = {l.f(new PropertyReference2Impl(JavaDataStorage.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    private final Context context;
    private final g dataStore;
    private final o8.a dataStore$delegate;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$contains$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @d(c = "com.google.firebase.datastorage.JavaDataStorage$contains$1", f = "JavaDataStorage.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMajor}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ c.a $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(c.a aVar, e8.c cVar) {
            super(2, cVar);
            this.$key = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return JavaDataStorage.this.new AnonymousClass1(this.$key, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.d.b(obj);
                kotlinx.coroutines.flow.b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = kotlinx.coroutines.flow.d.o(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            c cVar = (c) obj;
            return kotlin.coroutines.jvm.internal.a.a(cVar != null ? cVar.b(this.$key) : false);
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((AnonymousClass1) create(l0Var, cVar)).invokeSuspend(m.f18844a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @d(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", l = {220}, m = "invokeSuspend")
    static final class C02821 extends SuspendLambda implements p {
        final /* synthetic */ m8.l $transform;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        @d(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        static final class C01431 extends SuspendLambda implements p {
            final /* synthetic */ m8.l $transform;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01431(m8.l lVar, e8.c cVar) {
                super(2, cVar);
                this.$transform = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final e8.c create(Object obj, e8.c cVar) {
                C01431 c01431 = new C01431(this.$transform, cVar);
                c01431.L$0 = obj;
                return c01431;
            }

            @Override // m8.p
            public final Object invoke(MutablePreferences mutablePreferences, e8.c cVar) {
                return ((C01431) create(mutablePreferences, cVar)).invokeSuspend(m.f18844a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                this.$transform.invoke((MutablePreferences) this.L$0);
                return m.f18844a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02821(m8.l lVar, e8.c cVar) {
            super(2, cVar);
            this.$transform = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return JavaDataStorage.this.new C02821(this.$transform, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    kotlin.d.b(obj);
                    if (j.a(JavaDataStorage.this.editLock.get(), kotlin.coroutines.jvm.internal.a.a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    JavaDataStorage.this.editLock.set(kotlin.coroutines.jvm.internal.a.a(true));
                    g gVar = JavaDataStorage.this.dataStore;
                    C01431 c01431 = new C01431(this.$transform, null);
                    this.label = 1;
                    obj = PreferencesKt.a(gVar, c01431, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.d.b(obj);
                }
                c cVar = (c) obj;
                JavaDataStorage.this.editLock.set(kotlin.coroutines.jvm.internal.a.a(false));
                return cVar;
            } catch (Throwable th) {
                JavaDataStorage.this.editLock.set(kotlin.coroutines.jvm.internal.a.a(false));
                throw th;
            }
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((C02821) create(l0Var, cVar)).invokeSuspend(m.f18844a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getAllSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @d(c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", f = "JavaDataStorage.kt", l = {170}, m = "invokeSuspend")
    static final class C02831 extends SuspendLambda implements p {
        int label;

        C02831(e8.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return JavaDataStorage.this.new C02831(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Map mapA;
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.d.b(obj);
                kotlinx.coroutines.flow.b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = kotlinx.coroutines.flow.d.o(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            c cVar = (c) obj;
            return (cVar == null || (mapA = cVar.a()) == null) ? w.h() : mapA;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((C02831) create(l0Var, cVar)).invokeSuspend(m.f18844a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @d(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", l = {R.styleable.AppCompatTheme_textAppearanceListItemSecondary}, m = "invokeSuspend")
    static final class C02841 extends SuspendLambda implements p {
        final /* synthetic */ T $defaultValue;
        final /* synthetic */ c.a $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02841(c.a aVar, T t10, e8.c cVar) {
            super(2, cVar);
            this.$key = aVar;
            this.$defaultValue = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return JavaDataStorage.this.new C02841(this.$key, this.$defaultValue, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC;
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.d.b(obj);
                kotlinx.coroutines.flow.b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = kotlinx.coroutines.flow.d.o(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            c cVar = (c) obj;
            return (cVar == null || (objC = cVar.c(this.$key)) == null) ? this.$defaultValue : objC;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((C02841) create(l0Var, cVar)).invokeSuspend(m.f18844a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @d(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", l = {145}, m = "invokeSuspend")
    static final class C02851 extends SuspendLambda implements p {
        final /* synthetic */ c.a $key;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        @d(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        static final class C01441 extends SuspendLambda implements p {
            final /* synthetic */ c.a $key;
            final /* synthetic */ T $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01441(c.a aVar, T t10, e8.c cVar) {
                super(2, cVar);
                this.$key = aVar;
                this.$value = t10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final e8.c create(Object obj, e8.c cVar) {
                C01441 c01441 = new C01441(this.$key, this.$value, cVar);
                c01441.L$0 = obj;
                return c01441;
            }

            @Override // m8.p
            public final Object invoke(MutablePreferences mutablePreferences, e8.c cVar) {
                return ((C01441) create(mutablePreferences, cVar)).invokeSuspend(m.f18844a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                ((MutablePreferences) this.L$0).j(this.$key, this.$value);
                return m.f18844a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02851(c.a aVar, T t10, e8.c cVar) {
            super(2, cVar);
            this.$key = aVar;
            this.$value = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return JavaDataStorage.this.new C02851(this.$key, this.$value, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                return obj;
            }
            kotlin.d.b(obj);
            g gVar = JavaDataStorage.this.dataStore;
            C01441 c01441 = new C01441(this.$key, this.$value, null);
            this.label = 1;
            Object objA = PreferencesKt.a(gVar, c01441, this);
            return objA == objF ? objF : objA;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((C02851) create(l0Var, cVar)).invokeSuspend(m.f18844a);
        }
    }

    public JavaDataStorage(Context context, String name) {
        j.f(context, "context");
        j.f(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        this.dataStore$delegate = PreferenceDataStoreDelegateKt.b(name, new d1.b(new m8.l() { // from class: com.google.firebase.datastorage.a
            @Override // m8.l
            public final Object invoke(Object obj) {
                return JavaDataStorage.dataStore_delegate$lambda$0(this.f11984a, (CorruptionException) obj);
            }
        }), new m8.l() { // from class: com.google.firebase.datastorage.b
            @Override // m8.l
            public final Object invoke(Object obj) {
                return JavaDataStorage.dataStore_delegate$lambda$1(this.f11985a, (Context) obj);
            }
        }, null, 8, null);
        this.dataStore = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, CorruptionException ex) {
        j.f(ex, "ex");
        l.b(JavaDataStorage.class).b();
        String str = javaDataStorage.name;
        Process.myPid();
        return androidx.datastore.preferences.core.d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context it) {
        j.f(it, "it");
        return k.e(SharedPreferencesMigrationKt.b(it, javaDataStorage.name, null, 4, null));
    }

    private final g getDataStore(Context context) {
        return (g) this.dataStore$delegate.a(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(c.a key) {
        j.f(key, "key");
        return ((Boolean) h.b(null, new AnonymousClass1(key, null), 1, null)).booleanValue();
    }

    public final c editSync(m8.l transform) {
        j.f(transform, "transform");
        return (c) h.b(null, new C02821(transform, null), 1, null);
    }

    public final Map<c.a, Object> getAllSync() {
        return (Map) h.b(null, new C02831(null), 1, null);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(c.a key, T t10) {
        j.f(key, "key");
        return (T) h.b(null, new C02841(key, t10, null), 1, null);
    }

    public final <T> c putSync(c.a key, T t10) {
        j.f(key, "key");
        return (c) h.b(null, new C02851(key, t10, null), 1, null);
    }
}
