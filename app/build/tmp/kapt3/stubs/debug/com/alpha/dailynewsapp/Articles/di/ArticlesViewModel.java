package com.alpha.dailynewsapp.Articles.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/alpha/dailynewsapp/Articles/di/ArticlesViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/alpha/dailynewsapp/Articles/domain/repository/ArticlesRepository;", "prefRepository", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;", "<init>", "(Lcom/alpha/dailynewsapp/Articles/domain/repository/ArticlesRepository;Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;)V", "articles", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/ArticleEntity;", "getArticles", "()Lkotlinx/coroutines/flow/Flow;", "app_debug"})
public final class ArticlesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity>> articles = null;
    
    public ArticlesViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository repository, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity>> getArticles() {
        return null;
    }
}