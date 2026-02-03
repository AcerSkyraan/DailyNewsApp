package com.alpha.dailynewsapp.Report.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u0082@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00142\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/alpha/dailynewsapp/Report/di/ReportsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/alpha/dailynewsapp/Report/domain/repository/ReportApiRepository;", "prefRepository", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;", "<init>", "(Lcom/alpha/dailynewsapp/Report/domain/repository/ReportApiRepository;Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;)V", "_reports", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "reports", "Lkotlinx/coroutines/flow/StateFlow;", "getReports", "()Lkotlinx/coroutines/flow/StateFlow;", "getSelectedSites", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_loading", "", "loading", "getLoading", "_loadingMore", "loadingMore", "getLoadingMore", "currentSearch", "offset", "", "limit", "isLastPage", "loadReports", "", "initial", "search", "app_debug"})
public final class ReportsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.alpha.dailynewsapp.Home.domain.model.NewsItem>> _reports = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.alpha.dailynewsapp.Home.domain.model.NewsItem>> reports = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _loading = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> loading = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _loadingMore = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> loadingMore = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentSearch;
    private int offset = 0;
    private final int limit = 10;
    private boolean isLastPage = false;
    
    public ReportsViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository repository, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.alpha.dailynewsapp.Home.domain.model.NewsItem>> getReports() {
        return null;
    }
    
    private final java.lang.Object getSelectedSites(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getLoading() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getLoadingMore() {
        return null;
    }
    
    public final void loadReports(boolean initial, @org.jetbrains.annotations.Nullable()
    java.lang.String search) {
    }
}