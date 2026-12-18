package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f8063h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f8064i = b.class.getCanonicalName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f8065j = 10000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile b f8066k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f8072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8073g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final b a(b bVar) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            bVar.f8068b = jCurrentTimeMillis;
            if (bVar.p()) {
                bVar.f8069c = jCurrentTimeMillis;
            } else if (h()) {
                b(bVar, jCurrentTimeMillis);
            }
            b.f8066k = bVar;
            return bVar;
        }

        private final void b(b bVar, long j10) {
            b bVar2 = b.f8066k;
            if (bVar2 != null && bVar2.p()) {
                long j11 = j10 - bVar2.f8069c;
                if (0 > j11 || j11 >= 7200000) {
                    return;
                }
                bVar.f8067a = bVar2.f8067a;
                bVar.f8073g = bVar2.q();
                bVar.f8069c = bVar2.f8069c;
                bVar.f8070d = true;
            }
        }

        private final b c(Context context) {
            b bVarD = d(context);
            if (bVarD != null) {
                return bVarD;
            }
            b bVarE = e(context);
            return bVarE == null ? new b() : bVarE;
        }

        private final b d(Context context) {
            Method methodM;
            Object objV;
            try {
                if ((!h() && !j(context)) || (methodM = y0.M("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objV = y0.V(null, methodM, context)) == null) {
                    return null;
                }
                Method methodL = y0.L(objV.getClass(), "getId", new Class[0]);
                Method methodL2 = y0.L(objV.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodL != null && methodL2 != null) {
                    b bVar = new b();
                    bVar.f8067a = (String) y0.V(objV, methodL, new Object[0]);
                    Boolean bool = (Boolean) y0.V(objV, methodL2, new Object[0]);
                    bVar.f8073g = bool != null ? bool.booleanValue() : false;
                    return bVar;
                }
                return null;
            } catch (Exception e10) {
                y0.k0("android_id", e10);
                return null;
            } catch (LinkageError e11) {
                y0.m0("android_id", "Advertising ID client failed to load", e11);
                return null;
            }
        }

        private final b e(Context context) {
            if (!j(context)) {
                return null;
            }
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, cVar, 1)) {
                        C0115b c0115b = new C0115b(cVar.a());
                        b bVar = new b();
                        bVar.f8067a = c0115b.q0();
                        bVar.f8073g = c0115b.r0();
                        return bVar;
                    }
                } catch (Exception e10) {
                    y0.k0("android_id", e10);
                } finally {
                    context.unbindService(cVar);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        private final String g(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(context.getPackageName());
            }
            return null;
        }

        private final boolean h() {
            return FeatureManager.g(FeatureManager.Feature.AndroidAdvertisingIDReliability);
        }

        private final boolean i(b bVar) {
            long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f8068b;
            return 0 <= jCurrentTimeMillis && jCurrentTimeMillis < ((bVar.f8067a == null || bVar.f8070d) ? 300000L : 3600000L);
        }

        private final boolean j(Context context) {
            Method methodM = y0.M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodM == null) {
                return false;
            }
            Object objV = y0.V(null, methodM, context);
            return (objV instanceof Integer) && kotlin.jvm.internal.j.a(objV, 0);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0089 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:31:0x008b A[Catch: all -> 0x0050, Exception -> 0x0054, TryCatch #5 {Exception -> 0x0054, all -> 0x0050, blocks: (B:14:0x0039, B:17:0x003f, B:24:0x0059, B:26:0x0074, B:28:0x0081, B:35:0x00a0, B:37:0x00a6, B:39:0x00ab, B:41:0x00b0, B:31:0x008b, B:33:0x0098), top: B:74:0x0039 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0098 A[Catch: all -> 0x0050, Exception -> 0x0054, TryCatch #5 {Exception -> 0x0054, all -> 0x0050, blocks: (B:14:0x0039, B:17:0x003f, B:24:0x0059, B:26:0x0074, B:28:0x0081, B:35:0x00a0, B:37:0x00a6, B:39:0x00ab, B:41:0x00b0, B:31:0x008b, B:33:0x0098), top: B:74:0x0039 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0131  */
        /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
        public final b f(Context context) throws Throwable {
            Exception exc;
            Cursor cursor;
            Throwable th;
            Uri uri;
            String str;
            Uri uri2;
            b bVar;
            kotlin.jvm.internal.j.f(context, "context");
            Cursor cursor2 = null;
            if (kotlin.jvm.internal.j.a(Looper.myLooper(), Looper.getMainLooper())) {
                y0.l0(b.f8064i, "getAttributionIdentifiers cannot be called on the main thread.");
                return null;
            }
            boolean zH = h();
            if (zH && (bVar = b.f8066k) != null && i(bVar)) {
                return bVar;
            }
            b bVarC = c(context);
            try {
                b bVar2 = b.f8066k;
                if (!zH && bVar2 != null && System.currentTimeMillis() - bVar2.f8068b < 3600000) {
                    return bVar2;
                }
                String[] strArr = {"aid", "androidid", "limit_tracking"};
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    String str2 = providerInfoResolveContentProvider.packageName;
                    kotlin.jvm.internal.j.e(str2, "contentProviderInfo.packageName");
                    if (m.a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            str = providerInfoResolveContentProvider2.packageName;
                            kotlin.jvm.internal.j.e(str, "wakizashiProviderInfo.packageName");
                            if (m.a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            }
                        }
                        uri = null;
                    }
                    uri = uri2;
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        str = providerInfoResolveContentProvider2.packageName;
                        kotlin.jvm.internal.j.e(str, "wakizashiProviderInfo.packageName");
                        if (m.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        }
                    }
                    uri = null;
                }
                String strG = g(context);
                if (strG != null) {
                    bVarC.f8072f = strG;
                }
                if (uri == null) {
                    return a(bVarC);
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("aid");
                            int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                            int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                            bVarC.f8071e = cursorQuery.getString(columnIndex);
                            if (columnIndex2 > 0 && columnIndex3 > 0 && bVarC.m() == null) {
                                bVarC.f8067a = cursorQuery.getString(columnIndex2);
                                bVarC.f8073g = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                            }
                            cursorQuery.close();
                            return a(bVarC);
                        }
                    } catch (Exception e10) {
                        cursor = cursorQuery;
                        exc = e10;
                        try {
                            y0.l0(b.f8064i, "Caught unexpected exception in getAttributionId(): " + exc);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th;
                            }
                            cursor2.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursorQuery;
                        th = th;
                        if (cursor2 != null) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                }
                b bVarA = a(bVarC);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return bVarA;
            } catch (Exception e11) {
                exc = e11;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
            }
        }

        public final boolean k(Context context) throws Throwable {
            kotlin.jvm.internal.j.f(context, "context");
            b bVarF = f(context);
            return bVarF != null && bVarF.q();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0115b implements IInterface {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f8074i = new a(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final IBinder f8075h;

        /* JADX INFO: renamed from: com.facebook.internal.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public C0115b(IBinder binder) {
            kotlin.jvm.internal.j.f(binder, "binder");
            this.f8075h = binder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f8075h;
        }

        public final String q0() {
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.j.e(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            kotlin.jvm.internal.j.e(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f8075h.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean r0() {
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.j.e(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            kotlin.jvm.internal.j.e(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f8075h.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public final String m() {
        if (com.facebook.z.L() && com.facebook.z.l()) {
            return this.f8067a;
        }
        return null;
    }

    public final String n() {
        return this.f8072f;
    }

    public final String o() {
        return this.f8071e;
    }

    public final boolean p() {
        return this.f8067a != null;
    }

    public final boolean q() {
        return this.f8073g;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f8076a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue f8077b = new LinkedBlockingDeque();

        public final IBinder a() throws TimeoutException {
            if (!this.f8076a.compareAndSet(false, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            IBinder iBinder = (IBinder) this.f8077b.poll(b.f8065j, TimeUnit.MILLISECONDS);
            if (iBinder != null) {
                return iBinder;
            }
            throw new TimeoutException("Timed out waiting for the advertising ID service");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.f8077b.put(iBinder);
                } catch (InterruptedException e10) {
                    y0.m0(b.f8064i, "Service connection interrupted", e10);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
