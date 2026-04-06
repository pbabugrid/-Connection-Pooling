package datasource.datasource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class HikariProvider {

    public static DataSource createDataSource() {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl("jdbc:mysql://localhost:3306/ecovolt_bill");
        config.setUsername("ecovolt_user");
        config.setPassword("neeraj");

        config.setMaximumPoolSize(10);

        return new HikariDataSource(config);
    }
}