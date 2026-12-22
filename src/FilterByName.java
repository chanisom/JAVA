public class FilterByName implements FilterWorkerStrategy {

    private String name;

    public  FilterByName(String name) {
        this.name = name;
    }

    @Override
    public boolean isAccept(Worker worker) {
        return worker.getFirstName().equals(name);
    }
}
