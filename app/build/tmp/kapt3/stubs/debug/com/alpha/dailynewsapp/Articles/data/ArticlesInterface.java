package com.alpha.dailynewsapp.Articles.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bH\u00a7@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b\u00c0\u0006\u0003"}, d2 = {"Lcom/alpha/dailynewsapp/Articles/data/ArticlesInterface;", "", "getArticles", "Lcom/alpha/dailynewsapp/Articles/domain/model/ArticleResponse;", "limit", "", "offset", "search", "", "newsSites", "(IILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ArticlesInterface {
    
    @retrofit2.http.GET(value = "articles")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getArticles(@retrofit2.http.Query(value = "limit")
    int limit, @retrofit2.http.Query(value = "offset")
    int offset, @retrofit2.http.Query(value = "search")
    @org.jetbrains.annotations.Nullable()
    java.lang.String search, @retrofit2.http.Query(value = "news_site")
    @org.jetbrains.annotations.Nullable()
    java.lang.String newsSites, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse> $completion);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}