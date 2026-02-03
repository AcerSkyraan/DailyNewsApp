package com.alpha.dailynewsapp.Articles.domain.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ>\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/alpha/dailynewsapp/Articles/domain/repository/ArticlesRepository;", "", "api", "Lcom/alpha/dailynewsapp/Articles/data/ArticlesInterface;", "db", "Lcom/alpha/dailynewsapp/Database/AppDatabase;", "<init>", "(Lcom/alpha/dailynewsapp/Articles/data/ArticlesInterface;Lcom/alpha/dailynewsapp/Database/AppDatabase;)V", "getArticlesPager", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/ArticleEntity;", "list", "", "", "getArticles", "Lcom/alpha/dailynewsapp/APIResultHandler;", "Lcom/alpha/dailynewsapp/Articles/domain/model/ArticleResponse;", "limit", "", "offset", "search", "sites", "app_debug"})
public final class ArticlesRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Articles.data.ArticlesInterface api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.AppDatabase db = null;
    
    public ArticlesRepository(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Articles.data.ArticlesInterface api, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.AppDatabase db) {
        super();
    }
    
    @kotlin.OptIn(markerClass = {androidx.paging.ExperimentalPagingApi.class})
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity>> getArticlesPager(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> list) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.alpha.dailynewsapp.APIResultHandler<com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse>> getArticles(int limit, int offset, @org.jetbrains.annotations.Nullable()
    java.lang.String search, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> sites) {
        return null;
    }
}