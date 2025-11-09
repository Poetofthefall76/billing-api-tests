package qa.config;

/**
 * Настройки для подключения к API.
 * Здесь хранятся все важные параметры для тестов.
 */
public class Config {
    
    // ========== API СЕРВЕР ==========
    
    /** Адрес API сервера */
    public static final String BASE_URL = "http://195.38.164.168:7173";
    
    // ========== АВТОРИЗАЦИЯ ==========
    
    /** Имя администратора */
    public static final String ADMIN_USERNAME = "superuser";
    
    /** Пароль администратора */
    public static final String ADMIN_PASSWORD = "Admin123!@#";
    
    // ========== ЭНДПОИНТЫ АВТОРИЗАЦИИ ==========
    public static final String AUTH_LOGIN = "/api/auth/sign_in";
    public static final String AUTH_SIGNUP = "/api/auth/sign_up";

    // ========== ЭНДПОИНТЫ ПРОФИЛЕЙ ==========

    public static final String PROFILE_ALL = "/api/admin/profile/all";
    public static final String PROFILE_ALL_REMOVED = "/api/admin/profile/all-removed";
    public static final String PROFILE_CREATE = "/api/admin/profile/create";
    public static final String PROFILE_BY_ID = "/api/admin/profile/"; // + {id}
    public static final String PROFILE_BY_MSISDN = "/api/admin/profile/getByMsisdn/"; // + {msisdn}
    public static final String PROFILE_UPDATE = "/api/admin/profile/update/"; // + {id}
    public static final String PROFILE_DELETE = "/api/admin/profile/delete/"; // + {id}

    // ========== ЭНДПОИНТЫ БАЛАНСА ==========

    public static final String BALANCE_ALL = "/api/balance/all";
    public static final String BALANCE_BY_ID = "/api/balance/"; // + {id}
    public static final String BALANCE_UPDATE = "/api/balance/update/"; // + {id}

    // ========== ЭНДПОИНТЫ СЧЕТЧИКОВ ==========

    public static final String COUNTER_ALL = "/api/admin/counter/all";
    public static final String COUNTER_ALL_ACTIVE = "/api/admin/counter/all-active";
    public static final String COUNTER_BY_ID = "/api/admin/counter/"; // + {id}

    // ========== ТЕСТОВЫЕ ДАННЫЕ ==========
    
    /** ID тестового тарифного плана */
    public static final int TEST_PRICE_PLAN = 2;
    
    /** ID тестового пользователя */
    public static final int TEST_USER_ID = 1;
    
    /** Префикс для номеров телефонов */
    public static final String PHONE_PREFIX = "99680";
}
