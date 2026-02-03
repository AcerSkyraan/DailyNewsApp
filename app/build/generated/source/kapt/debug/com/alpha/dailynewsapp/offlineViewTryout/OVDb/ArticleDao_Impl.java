package com.alpha.dailynewsapp.offlineViewTryout.OVDb;

import androidx.annotation.NonNull;
import androidx.paging.PagingSource;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.paging.LimitOffsetPagingSource;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class ArticleDao_Impl implements ArticleDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ArticleEntity> __insertAdapterOfArticleEntity;

  public ArticleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfArticleEntity = new EntityInsertAdapter<ArticleEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `articles` (`id`,`title`,`summary`,`imageUrl`,`newsSite`,`publishedAt`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ArticleEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getTitle());
        }
        if (entity.getSummary() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getSummary());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getImageUrl());
        }
        if (entity.getNewsSite() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getNewsSite());
        }
        if (entity.getPublishedAt() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getPublishedAt());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<ArticleEntity> items, final Continuation<? super Unit> arg1) {
    if (items == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfArticleEntity.insert(_connection, items);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public PagingSource<Integer, ArticleEntity> pagingSource() {
    final String _sql = "SELECT * FROM articles ORDER BY publishedAt DESC";
    final RoomRawQuery _rawQuery = new RoomRawQuery(_sql);
    return new LimitOffsetPagingSource<ArticleEntity>(_rawQuery, __db, "articles") {
      @Override
      protected Object convertRows(final RoomRawQuery limitOffsetQuery, final int itemCount,
          final Continuation<? super List<? extends ArticleEntity>> $completion) {
        return DBUtil.performSuspending(__db, true, false, (_connection) -> {
          final SQLiteStatement _stmt = _connection.prepare(limitOffsetQuery.getSql());
          limitOffsetQuery.getBindingFunction().invoke(_stmt);
          try {
            final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
            final int _columnIndexOfSummary = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "summary");
            final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
            final int _columnIndexOfNewsSite = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "newsSite");
            final int _columnIndexOfPublishedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "publishedAt");
            final List<ArticleEntity> _result = new ArrayList<ArticleEntity>();
            while (_stmt.step()) {
              final ArticleEntity _item;
              final int _tmpId;
              _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
              final String _tmpTitle;
              if (_stmt.isNull(_columnIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _stmt.getText(_columnIndexOfTitle);
              }
              final String _tmpSummary;
              if (_stmt.isNull(_columnIndexOfSummary)) {
                _tmpSummary = null;
              } else {
                _tmpSummary = _stmt.getText(_columnIndexOfSummary);
              }
              final String _tmpImageUrl;
              if (_stmt.isNull(_columnIndexOfImageUrl)) {
                _tmpImageUrl = null;
              } else {
                _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
              }
              final String _tmpNewsSite;
              if (_stmt.isNull(_columnIndexOfNewsSite)) {
                _tmpNewsSite = null;
              } else {
                _tmpNewsSite = _stmt.getText(_columnIndexOfNewsSite);
              }
              final String _tmpPublishedAt;
              if (_stmt.isNull(_columnIndexOfPublishedAt)) {
                _tmpPublishedAt = null;
              } else {
                _tmpPublishedAt = _stmt.getText(_columnIndexOfPublishedAt);
              }
              _item = new ArticleEntity(_tmpId,_tmpTitle,_tmpSummary,_tmpImageUrl,_tmpNewsSite,_tmpPublishedAt);
              _result.add(_item);
            }
            return _result;
          } finally {
            _stmt.close();
          }
        }, $completion);
      }
    };
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> arg0) {
    final String _sql = "DELETE FROM articles";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, arg0);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
