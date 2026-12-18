package com.facebook;

import android.content.Intent;
import com.facebook.internal.CallbackManagerImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface m {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Intent f8678c;

        public a(int i10, int i11, Intent intent) {
            this.f8676a = i10;
            this.f8677b = i11;
            this.f8678c = intent;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8676a == aVar.f8676a && this.f8677b == aVar.f8677b && kotlin.jvm.internal.j.a(this.f8678c, aVar.f8678c);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.f8676a) * 31) + Integer.hashCode(this.f8677b)) * 31;
            Intent intent = this.f8678c;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public String toString() {
            return "ActivityResultParameters(requestCode=" + this.f8676a + ", resultCode=" + this.f8677b + ", data=" + this.f8678c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8679a = new b();

        private b() {
        }

        public static final m a() {
            return new CallbackManagerImpl();
        }
    }

    boolean a(int i10, int i11, Intent intent);
}
