package datasource;




import datasource.datasource.HikariProvider;
import datasource.util.TimeMeasure;
import datasource.workertask.WorkerTask;

import javax.sql.DataSource;

public class Main {

    public static void main(String[] args) throws Exception {

        int threadCount = 5;


        DataSource ds = HikariProvider.createDataSource(); // pooled

        Thread[] threads = new Thread[threadCount];

        TimeMeasure timer = new TimeMeasure();
        timer.start();

        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(new WorkerTask(ds));
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        timer.stop();
    }
}