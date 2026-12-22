public class FilterBySpecialty implements FilterWorkerStrategy {

private String specialty;

public FilterBySpecialty(String specialty) {
    this.specialty = specialty;
}

@Override
public boolean isAccept(Worker worker) {
return worker.getSpecialty().equals(specialty);
}

}
