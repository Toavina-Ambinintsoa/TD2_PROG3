package TD2_spring;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public List<String> addStudents(@RequestBody List<Student> newStudents) {
        students.addAll(newStudents);

        return students.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.toList());
    }

    @GetMapping("/students")
    public Object getStudents(
            @RequestHeader(value = "Accept", defaultValue = "application/json") String accept) {

        if (accept.equals("text/plain")) {
            return students.stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.toList());
        } else {
            return "Format non supporté";
        }
    }
}