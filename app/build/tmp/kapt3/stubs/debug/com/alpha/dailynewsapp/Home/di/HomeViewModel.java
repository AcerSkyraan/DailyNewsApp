package com.alpha.dailynewsapp.Home.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0016J0\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "articlesRepo", "Lcom/alpha/dailynewsapp/Articles/domain/repository/ArticlesRepository;", "blogsRepo", "Lcom/alpha/dailynewsapp/Blogs/domain/repository/BlogApiRepository;", "reportsRepo", "Lcom/alpha/dailynewsapp/Report/domain/repository/ReportApiRepository;", "prefRepository", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;", "<init>", "(Lcom/alpha/dailynewsapp/Articles/domain/repository/ArticlesRepository;Lcom/alpha/dailynewsapp/Blogs/domain/repository/BlogApiRepository;Lcom/alpha/dailynewsapp/Report/domain/repository/ReportApiRepository;Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/alpha/dailynewsapp/Home/di/HomeUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "getSelectedSites", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "articleOffset", "", "blogOffset", "reportOffset", "homePageSize", "paginationSize", "loadHome", "", "isViewAll", "", "search", "loadMore", "isRefresh", "app_debug"})
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository articlesRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Blogs.domain.repository.BlogApiRepository blogsRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository reportsRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.alpha.dailynewsapp.Home.di.HomeUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Home.di.HomeUiState> uiState = null;
    private int articleOffset = 0;
    private int blogOffset = 0;
    private int reportOffset = 0;
    private final int homePageSize = 5;
    private final int paginationSize = 3;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository articlesRepo, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Blogs.domain.repository.BlogApiRepository blogsRepo, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository reportsRepo, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Home.di.HomeUiState> getUiState() {
        return null;
    }
    
    private final java.lang.Object getSelectedSites(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion) {
        return null;
    }
    
    public final void loadHome(boolean isViewAll, @org.jetbrains.annotations.Nullable()
    java.lang.String search, boolean loadMore, boolean isRefresh) {
    }
}