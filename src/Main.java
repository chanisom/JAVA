import javax.swing.SwingUtilities;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddWorkerFrame().setVisible(true));

        WorkerManager manager = WorkerManager.getInstance();

        Worker w1 = new Worker();
        w1.setFirstName("David");
        w1.setSpecialty("QA");
        w1.setAcademicEducation(true);
        manager.addWorker(w1);

        Worker w2 = new Worker();
        w2.setFirstName("Moshe");
        w2.setSpecialty("Programmer");
        w2.setAcademicEducation(false);
        manager.addWorker(w2);

        List<Worker> qaWorkers = manager.filter(new FilterBySpecialty("QA"));
        System.out.println("QA:");
        for (Worker w : qaWorkers) {
            System.out.println(w.getFirstName());
        }

        List<Worker> academics = manager.filter(new FilterByEducation(false));
        System.out.println("Academic:");
        for (Worker w : academics) {
            System.out.println(w.getFirstName());
        }






    }
}
