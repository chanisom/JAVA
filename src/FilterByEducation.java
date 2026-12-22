public class FilterByEducation implements FilterWorkerStrategy{

    private boolean education;

    public FilterByEducation(boolean education) {
        this.education = education;
    }

    @Override
    public boolean isAccept(Worker worker) {
        return worker.isAcademicEducation() == education;
    }
}
