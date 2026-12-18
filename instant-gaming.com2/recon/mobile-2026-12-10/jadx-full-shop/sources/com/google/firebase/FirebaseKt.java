package com.google.firebase;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.n1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseKt {
    public static final FirebaseApp app(Firebase firebase, String name) {
        j.f(firebase, "<this>");
        j.f(name, "name");
        FirebaseApp firebaseApp = FirebaseApp.getInstance(name);
        j.e(firebaseApp, "getInstance(...)");
        return firebaseApp;
    }

    private static final /* synthetic */ <T extends Annotation> Component<h0> coroutineDispatcher() {
        j.k(4, "T");
        Component.Builder builder = Component.builder(Qualified.qualified(Annotation.class, h0.class));
        j.k(4, "T");
        Component.Builder builderAdd = builder.add(Dependency.required((Qualified<?>) Qualified.qualified(Annotation.class, Executor.class)));
        j.j();
        Component<h0> componentBuild = builderAdd.factory(new ComponentFactory() { // from class: com.google.firebase.FirebaseKt.coroutineDispatcher.1
            @Override // com.google.firebase.components.ComponentFactory
            public final h0 create(ComponentContainer componentContainer) {
                j.k(4, "T");
                Object obj = componentContainer.get(Qualified.qualified(Annotation.class, Executor.class));
                j.e(obj, "get(...)");
                return n1.b((Executor) obj);
            }
        }).build();
        j.e(componentBuild, "build(...)");
        return componentBuild;
    }

    public static final FirebaseApp getApp(Firebase firebase) {
        j.f(firebase, "<this>");
        FirebaseApp firebaseApp = FirebaseApp.getInstance();
        j.e(firebaseApp, "getInstance(...)");
        return firebaseApp;
    }

    public static final FirebaseOptions getOptions(Firebase firebase) {
        j.f(firebase, "<this>");
        FirebaseOptions options = getApp(Firebase.INSTANCE).getOptions();
        j.e(options, "getOptions(...)");
        return options;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context) {
        j.f(firebase, "<this>");
        j.f(context, "context");
        return FirebaseApp.initializeApp(context);
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions options) {
        j.f(firebase, "<this>");
        j.f(context, "context");
        j.f(options, "options");
        FirebaseApp firebaseAppInitializeApp = FirebaseApp.initializeApp(context, options);
        j.e(firebaseAppInitializeApp, "initializeApp(...)");
        return firebaseAppInitializeApp;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions options, String name) {
        j.f(firebase, "<this>");
        j.f(context, "context");
        j.f(options, "options");
        j.f(name, "name");
        FirebaseApp firebaseAppInitializeApp = FirebaseApp.initializeApp(context, options, name);
        j.e(firebaseAppInitializeApp, "initializeApp(...)");
        return firebaseAppInitializeApp;
    }
}
