package com.google.firebase.sessions.dagger.internal;

import y7.a;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class Providers {
    private Providers() {
    }

    public static <T> Provider<T> asDaggerProvider(final a aVar) {
        Preconditions.checkNotNull(aVar);
        return aVar instanceof Provider ? (Provider) aVar : new Provider<T>() { // from class: com.google.firebase.sessions.dagger.internal.Providers.1
            @Override // com.google.firebase.sessions.dagger.internal.Provider, y7.a
            public T get() {
                return (T) aVar.get();
            }
        };
    }
}
