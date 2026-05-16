import controller.EmployeeController;
import db.EmployeeDb;
import mapper.EmployeeMapper;
import repository.EmployeeRepository;
import service.EmployeeService;
import service.Impl.EmployeeServiceImpl;
import view.EmployeeView;

public class App {
    public static void main(String[] args) {
        EmployeeView view = new EmployeeView();
//        EmployeeDb db = new EmployeeDb();
        EmployeeMapper mapper = new EmployeeMapper();
        EmployeeRepository repository = new EmployeeRepository();
        EmployeeService service = new EmployeeServiceImpl(repository, mapper);
        EmployeeController controller = new EmployeeController(view, service);
        controller.start();

    }
}