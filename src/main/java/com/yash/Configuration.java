package com.yash;

public class Configuration {
	public static String DBMS_URL = "jdbc:mariadb://localhost:3306/tasker";
	public static String DBMS_USER = "";
	public static String DBMS_PASSWORD = "";
	public static String DBMS_DRIVER_CLASS = "org.mariadb.jdbc.Driver";

	public static String USER_SESSION_ATTRIBUTE = "User";

	public static short SALT_ROUND_COST = 12;

	public static String SMTP_USERNAME = "";
	public static String SMTP_PASSWORD = "" + "" + "" + "";
	public static String SMTP_SERVER_HOST = "smtp.mail.yahoo.com";
	public static short SMTP_SSL_TLS_PORT = 587;

	private final static String defaultGeminiAPIKey = "";
	private final static String tasker = "";
	public static String GEMINI_API_KEY = tasker;

	private Configuration() {
		super();
	};
}
