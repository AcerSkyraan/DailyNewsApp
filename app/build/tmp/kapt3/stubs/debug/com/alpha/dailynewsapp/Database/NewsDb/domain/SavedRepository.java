package com.alpha.dailynewsapp.Database.NewsDb.domain;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/alpha/dailynewsapp/Database/NewsDb/domain/SavedRepository;", "", "dao", "Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItemDao;", "<init>", "(Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItemDao;)V", "saveItem", "", "item", "Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItem;", "(Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeItem", "getSavedItems", "Lkotlinx/coroutines/flow/Flow;", "", "type", "", "isItemSaved", "", "id", "", "app_debug"})
public final class SavedRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao dao = null;
    
    public SavedRepository(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveItem(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeItem(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem>> getSavedItems(@org.jetbrains.annotations.Nullable()
    java.lang.String type) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isItemSaved(int id) {
        return null;
    }
}