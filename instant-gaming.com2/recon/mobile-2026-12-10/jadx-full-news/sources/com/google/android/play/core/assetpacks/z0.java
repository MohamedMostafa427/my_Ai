package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class z0 {
    static Bundle a(androidx.work.f fVar) {
        w0 w0Var = new w0("notification_bundle:", fVar, null);
        d(w0Var);
        return w0Var.f11146c;
    }

    static Bundle b(androidx.work.f fVar) {
        w0 w0Var = new w0("session_bundle:", fVar, null);
        e(w0Var);
        return w0Var.f11146c;
    }

    static androidx.work.f c(Bundle bundle, Bundle bundle2) {
        androidx.work.f.a aVar = new androidx.work.f.a();
        aVar.i("BUNDLE_DATA_CONVERTER_VERSION", BuildConfig.VERSION_NAME);
        e(new t0("session_bundle:", bundle, aVar, null));
        d(new t0("notification_bundle:", bundle2, aVar, null));
        return aVar.a();
    }

    private static void d(v0 v0Var) {
        v0Var.g("notification_channel_name");
        v0Var.g("notification_title");
        v0Var.g("notification_subtext");
        v0Var.d("notification_color");
        v0Var.c("notification_timeout", 600000L);
        v0Var.e("notification_intent_reconstruct_from_data");
        v0Var.g("notification_intent_component_class_name");
        v0Var.g("notification_intent_component_package_name");
        v0Var.g("notification_intent_package");
        v0Var.g("notification_intent_action");
        v0Var.g("notification_intent_data");
        v0Var.d("notification_intent_flags");
        v0Var.g("notification_intent_extra_error_dialog_document_id");
    }

    private static void e(v0 v0Var) {
        v0Var.d("session_id");
        v0Var.d("app_version_code");
        for (String str : v0Var.f("pack_names")) {
            v0Var.a(d6.b.a("pack_version", str));
            v0Var.g(d6.b.a("pack_version_tag", str));
            v0Var.d(d6.b.a("status", str));
            v0Var.a(d6.b.a("total_bytes_to_download", str));
            for (String str2 : v0Var.f(d6.b.a("slice_ids", str))) {
                v0Var.b(d6.b.b("chunk_intents", str, str2));
                v0Var.g(d6.b.b("uncompressed_hash_sha256", str, str2));
                v0Var.a(d6.b.b("uncompressed_size", str, str2));
                v0Var.d(d6.b.b("patch_format", str, str2));
                v0Var.d(d6.b.b("compression_format", str, str2));
            }
        }
    }
}
