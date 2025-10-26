package com.example.inventorymanagement.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.inventorymanagement.models.DateTypeConverter;
import com.example.inventorymanagement.models.PurchasedItems;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class PurchasedItemDao_Impl implements PurchasedItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PurchasedItems> __insertionAdapterOfPurchasedItems;

  private final EntityDeletionOrUpdateAdapter<PurchasedItems> __deletionAdapterOfPurchasedItems;

  private final EntityDeletionOrUpdateAdapter<PurchasedItems> __updateAdapterOfPurchasedItems;

  public PurchasedItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPurchasedItems = new EntityInsertionAdapter<PurchasedItems>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `purchased_products` (`id`,`product_name`,`product_quantity`,`purchased_date`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PurchasedItems entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getProductName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getProductName());
        }
        statement.bindLong(3, entity.getQuantity());
        final Long _tmp = DateTypeConverter.fromDate(entity.getPurchasedDate());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, _tmp);
        }
      }
    };
    this.__deletionAdapterOfPurchasedItems = new EntityDeletionOrUpdateAdapter<PurchasedItems>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `purchased_products` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PurchasedItems entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPurchasedItems = new EntityDeletionOrUpdateAdapter<PurchasedItems>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `purchased_products` SET `id` = ?,`product_name` = ?,`product_quantity` = ?,`purchased_date` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PurchasedItems entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getProductName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getProductName());
        }
        statement.bindLong(3, entity.getQuantity());
        final Long _tmp = DateTypeConverter.fromDate(entity.getPurchasedDate());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, _tmp);
        }
        statement.bindLong(5, entity.getId());
      }
    };
  }

  @Override
  public void insertPurchasedItem(final PurchasedItems purchasedItems) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfPurchasedItems.insert(purchasedItems);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deletePurchasedItem(final PurchasedItems purchasedItems) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfPurchasedItems.handle(purchasedItems);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updatePurchasedItem(final PurchasedItems purchasedItems) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfPurchasedItems.handle(purchasedItems);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<PurchasedItems>> getAllPurchasedItem() {
    final String _sql = "select * from purchased_products";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"purchased_products"}, false, new Callable<List<PurchasedItems>>() {
      @Override
      @Nullable
      public List<PurchasedItems> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "product_quantity");
          final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
          final List<PurchasedItems> _result = new ArrayList<PurchasedItems>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchasedItems _item;
            _item = new PurchasedItems();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            _item.setProductName(_tmpProductName);
            final long _tmpQuantity;
            _tmpQuantity = _cursor.getLong(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
            final Date _tmpPurchasedDate;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfPurchasedDate);
            }
            _tmpPurchasedDate = DateTypeConverter.toDate(_tmp);
            _item.setPurchasedDate(_tmpPurchasedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<PurchasedItems> getAllPurchasedItemList() {
    final String _sql = "select * from purchased_products";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "product_quantity");
      final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
      final List<PurchasedItems> _result = new ArrayList<PurchasedItems>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final PurchasedItems _item;
        _item = new PurchasedItems();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpProductName;
        if (_cursor.isNull(_cursorIndexOfProductName)) {
          _tmpProductName = null;
        } else {
          _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
        }
        _item.setProductName(_tmpProductName);
        final long _tmpQuantity;
        _tmpQuantity = _cursor.getLong(_cursorIndexOfQuantity);
        _item.setQuantity(_tmpQuantity);
        final Date _tmpPurchasedDate;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfPurchasedDate);
        }
        _tmpPurchasedDate = DateTypeConverter.toDate(_tmp);
        _item.setPurchasedDate(_tmpPurchasedDate);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public PurchasedItems getPurchasedItem(final String product) {
    final String _sql = "select * from purchased_products where product_name = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (product == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, product);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "product_quantity");
      final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
      final PurchasedItems _result;
      if (_cursor.moveToFirst()) {
        _result = new PurchasedItems();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpProductName;
        if (_cursor.isNull(_cursorIndexOfProductName)) {
          _tmpProductName = null;
        } else {
          _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
        }
        _result.setProductName(_tmpProductName);
        final long _tmpQuantity;
        _tmpQuantity = _cursor.getLong(_cursorIndexOfQuantity);
        _result.setQuantity(_tmpQuantity);
        final Date _tmpPurchasedDate;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfPurchasedDate);
        }
        _tmpPurchasedDate = DateTypeConverter.toDate(_tmp);
        _result.setPurchasedDate(_tmpPurchasedDate);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<PurchasedItems>> getPurchasedItemAccordingToDate(final Date targetDate) {
    final String _sql = " SELECT * FROM purchased_products WHERE purchased_date / (1000 /* drop millis*/ * 60 /* drop seconds */ * 60 /* drop minutes */ * 24 /* drop hours */) = ? / 86400000";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = DateTypeConverter.fromDate(targetDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"purchased_products"}, false, new Callable<List<PurchasedItems>>() {
      @Override
      @Nullable
      public List<PurchasedItems> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "product_quantity");
          final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
          final List<PurchasedItems> _result = new ArrayList<PurchasedItems>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchasedItems _item;
            _item = new PurchasedItems();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            _item.setProductName(_tmpProductName);
            final long _tmpQuantity;
            _tmpQuantity = _cursor.getLong(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
            final Date _tmpPurchasedDate;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfPurchasedDate);
            }
            _tmpPurchasedDate = DateTypeConverter.toDate(_tmp_1);
            _item.setPurchasedDate(_tmpPurchasedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<PurchasedItems>> getPurchasedItemByMonth(final Date targetDate) {
    final String _sql = "select * from purchased_products where strftime('%Y-%m', purchased_date / 1000, 'unixepoch') = strftime('%Y-%m', ? / 1000, 'unixepoch') ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = DateTypeConverter.fromDate(targetDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"purchased_products"}, false, new Callable<List<PurchasedItems>>() {
      @Override
      @Nullable
      public List<PurchasedItems> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "product_quantity");
          final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
          final List<PurchasedItems> _result = new ArrayList<PurchasedItems>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchasedItems _item;
            _item = new PurchasedItems();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            _item.setProductName(_tmpProductName);
            final long _tmpQuantity;
            _tmpQuantity = _cursor.getLong(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
            final Date _tmpPurchasedDate;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfPurchasedDate);
            }
            _tmpPurchasedDate = DateTypeConverter.toDate(_tmp_1);
            _item.setPurchasedDate(_tmpPurchasedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
