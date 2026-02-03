package com.alpha.dailynewsapp.offlineViewTryout.OVDb;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e\u00c0\u0006\u0003"}, d2 = {"Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/RemoteKeyDao;", "", "insertAll", "", "keys", "", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/RemoteKey;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remoteKeyById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface RemoteKeyDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey> keys, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM remote_keys WHERE articleId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object remoteKeyById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey> $completion);
    
    @androidx.room.Query(value = "DELETE FROM remote_keys")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clear(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}