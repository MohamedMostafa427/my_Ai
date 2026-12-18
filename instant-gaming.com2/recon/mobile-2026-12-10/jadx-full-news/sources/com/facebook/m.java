package com.facebook;

import android.content.Intent;
import com.facebook.internal.CallbackManagerImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface m {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Intent f8664c;

        public a(int i10, int i11, Intent intent) {
            this.f8662a = i10;
            this.f8663b = i11;
            this.f8664c = intent;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8662a == aVar.f8662a && this.f8663b == aVar.f8663b && kotlin.jvm.internal.k.a(this.f8664c, aVar.f8664c);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.f8662a) * 31) + Integer.hashCode(this.f8663b)) * 31;
            Intent intent = this.f8664c;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public String toString() {
            return "ActivityResultParameters(requestCode=" + this.f8662a + ", resultCode=" + this.f8663b + ", data=" + this.f8664c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8665a = new b();

        private b() {
        }

        public static final m a() {
            return new CallbackManagerImpl();
        }
    }

    boolean a(int i10, int i11, Intent intent);
}
