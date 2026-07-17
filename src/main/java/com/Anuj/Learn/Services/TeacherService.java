package com.Anuj.Learn.Services;

import com.Anuj.Learn.Models.TeacherModel;
import com.Anuj.Learn.Repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherrepo;

    public List<TeacherModel> getAllteachers(){
        return teacherrepo.findAll();
    }

    public TeacherModel getTeachersByid(Long id){
        return teacherrepo.findById(id).orElse(null);
    }

    public TeacherModel saveOrUpdate(TeacherModel teacherModel){
        return  teacherrepo.save(teacherModel);
    }

    public void deleteData(Long id){
        teacherrepo.deleteById(id);
    }
}
