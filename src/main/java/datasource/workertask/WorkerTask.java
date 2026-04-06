package datasource.workertask;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class WorkerTask implements Runnable {

    private final DataSource dataSource;

    public WorkerTask(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run() {

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement("SELECT SLEEP(3)")) {

            ps.execute();

            System.out.println(Thread.currentThread().getName() + " finished");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}