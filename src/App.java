import Controller.StudentController;
import Model.DAO.StudentDao;
import Model.DAO.StudentDaoImpl;
import Model.service.StudentService;
import Model.service.StudentServiceImpl;
import Veiw.StudentVeiw;
import database.StudentDb;
import mapper.StudentMapper;

public class App {
    public static void main(String[] args) {

        StudentDb db = new StudentDb();
        StudentVeiw view = new StudentVeiw();
        StudentDao dao = new StudentDaoImpl(db);
        StudentMapper mapper = new StudentMapper();
        StudentService service = new StudentServiceImpl(dao, mapper);

        StudentController controller = new StudentController(dao,view,service,db);

        controller.run();
    }

}
