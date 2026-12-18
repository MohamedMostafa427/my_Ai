package com.facebook.appevents.iap;

import android.content.Context;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class InAppPurchaseUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InAppPurchaseUtils f7617a = new InAppPurchaseUtils();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum BillingClientVersion {
        NONE(DevicePublicKeyStringDef.NONE),
        V1("Android-GPBL-V1"),
        V2_V4("Android-GPBL-V2-V4"),
        V5_V7("Android-GPBL-V5-V7"),
        V8_PLUS("Android-GPBL-V8-Plus");

        private final String type;

        BillingClientVersion(String str) {
            this.type = str;
        }

        public final String b() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum IAPProductType {
        INAPP("inapp"),
        SUBS("subs");

        private final String type;

        IAPProductType(String str) {
            this.type = str;
        }

        public final String b() {
            return this.type;
        }
    }

    private InAppPurchaseUtils() {
    }

    public static final Class a(String className) {
        if (m4.a.c(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseUtils.class);
            return null;
        }
    }

    public static final Class b(Context context, String className) {
        if (m4.a.c(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(className, "className");
            try {
                return context.getClassLoader().loadClass(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseUtils.class);
            return null;
        }
    }

    public static final Method c(Class clazz, String methodName, Class... args) {
        if (m4.a.c(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(clazz, "clazz");
            kotlin.jvm.internal.k.f(methodName, "methodName");
            kotlin.jvm.internal.k.f(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseUtils.class);
            return null;
        }
    }

    public static final Method d(Class clazz, String methodName, Class... args) {
        if (m4.a.c(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(clazz, "clazz");
            kotlin.jvm.internal.k.f(methodName, "methodName");
            kotlin.jvm.internal.k.f(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseUtils.class);
            return null;
        }
    }

    public static final Object e(Class clazz, Method method, Object obj, Object... args) {
        if (m4.a.c(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(clazz, "clazz");
            kotlin.jvm.internal.k.f(method, "method");
            kotlin.jvm.internal.k.f(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, InAppPurchaseUtils.class);
            return null;
        }
    }
}
