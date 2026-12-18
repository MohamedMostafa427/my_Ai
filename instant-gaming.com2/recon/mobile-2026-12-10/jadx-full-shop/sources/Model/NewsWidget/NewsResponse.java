package Model.NewsWidget;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class NewsResponse {
    private final NewsContent content;

    public NewsResponse(NewsContent newsContent) {
        this.content = newsContent;
    }

    public static /* synthetic */ NewsResponse copy$default(NewsResponse newsResponse, NewsContent newsContent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            newsContent = newsResponse.content;
        }
        return newsResponse.copy(newsContent);
    }

    public final NewsContent component1() {
        return this.content;
    }

    public final NewsResponse copy(NewsContent newsContent) {
        return new NewsResponse(newsContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NewsResponse) && j.a(this.content, ((NewsResponse) obj).content);
    }

    public final NewsContent getContent() {
        return this.content;
    }

    public int hashCode() {
        NewsContent newsContent = this.content;
        if (newsContent == null) {
            return 0;
        }
        return newsContent.hashCode();
    }

    public String toString() {
        return "NewsResponse(content=" + this.content + ')';
    }
}
