package com.alpha.dailynewsapp.Database.NewsDb.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\'J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\tH\'J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\'\u00a8\u0006\u0012\u00c0\u0006\u0003"}, d2 = {"Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItemDao;", "", "insert", "", "item", "Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItem;", "(Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "getSavedItemsByType", "Lkotlinx/coroutines/flow/Flow;", "", "type", "", "getAllSavedItems", "isSaved", "", "itemId", "", "app_debug"})
@androidx.room.Dao()
public abstract interface SavedItemDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM saved_items WHERE type = :type ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem>> getSavedItemsByType(@org.jetbrains.annotations.NotNull()
    java.lang.String type);
    
    @androidx.room.Query(value = "SELECT * FROM saved_items ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem>> getAllSavedItems();
    
    @androidx.room.Query(value = "SELECT EXISTS(SELECT 1 FROM saved_items WHERE id = :itemId)")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Boolean> isSaved(int itemId);
}