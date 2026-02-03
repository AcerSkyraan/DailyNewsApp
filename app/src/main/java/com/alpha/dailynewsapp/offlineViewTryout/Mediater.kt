package com.alpha.dailynewsapp.offlineViewTryout

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.alpha.dailynewsapp.Articles.data.ArticlesInterface
import com.alpha.dailynewsapp.Database.AppDatabase
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey


/// offline caching using paging 3

@OptIn(ExperimentalPagingApi::class)
class ArticleRemoteMediator(
    private val api: ArticlesInterface,
    private val db: AppDatabase
) : RemoteMediator<Int, ArticleEntity>()
{

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ArticleEntity>
    ): MediatorResult {

        val remoteKeyDao = db.remoteKeyDao()
        val articleDao = db.articleDao()

        val offset = when (loadType) {

            LoadType.REFRESH -> 0

            LoadType.APPEND -> {
                val lastKey = remoteKeyDao.remoteKeyById(1)
                lastKey?.nextOffset ?: return MediatorResult.Success(true)
            }

            LoadType.PREPEND -> return MediatorResult.Success(true)
        }

        return try {

            val response = api.getArticles(
                limit = state.config.pageSize,
                offset = offset
            )

            val endReached = response.results.isEmpty()

            db.withTransaction {

//                if (loadType == LoadType.REFRESH) {
//                    articleDao.clearAll()
//                    remoteKeyDao.clear()
//                }

                articleDao.insertAll(
                    response.results.map { it.toEntity() }
                )

                remoteKeyDao.insertAll(
                    listOf(
                        RemoteKey(
                            articleId = 1,
                            nextOffset = if (endReached) null else offset + state.config.pageSize
                        )
                    )
                )
            }

            MediatorResult.Success(endReached)

        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }
}
