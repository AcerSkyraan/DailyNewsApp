package com.alpha.dailynewsapp.offlineViewTryout.OVDb;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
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
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class RemoteKeyDao_Impl implements RemoteKeyDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<RemoteKey> __insertAdapterOfRemoteKey;

  public RemoteKeyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfRemoteKey = new EntityInsertAdapter<RemoteKey>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `remote_keys` (`articleId`,`nextOffset`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final RemoteKey entity) {
        statement.bindLong(1, entity.getArticleId());
        if (entity.getNextOffset() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getNextOffset());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<RemoteKey> keys, final Continuation<? super Unit> arg1) {
    if (keys == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfRemoteKey.insert(_connection, keys);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public Object remoteKeyById(final int id, final Continuation<? super RemoteKey> arg1) {
    final String _sql = "SELECT * FROM remote_keys WHERE articleId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        final int _columnIndexOfArticleId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "articleId");
        final int _columnIndexOfNextOffset = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nextOffset");
        final RemoteKey _result;
        if (_stmt.step()) {
          final int _tmpArticleId;
          _tmpArticleId = (int) (_stmt.getLong(_columnIndexOfArticleId));
          final Integer _tmpNextOffset;
          if (_stmt.isNull(_columnIndexOfNextOffset)) {
            _tmpNextOffset = null;
          } else {
            _tmpNextOffset = (int) (_stmt.getLong(_columnIndexOfNextOffset));
          }
          _result = new RemoteKey(_tmpArticleId,_tmpNextOffset);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, arg1);
  }

  @Override
  public Object clear(final Continuation<? super Unit> arg0) {
    final String _sql = "DELETE FROM remote_keys";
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
