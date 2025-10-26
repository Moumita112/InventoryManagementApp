package com.example.inventorymanagement.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.inventorymanagement.dao.CustomersDao;
import com.example.inventorymanagement.dao.CustomersDao_Impl;
import com.example.inventorymanagement.dao.ProductsDao;
import com.example.inventorymanagement.dao.ProductsDao_Impl;
import com.example.inventorymanagement.dao.PurchasedItemDao;
import com.example.inventorymanagement.dao.PurchasedItemDao_Impl;
import com.example.inventorymanagement.dao.SelectedItemDao;
import com.example.inventorymanagement.dao.SelectedItemDao_Impl;
import com.example.inventorymanagement.dao.StockDao;
import com.example.inventorymanagement.dao.StockDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class DatabaseHelper_Impl extends DatabaseHelper {
  private volatile ProductsDao _productsDao;

  private volatile PurchasedItemDao _purchasedItemDao;

  private volatile CustomersDao _customersDao;

  private volatile SelectedItemDao _selectedItemDao;

  private volatile StockDao _stockDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(34) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `products_entity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `product_name` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `purchased_products` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `product_name` TEXT, `product_quantity` INTEGER NOT NULL, `purchased_date` INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `customers_purchased_item` (`customer_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `customer_name` TEXT, `customer_mobile` TEXT, `invoice_number` INTEGER NOT NULL, `sales_date` INTEGER, `total` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `selected_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `item_name` TEXT, `quantity` INTEGER NOT NULL, `price` REAL NOT NULL, `total` REAL NOT NULL, `customer_id` INTEGER NOT NULL, `purchased_date` INTEGER, FOREIGN KEY(`customer_id`) REFERENCES `customers_purchased_item`(`customer_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `daily_stock` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `product_name` TEXT, `product_available` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e3c983aeb36e39cf15d0153ff12c3f4e')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `products_entity`");
        db.execSQL("DROP TABLE IF EXISTS `purchased_products`");
        db.execSQL("DROP TABLE IF EXISTS `customers_purchased_item`");
        db.execSQL("DROP TABLE IF EXISTS `selected_items`");
        db.execSQL("DROP TABLE IF EXISTS `daily_stock`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsProductsEntity = new HashMap<String, TableInfo.Column>(2);
        _columnsProductsEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProductsEntity.put("product_name", new TableInfo.Column("product_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysProductsEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesProductsEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoProductsEntity = new TableInfo("products_entity", _columnsProductsEntity, _foreignKeysProductsEntity, _indicesProductsEntity);
        final TableInfo _existingProductsEntity = TableInfo.read(db, "products_entity");
        if (!_infoProductsEntity.equals(_existingProductsEntity)) {
          return new RoomOpenHelper.ValidationResult(false, "products_entity(com.example.inventorymanagement.models.Products).\n"
                  + " Expected:\n" + _infoProductsEntity + "\n"
                  + " Found:\n" + _existingProductsEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsPurchasedProducts = new HashMap<String, TableInfo.Column>(4);
        _columnsPurchasedProducts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPurchasedProducts.put("product_name", new TableInfo.Column("product_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPurchasedProducts.put("product_quantity", new TableInfo.Column("product_quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPurchasedProducts.put("purchased_date", new TableInfo.Column("purchased_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPurchasedProducts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPurchasedProducts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPurchasedProducts = new TableInfo("purchased_products", _columnsPurchasedProducts, _foreignKeysPurchasedProducts, _indicesPurchasedProducts);
        final TableInfo _existingPurchasedProducts = TableInfo.read(db, "purchased_products");
        if (!_infoPurchasedProducts.equals(_existingPurchasedProducts)) {
          return new RoomOpenHelper.ValidationResult(false, "purchased_products(com.example.inventorymanagement.models.PurchasedItems).\n"
                  + " Expected:\n" + _infoPurchasedProducts + "\n"
                  + " Found:\n" + _existingPurchasedProducts);
        }
        final HashMap<String, TableInfo.Column> _columnsCustomersPurchasedItem = new HashMap<String, TableInfo.Column>(6);
        _columnsCustomersPurchasedItem.put("customer_id", new TableInfo.Column("customer_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomersPurchasedItem.put("customer_name", new TableInfo.Column("customer_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomersPurchasedItem.put("customer_mobile", new TableInfo.Column("customer_mobile", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomersPurchasedItem.put("invoice_number", new TableInfo.Column("invoice_number", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomersPurchasedItem.put("sales_date", new TableInfo.Column("sales_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomersPurchasedItem.put("total", new TableInfo.Column("total", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCustomersPurchasedItem = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCustomersPurchasedItem = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomersPurchasedItem = new TableInfo("customers_purchased_item", _columnsCustomersPurchasedItem, _foreignKeysCustomersPurchasedItem, _indicesCustomersPurchasedItem);
        final TableInfo _existingCustomersPurchasedItem = TableInfo.read(db, "customers_purchased_item");
        if (!_infoCustomersPurchasedItem.equals(_existingCustomersPurchasedItem)) {
          return new RoomOpenHelper.ValidationResult(false, "customers_purchased_item(com.example.inventorymanagement.models.CustomersInfoWithItems).\n"
                  + " Expected:\n" + _infoCustomersPurchasedItem + "\n"
                  + " Found:\n" + _existingCustomersPurchasedItem);
        }
        final HashMap<String, TableInfo.Column> _columnsSelectedItems = new HashMap<String, TableInfo.Column>(7);
        _columnsSelectedItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("item_name", new TableInfo.Column("item_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("quantity", new TableInfo.Column("quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("total", new TableInfo.Column("total", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("customer_id", new TableInfo.Column("customer_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSelectedItems.put("purchased_date", new TableInfo.Column("purchased_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSelectedItems = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysSelectedItems.add(new TableInfo.ForeignKey("customers_purchased_item", "CASCADE", "NO ACTION", Arrays.asList("customer_id"), Arrays.asList("customer_id")));
        final HashSet<TableInfo.Index> _indicesSelectedItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSelectedItems = new TableInfo("selected_items", _columnsSelectedItems, _foreignKeysSelectedItems, _indicesSelectedItems);
        final TableInfo _existingSelectedItems = TableInfo.read(db, "selected_items");
        if (!_infoSelectedItems.equals(_existingSelectedItems)) {
          return new RoomOpenHelper.ValidationResult(false, "selected_items(com.example.inventorymanagement.models.SelectedItem).\n"
                  + " Expected:\n" + _infoSelectedItems + "\n"
                  + " Found:\n" + _existingSelectedItems);
        }
        final HashMap<String, TableInfo.Column> _columnsDailyStock = new HashMap<String, TableInfo.Column>(3);
        _columnsDailyStock.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyStock.put("product_name", new TableInfo.Column("product_name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyStock.put("product_available", new TableInfo.Column("product_available", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDailyStock = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDailyStock = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDailyStock = new TableInfo("daily_stock", _columnsDailyStock, _foreignKeysDailyStock, _indicesDailyStock);
        final TableInfo _existingDailyStock = TableInfo.read(db, "daily_stock");
        if (!_infoDailyStock.equals(_existingDailyStock)) {
          return new RoomOpenHelper.ValidationResult(false, "daily_stock(com.example.inventorymanagement.models.Stock).\n"
                  + " Expected:\n" + _infoDailyStock + "\n"
                  + " Found:\n" + _existingDailyStock);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "e3c983aeb36e39cf15d0153ff12c3f4e", "8f9cc44d6d4d518d64a7ae267db38124");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "products_entity","purchased_products","customers_purchased_item","selected_items","daily_stock");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `products_entity`");
      _db.execSQL("DELETE FROM `purchased_products`");
      _db.execSQL("DELETE FROM `customers_purchased_item`");
      _db.execSQL("DELETE FROM `selected_items`");
      _db.execSQL("DELETE FROM `daily_stock`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ProductsDao.class, ProductsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PurchasedItemDao.class, PurchasedItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomersDao.class, CustomersDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SelectedItemDao.class, SelectedItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(StockDao.class, StockDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ProductsDao productsDao() {
    if (_productsDao != null) {
      return _productsDao;
    } else {
      synchronized(this) {
        if(_productsDao == null) {
          _productsDao = new ProductsDao_Impl(this);
        }
        return _productsDao;
      }
    }
  }

  @Override
  public PurchasedItemDao purchasedItemDao() {
    if (_purchasedItemDao != null) {
      return _purchasedItemDao;
    } else {
      synchronized(this) {
        if(_purchasedItemDao == null) {
          _purchasedItemDao = new PurchasedItemDao_Impl(this);
        }
        return _purchasedItemDao;
      }
    }
  }

  @Override
  public CustomersDao customersDao() {
    if (_customersDao != null) {
      return _customersDao;
    } else {
      synchronized(this) {
        if(_customersDao == null) {
          _customersDao = new CustomersDao_Impl(this);
        }
        return _customersDao;
      }
    }
  }

  @Override
  public SelectedItemDao selectedItemDao() {
    if (_selectedItemDao != null) {
      return _selectedItemDao;
    } else {
      synchronized(this) {
        if(_selectedItemDao == null) {
          _selectedItemDao = new SelectedItemDao_Impl(this);
        }
        return _selectedItemDao;
      }
    }
  }

  @Override
  public StockDao stockDao() {
    if (_stockDao != null) {
      return _stockDao;
    } else {
      synchronized(this) {
        if(_stockDao == null) {
          _stockDao = new StockDao_Impl(this);
        }
        return _stockDao;
      }
    }
  }
}
