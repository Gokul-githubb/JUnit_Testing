package Service;

import com.example.Junit.Testing.Model.Student;
import com.example.Junit.Testing.Repository.StudentRepository;
import com.example.Junit.Testing.Service.StudentService;


import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    StudentRepository StdRepo;
    @InjectMocks
    StudentService StdService;

    private  static Student student=null;
    @BeforeAll
    public static void BeforeAll(){
        // Data Preparation
        student=new Student();
        student.setId(1);
        student.setName("");
        student.setDept("CSE");
        System.out.println("Before ALL");
    }

    @BeforeEach
    public void BeforeEach(){
        System.out.println("Before Each");
    }

    @Test
    void addStudentShouldAddSuccessfully(){


        // Mocking Object Saved on Repository
        when(StdRepo.save(student)).thenReturn(student);

        // Mocking addStudent actual Method
        Student addedStudent=StdService.addStudent(student);

        // Testing with Assertions
        assertEquals(student.getName(),addedStudent.getName());
        assertNotNull(addedStudent);
        assertEquals(student.getId(),addedStudent.getId());
        assertTrue(addedStudent.getId()==2);


    }

    @Test
    void addStudentShouldShowExceptionHandledSuccessfully(){

        //student.setName("");
        RuntimeException runtimeException=assertThrows(RuntimeException.class,()-> StdService.addStudent(student));
        assertEquals("Invalid Student Name",runtimeException.getMessage());
        verify(StdRepo,never()).save(any(Student.class));
    }

    @Test
    public void deleteStudentByIdShouldDeleteSuccessfully(){
        doNothing().when(StdRepo).deleteById(1);
        StdService.deleteStudentById(1);
        verify(StdRepo,times(1)).deleteById(1);
    }

    @Test
    void testPrivateMethod_validateStudentName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateStudentName=StudentService.class.getDeclaredMethod("validateStudentName", String.class);
        validateStudentName.setAccessible(true);
        Boolean book=(Boolean) validateStudentName.invoke(StdService,"Gokul");
        assertTrue(book);
    }

    @Test
    void testPrivateMethod_validateStudentNameIsInvalid() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateStudentName=StudentService.class.getDeclaredMethod("validateStudentName", String.class);
        validateStudentName.setAccessible(true);
        Boolean book=(Boolean) validateStudentName.invoke(StdService,"");
        assertFalse(book);
    }


    @AfterEach
    public void AfterEach(){
        System.out.println("After Each");
    }

    @AfterAll
    public static void AfterAll(){
        System.out.println("After ALL");
    }
}

// StudentService StdService=new StudentService(new StudentRepository());
 // Create @Mock with Repository and @InjectMocks with service
// Instead of creating an object using mock we are creating a mock/ dummy objects for testing

// mocking save fn in repo and test // test student==matched student
 // saved in repo ==  addStudent method in controller

// import static no need of Assertions.assertEquals
// Mockito.when().thenReturn();

// testing void methods
  // donothing().when(stdrepo).deleteById // respective methods

// java reflect for negative cases


// verify(repo,times()).save()
// verify(repo,never()).save() // zero times
