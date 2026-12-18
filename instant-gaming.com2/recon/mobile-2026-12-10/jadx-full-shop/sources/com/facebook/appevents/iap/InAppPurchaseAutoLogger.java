package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseAutoLogger;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.FeatureManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Ref$ObjectRef;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class InAppPurchaseAutoLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InAppPurchaseAutoLogger f7618a = new InAppPurchaseAutoLogger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f7619b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f7620c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f7621d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicLong f7622e = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicLong f7623f = new AtomicLong(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ScheduledExecutorService f7624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile ScheduledFuture f7625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f7626i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h.c f7628b;

        public final synchronized List a(long j10) {
            if (!this.f7627a && InAppPurchaseAutoLogger.j().compareAndSet(j10, -1L)) {
                this.f7627a = true;
                return kotlin.collections.k.p(this.f7628b);
            }
            return null;
        }

        public final synchronized boolean b(long j10, h.c result) {
            kotlin.jvm.internal.j.f(result, "result");
            if (!this.f7627a && InAppPurchaseAutoLogger.j().get() == j10) {
                this.f7628b = result;
                return true;
            }
            return false;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        kotlin.jvm.internal.j.e(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        f7624g = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        f7626i = InAppPurchaseAutoLogger.class.getCanonicalName();
    }

    private InAppPurchaseAutoLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(Context context, long j10, a queryState, h.c inAppQueryResult, h.c subsQueryResult) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(context, "$context");
            kotlin.jvm.internal.j.f(queryState, "$queryState");
            kotlin.jvm.internal.j.f(inAppQueryResult, "$inAppQueryResult");
            kotlin.jvm.internal.j.f(subsQueryResult, "subsQueryResult");
            l(f7618a, context, j10, queryState, kotlin.collections.k.o(inAppQueryResult, subsQueryResult), false, 16, null);
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    public static final /* synthetic */ AtomicLong j() {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return null;
        }
        try {
            return f7623f;
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
            return null;
        }
    }

    private final void k(Context context, long j10, a aVar, List list, boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            List listA = aVar.a(j10);
            if (listA == null) {
                return;
            }
            ScheduledFuture scheduledFuture = f7625h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            f7625h = null;
            try {
                if (!list.isEmpty()) {
                    listA = list;
                }
                h.a aVar2 = h.E;
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    aVar2.i((h.c) it.next());
                }
                if (!list.isEmpty()) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((h.c) it2.next()).d());
                    }
                    InAppPurchaseUtils.BillingClientVersion billingClientVersion = InAppPurchaseUtils.BillingClientVersion.V8_PLUS;
                    String packageName = context.getPackageName();
                    kotlin.jvm.internal.j.e(packageName, "context.packageName");
                    m(billingClientVersion, packageName, true, true);
                    break;
                }
            } finally {
                f7623f.set(0L);
                f7620c.set(false);
                if (f7621d.getAndSet(false)) {
                    q(context, InAppPurchaseUtils.BillingClientVersion.V8_PLUS);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    static /* synthetic */ void l(InAppPurchaseAutoLogger inAppPurchaseAutoLogger, Context context, long j10, a aVar, List list, boolean z10, int i10, Object obj) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        if ((i10 & 8) != 0) {
            try {
                list = kotlin.collections.k.l();
            } catch (Throwable th) {
                m4.a.b(th, InAppPurchaseAutoLogger.class);
                return;
            }
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        inAppPurchaseAutoLogger.k(context, j10, aVar, list, z10);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0018  */
    /* JADX WARN: Code duplicated, block: B:16:0x001c A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0023 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004f A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0085 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0089 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3 A[Catch: all -> 0x0014, LOOP:0: B:26:0x00ad->B:28:0x00b3, LOOP_END, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd A[Catch: all -> 0x0014, LOOP:1: B:30:0x00c7->B:32:0x00cd, LOOP_END, TryCatch #0 {all -> 0x0014, blocks: (B:8:0x000b, B:16:0x001c, B:17:0x001f, B:19:0x0023, B:35:0x00db, B:20:0x004f, B:22:0x0055, B:23:0x0085, B:25:0x0089, B:26:0x00ad, B:28:0x00b3, B:29:0x00bd, B:30:0x00c7, B:32:0x00cd), top: B:45:0x000b, outer: #1 }] */
    private final synchronized void m(InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        Map mapC;
        Iterator it;
        Map mapG;
        Iterator it2;
        if (m4.a.c(this)) {
            return;
        }
        if (!z11) {
            z12 = false;
            z13 = z12;
            if (z13) {
                i.i();
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                f.b bVar = f.f7662q;
                i.e(bVar.c(), bVar.e(), false, str, billingClientVersion, z13);
                i.e(bVar.f(), bVar.e(), true, str, billingClientVersion, z13);
                bVar.c().clear();
                bVar.f().clear();
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                g.a aVar = g.N;
                i.e(aVar.c(), aVar.e(), false, str, billingClientVersion, z13);
                i.e(aVar.g(), aVar.e(), true, str, billingClientVersion, z13);
                aVar.c().clear();
                aVar.g().clear();
                aVar.f().clear();
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                h.a aVar2 = h.E;
                Set setE = i.e(aVar2.c(), aVar2.e(), false, str, billingClientVersion, z13);
                Set setE2 = i.e(aVar2.g(), aVar2.e(), true, str, billingClientVersion, z13);
                mapC = aVar2.c();
                it = setE.iterator();
                while (it.hasNext()) {
                    mapC.remove((String) it.next());
                }
                mapG = h.E.g();
                it2 = setE2.iterator();
                while (it2.hasNext()) {
                    mapG.remove((String) it2.next());
                }
            }
            if (z13) {
                i.j();
            }
            return;
        }
        try {
            if (i.f()) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12;
            if (z13) {
                i.i();
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                f.b bVar2 = f.f7662q;
                i.e(bVar2.c(), bVar2.e(), false, str, billingClientVersion, z13);
                i.e(bVar2.f(), bVar2.e(), true, str, billingClientVersion, z13);
                bVar2.c().clear();
                bVar2.f().clear();
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                g.a aVar3 = g.N;
                i.e(aVar3.c(), aVar3.e(), false, str, billingClientVersion, z13);
                i.e(aVar3.g(), aVar3.e(), true, str, billingClientVersion, z13);
                aVar3.c().clear();
                aVar3.g().clear();
                aVar3.f().clear();
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                h.a aVar4 = h.E;
                Set setE3 = i.e(aVar4.c(), aVar4.e(), false, str, billingClientVersion, z13);
                Set setE4 = i.e(aVar4.g(), aVar4.e(), true, str, billingClientVersion, z13);
                mapC = aVar4.c();
                it = setE3.iterator();
                while (it.hasNext()) {
                    mapC.remove((String) it.next());
                }
                mapG = h.E.g();
                it2 = setE4.iterator();
                while (it2.hasNext()) {
                    mapG.remove((String) it2.next());
                }
            }
            if (z13 && z10) {
                i.j();
            }
            return;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return;
        }
        throw th;
    }

    static /* synthetic */ void n(InAppPurchaseAutoLogger inAppPurchaseAutoLogger, InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        try {
            inAppPurchaseAutoLogger.m(billingClientVersion, str, z10, z11);
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    private final void o(e eVar, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (eVar instanceof g) {
                ((g) eVar).G(iAPProductType, runnable);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void p() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            h.E.j(new p() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$registerV8PurchasesUpdatedHandler$1
                public final void a(int i10, List purchases) {
                    kotlin.jvm.internal.j.f(purchases, "purchases");
                    if (i10 != 0 || purchases.isEmpty()) {
                        return;
                    }
                    j.h();
                }

                @Override // m8.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a(((Number) obj).intValue(), (List) obj2);
                    return m.f18844a;
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, com.facebook.appevents.iap.f] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.facebook.appevents.iap.h] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, com.facebook.appevents.iap.g] */
    public static final synchronized void q(final Context context, final InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(billingClientVersion, "billingClientVersion");
            AtomicBoolean atomicBoolean = f7619b;
            if (atomicBoolean.get()) {
                return;
            }
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            InAppPurchaseUtils.BillingClientVersion billingClientVersion2 = InAppPurchaseUtils.BillingClientVersion.V2_V4;
            if (billingClientVersion == billingClientVersion2) {
                ref$ObjectRef.element = f.f7662q.d(context);
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                ref$ObjectRef.element = g.N.d(context);
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                ref$ObjectRef.element = h.E.d(context);
            }
            boolean z10 = true;
            if (ref$ObjectRef.element == 0) {
                atomicBoolean.set(true);
                return;
            }
            if (!FeatureManager.g(FeatureManager.Feature.AndroidIAPSubscriptionAutoLogging) || (ProtectedModeManager.d() && billingClientVersion != billingClientVersion2)) {
                z10 = false;
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                InAppPurchaseAutoLogger inAppPurchaseAutoLogger = f7618a;
                T t10 = ref$ObjectRef.element;
                kotlin.jvm.internal.j.d(t10, "null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus");
                inAppPurchaseAutoLogger.x(context, (h) t10, z10);
            } else if (z10) {
                f7618a.o((e) ref$ObjectRef.element, InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: y3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppPurchaseAutoLogger.r(ref$ObjectRef, billingClientVersion, context);
                    }
                });
            } else {
                f7618a.o((e) ref$ObjectRef.element, InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: y3.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppPurchaseAutoLogger.v(ref$ObjectRef, billingClientVersion, context);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(final Ref$ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientWrapper, "$billingClientWrapper");
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            ((e) billingClientWrapper.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: y3.f
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.s(billingClientWrapper, billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(final Ref$ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientWrapper, "$billingClientWrapper");
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            f7618a.o((e) billingClientWrapper.element, InAppPurchaseUtils.IAPProductType.SUBS, new Runnable() { // from class: y3.h
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.t(billingClientWrapper, billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(Ref$ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientWrapper, "$billingClientWrapper");
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            ((e) billingClientWrapper.element).a(InAppPurchaseUtils.IAPProductType.SUBS, new Runnable() { // from class: y3.i
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.u(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = f7618a;
            String packageName = context.getPackageName();
            kotlin.jvm.internal.j.e(packageName, "context.packageName");
            n(inAppPurchaseAutoLogger, billingClientVersion, packageName, false, false, 12, null);
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(Ref$ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientWrapper, "$billingClientWrapper");
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            ((e) billingClientWrapper.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: y3.g
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.w(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(billingClientVersion, "$billingClientVersion");
            kotlin.jvm.internal.j.f(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = f7618a;
            String packageName = context.getPackageName();
            kotlin.jvm.internal.j.e(packageName, "context.packageName");
            n(inAppPurchaseAutoLogger, billingClientVersion, packageName, false, false, 12, null);
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    private final void x(final Context context, final h hVar, final boolean z10) {
        Throwable th;
        Context context2;
        if (m4.a.c(this)) {
            return;
        }
        try {
            p();
            try {
                if (!f7620c.compareAndSet(false, true)) {
                    f7621d.set(true);
                    return;
                }
                final long jIncrementAndGet = f7622e.incrementAndGet();
                f7623f.set(jIncrementAndGet);
                final a aVar = new a();
                try {
                    f7625h = f7624g.schedule(new Runnable() { // from class: com.facebook.appevents.iap.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            InAppPurchaseAutoLogger.y(context, jIncrementAndGet, aVar);
                        }
                    }, 30000L, TimeUnit.MILLISECONDS);
                    InAppPurchaseUtils.IAPProductType iAPProductType = InAppPurchaseUtils.IAPProductType.INAPP;
                    try {
                        h.d dVar = new h.d() { // from class: com.facebook.appevents.iap.c
                            @Override // com.facebook.appevents.iap.h.d
                            public final void a(h.c cVar) {
                                InAppPurchaseAutoLogger.z(aVar, jIncrementAndGet, z10, hVar, context, cVar);
                            }
                        };
                        context2 = context;
                        try {
                            hVar.P(iAPProductType, dVar);
                            return;
                        } catch (Exception unused) {
                            try {
                                l(this, context2, jIncrementAndGet, aVar, null, false, 24, null);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Exception unused2) {
                        context2 = context;
                    }
                } catch (Exception unused3) {
                    context2 = context;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        m4.a.b(th, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(Context context, long j10, a queryState) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(context, "$context");
            kotlin.jvm.internal.j.f(queryState, "$queryState");
            l(f7618a, context, j10, queryState, null, true, 8, null);
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(final a queryState, final long j10, boolean z10, h billingClientWrapper, final Context context, final h.c inAppQueryResult) {
        if (m4.a.c(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(queryState, "$queryState");
            kotlin.jvm.internal.j.f(billingClientWrapper, "$billingClientWrapper");
            kotlin.jvm.internal.j.f(context, "$context");
            kotlin.jvm.internal.j.f(inAppQueryResult, "inAppQueryResult");
            if (queryState.b(j10, inAppQueryResult)) {
                if (!z10) {
                    l(f7618a, context, j10, queryState, kotlin.collections.k.e(inAppQueryResult), false, 16, null);
                    return;
                }
                try {
                    billingClientWrapper.P(InAppPurchaseUtils.IAPProductType.SUBS, new h.d() { // from class: com.facebook.appevents.iap.d
                        @Override // com.facebook.appevents.iap.h.d
                        public final void a(h.c cVar) {
                            InAppPurchaseAutoLogger.A(context, j10, queryState, inAppQueryResult, cVar);
                        }
                    });
                } catch (Exception unused) {
                    l(f7618a, context, j10, queryState, null, false, 24, null);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseAutoLogger.class);
        }
    }
}
