package qa.config;

public class Config {
    
    public static final String BASE_URL = "http://195.38.164.168:7173";
    
    public static final String ADMIN_USERNAME = "superuser";
    public static final String ADMIN_PASSWORD = "Admin123!@#";
    
    public static final String AUTH_LOGIN = "/api/auth/sign_in";
    
    public static final String PROFILE_ALL = "/api/admin/profile/all";
    public static final String PROFILE_ALL_REMOVED = "/api/admin/profile/all-removed";
    public static final String PROFILE_CREATE = "/api/admin/profile/create";
    public static final String PROFILE_BY_ID = "/api/admin/profile/";
    public static final String PROFILE_BY_MSISDN = "/api/admin/profile/getByMsisdn/";
    public static final String PROFILE_UPDATE = "/api/admin/profile/update/";
    public static final String PROFILE_DELETE = "/api/admin/profile/delete/";

    public static final String BALANCE_ALL = "/api/balance/all";
    public static final String BALANCE_BY_ID = "/api/balance/";
    public static final String BALANCE_UPDATE = "/api/balance/update/";

    public static final String COUNTER_ALL = "/api/admin/counter/all";
    public static final String COUNTER_ALL_ACTIVE = "/api/admin/counter/all-active";
    public static final String COUNTER_BY_ID = "/api/admin/counter/";

    public static final Long DEFAULT_PRICE_PLAN_ID = 2L;
    public static final Long DEFAULT_USER_ID = 1L;
    public static final String PHONE_PREFIX = "99680";
}

