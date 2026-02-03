package com.alpha.dailynewsapp.offlineViewTryout;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/alpha/dailynewsapp/offlineViewTryout/ArticleRemoteMediator;", "Landroidx/paging/RemoteMediator;", "", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/ArticleEntity;", "api", "Lcom/alpha/dailynewsapp/Articles/data/ArticlesInterface;", "db", "Lcom/alpha/dailynewsapp/Database/AppDatabase;", "<init>", "(Lcom/alpha/dailynewsapp/Articles/data/ArticlesInterface;Lcom/alpha/dailynewsapp/Database/AppDatabase;)V", "load", "Landroidx/paging/RemoteMediator$MediatorResult;", "loadType", "Landroidx/paging/LoadType;", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/LoadType;Landroidx/paging/PagingState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@kotlin.OptIn(markerClass = {androidx.paging.ExperimentalPagingApi.class})
public final class ArticleRemoteMediator extends androidx.paging.RemoteMediator<java.lang.Integer, com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity> {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Articles.data.ArticlesInterface api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.AppDatabase db = null;
    
    public ArticleRemoteMediator(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Articles.data.ArticlesInterface api, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.AppDatabase db) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object load(@org.jetbrains.annotations.NotNull()
    androidx.paging.LoadType loadType, @org.jetbrains.annotations.NotNull()
    androidx.paging.PagingState<java.lang.Integer, com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity> state, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super androidx.paging.RemoteMediator.MediatorResult> $completion) {
        return null;
    }
}