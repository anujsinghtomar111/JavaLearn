package com.Anuj.Learn.Controller;

import com.Anuj.Learn.Models.TeacherModel;
import com.Anuj.Learn.Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachersform")
@CrossOrigin("*")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;


    // 1. GET ALL (Read)
    @GetMapping
    public ResponseEntity<List<TeacherModel>> allteachers(){
        return ResponseEntity.ok(teacherService.getAllteachers());
    }

    // 2. GET BY ID (Read Single - Edit ke time kaam aayega)
    @GetMapping("/{id}")
    public ResponseEntity<TeacherModel> teachersById(@PathVariable Long id){
        return ResponseEntity.ok(teacherService.getTeachersByid(id));
    }
    // 3. POST (Create)
    @PostMapping
    public ResponseEntity<TeacherModel> createTeachers(@RequestBody TeacherModel teacherModel){
        return ResponseEntity.ok(teacherService.saveOrUpdate(teacherModel));
    }

    //4. PUT (Update)

    @PutMapping("/{id}")
    public ResponseEntity<TeacherModel> updateTeachers(@PathVariable Long id, @RequestBody TeacherModel teacherDetails){
        TeacherModel teacherModel = teacherService.getTeachersByid(id);
        if(teacherModel == null) return ResponseEntity.notFound().build();

        teacherModel.setName(teacherDetails.getName());
        teacherModel.setExperience(teacherDetails.getExperience());
        teacherModel.setGender(teacherDetails.getGender());
        return ResponseEntity.ok(teacherService.saveOrUpdate(teacherModel));
    }

    //5. Delete (Delete)

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTeachers(@PathVariable Long id){
        TeacherModel teacherModel = teacherService.getTeachersByid(id);
        if(teacherModel == null) return ResponseEntity.notFound().build();

        teacherService.deleteData(id);
        return ResponseEntity.ok("Data deleted successfully");
    }

}
