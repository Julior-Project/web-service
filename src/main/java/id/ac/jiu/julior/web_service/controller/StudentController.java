package id.ac.jiu.julior.web_service.controller;

import id.ac.jiu.julior.web_service.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public List<Student> createStudent(@RequestBody List<Student> newStudent) {
        // Gunakan List<Student> untuk menerima daftar(list) yang dikirim dari postman -> ini lebih efektif dalam menginput data sekaligus tanpa melakukannya satu persatu
//        student.setId(currentId++);
//        students.add(student);
//        return student;
        for (Student student : newStudent) {  //disini setiap data bakal di loop satu persatu
            student.setId(currentId++); // memberikan id uniq untuk setiap data
            students.add(student); // adding ke daftar utama data/mahasiswa


        }
        return newStudent; // return data yang diterima, dan menampilkannya di postman

    }
    // penggunaan looping lebih efektif dalam menginput data dalam jumlah besar tanpa input satu per satu


    // READ ALL
    @GetMapping
    public List<Student> getAllStudents() { //returning all the students/data
        return students;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {  //find by id
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
        return student.orElse(null);
    }


    @GetMapping("/param")
    public List<Student> getStudentsByIdParams(
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String course,
            @RequestParam(required = false) String lecturer

            //fungsi dari required = false allowed us untuk bisa mengosongkan paramater saat melakukan search di post man
            //tanpa harus mengisi semua paramnya, Ex -> localhost:8080/student/param?name=jul
            //tanpa menggunakan required = false kita harus isi semua paramnya, Ex -> localhost:8080/student/param?id=1&name=exel&age=20&course=AI&lecturer=ju
//          //jika tidak mengisi semua param maka akan menampilkan port 404 /error page atau akan menampilkan semua data yang sudah ke store
    )
    {
        return students.stream()
                .filter(s -> id == null || s.getId() == id)
                .filter(s -> name == null || s.getName().equalsIgnoreCase(name))
                .filter(s -> id == null || s.getAge() == age)
                .filter(s -> course == null || s.getCourse().equalsIgnoreCase(course))
                .filter(s -> lecturer == null || s.getLecture().equalsIgnoreCase(lecturer))
                .toList();

        //.filter used untuk filtering berdasarkan data yang diterima dan direquest
        //.equalsIgnoreCase digunakan untuk ignore perbedaan huruf besar dan huruf kecil, selama valuenya sama maka dia akan ignore capitalization case
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                student.setCourse(updatedStudent.getCourse());
                student.setLecture(updatedStudent.getLecture());
                return student;
            }
        }
        return null;
        //this case to update the data based on the param
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id, @PathVariable String name, @PathVariable int age, @PathVariable String course, @PathVariable String lecturer) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        return removed ? "Student deleted successfully." : "Student not found.";
    }

    //this one also for deleting
}
