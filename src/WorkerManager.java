import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class WorkerManager {

    private static WorkerManager instance;

    private final Collection<Worker> workers;

    private WorkerManager() {
        workers = new ArrayList<>();
    }

    public static WorkerManager getInstance() {
        if (instance == null) {
            instance = new WorkerManager();
        }
        return instance;
    }

    public void addWorker(Worker w) {
        workers.add(w);
    }

    public List<Worker> filter(FilterWorkerStrategy  strategy) {
        List<Worker> filtered = new ArrayList();
        for (Worker w : workers) {
            if (strategy.isAccept(w))
                filtered.add(w);

        }
        return filtered;
    }
}
