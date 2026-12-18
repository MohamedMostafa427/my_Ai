package com.instantgaming.android.Activities.Widget;

import Model.NewsWidget.LatestNewsAPI;
import Model.NewsWidget.NewsItem;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.instantgaming.android.news.R;
import e8.c;
import java.util.List;
import kotlin.collections.k;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.h;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.g;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.y0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
@d(c = "com.instantgaming.android.Activities.Widget.NewsAppWidget$onUpdate$1$1", f = "NewsAppWidget.kt", l = {44}, m = "invokeSuspend")
final class NewsAppWidget$onUpdate$1$1 extends SuspendLambda implements p {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ int[] $appWidgetIds;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ NewsAppWidget this$0;

    /* JADX INFO: renamed from: com.instantgaming.android.Activities.Widget.NewsAppWidget$onUpdate$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @d(c = "com.instantgaming.android.Activities.Widget.NewsAppWidget$onUpdate$1$1$1", f = "NewsAppWidget.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ int[] $appWidgetIds;
        final /* synthetic */ AppWidgetManager $appWidgetManager;
        final /* synthetic */ Context $context;
        final /* synthetic */ List<NewsItem> $filteredNewsItems;
        int label;
        final /* synthetic */ NewsAppWidget this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, NewsAppWidget newsAppWidget, List<NewsItem> list, int i10, AppWidgetManager appWidgetManager, int[] iArr, c cVar) {
            super(2, cVar);
            this.$context = context;
            this.this$0 = newsAppWidget;
            this.$filteredNewsItems = list;
            this.$appWidgetId = i10;
            this.$appWidgetManager = appWidgetManager;
            this.$appWidgetIds = iArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c create(Object obj, c cVar) {
            return new AnonymousClass1(this.$context, this.this$0, this.$filteredNewsItems, this.$appWidgetId, this.$appWidgetManager, this.$appWidgetIds, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            RemoteViews remoteViews = new RemoteViews(this.$context.getPackageName(), R.layout.list_news_widget);
            this.this$0.setRemoteAdapter(this.$context, remoteViews, this.$filteredNewsItems, this.$appWidgetId, this.$appWidgetManager);
            this.$appWidgetManager.updateAppWidget(this.$appWidgetId, remoteViews);
            this.$appWidgetManager.notifyAppWidgetViewDataChanged(this.$appWidgetIds, R.layout.list_news_widget);
            return m.f18828a;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, c cVar) {
            return ((AnonymousClass1) create(l0Var, cVar)).invokeSuspend(m.f18828a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewsAppWidget$onUpdate$1$1(Context context, AppWidgetManager appWidgetManager, int i10, NewsAppWidget newsAppWidget, int[] iArr, c cVar) {
        super(2, cVar);
        this.$context = context;
        this.$appWidgetManager = appWidgetManager;
        this.$appWidgetId = i10;
        this.this$0 = newsAppWidget;
        this.$appWidgetIds = iArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(Object obj, c cVar) {
        return new NewsAppWidget$onUpdate$1$1(this.$context, this.$appWidgetManager, this.$appWidgetId, this.this$0, this.$appWidgetIds, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = a.f();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                LatestNewsAPI latestNewsAPI = new LatestNewsAPI(this.$context);
                List<NewsItem> listFetchNewsItems = latestNewsAPI.fetchNewsItems();
                int i11 = this.$appWidgetManager.getAppWidgetOptions(this.$appWidgetId).getInt("appWidgetMaxHeight");
                int maxNewsItemCountForWidgetSize = NewsItem.CREATOR.getMaxNewsItemCountForWidgetSize(i11);
                List listH0 = k.h0(listFetchNewsItems, maxNewsItemCountForWidgetSize);
                c2 c2VarC = y0.c();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.this$0, listH0, this.$appWidgetId, this.$appWidgetManager, this.$appWidgetIds, null);
                this.L$0 = h.a(latestNewsAPI);
                this.L$1 = h.a(listFetchNewsItems);
                this.L$2 = h.a(listH0);
                this.I$0 = i11;
                this.I$1 = maxNewsItemCountForWidgetSize;
                this.label = 1;
                if (g.g(c2VarC, anonymousClass1, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
        } catch (Exception unused) {
        }
        return m.f18828a;
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, c cVar) {
        return ((NewsAppWidget$onUpdate$1$1) create(l0Var, cVar)).invokeSuspend(m.f18828a);
    }
}
