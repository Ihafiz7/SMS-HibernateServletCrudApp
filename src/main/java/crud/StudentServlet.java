package crud;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    StudentDao studentDao;

    @Override
    public void init(ServletConfig config) throws ServletException {
        studentDao = new StudentDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }
        
        switch (action) {
            case "new":
                showNewFrom(request,response);
                break;
            case "addStudent":
                addStudent(request,response);
                break;
            case "deleteStudent":
                deleteStudent(request,response);
                break;
            case "edit":
                showEditFrom(request,response);
                break;
            case "updateStudent":
                updateStudent(request,response);
                break;
            default:
                list(request,response);
                break;
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

    private void addStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String subject = request.getParameter("subject");
        String dept = request.getParameter("dept");
        
        Student student = new Student(name, subject, dept);
        studentDao.addStudent(student);
        response.sendRedirect("students?action=list");
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        long id = Long.parseLong(request.getParameter("id"));
        studentDao.deleteStudent(id);
        response.sendRedirect("students?action=list");
    }



    private void updateStudent(HttpServletRequest request, HttpServletResponse response) throws IOException {
        long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String subject = request.getParameter("subject");
        String dept = request.getParameter("dept");
        
        Student student = new Student(name,subject,dept);
        student.setId(id);
        studentDao.updateStudent(student);
        response.sendRedirect("students?action=list");
        
        
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Student> students = studentDao.getAllStudent();
        request.setAttribute("students", students);
        RequestDispatcher dispatcher = request.getRequestDispatcher("listStudent.jsp");
        dispatcher.forward(request, response);
        
    }

    private void showNewFrom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher  dispatcher = request.getRequestDispatcher("addStudent.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditFrom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id  = Long.parseLong(request.getParameter("id"));
       Student student = studentDao.getStudentById(id);
       request.setAttribute("student", student);
       RequestDispatcher  dispatcher = request.getRequestDispatcher("editStudent.jsp");
        dispatcher.forward(request, response);
        
    }

}



//package crud;
//
//
//import jakarta.servlet.RequestDispatcher;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/students")
//public class StudentServlet extends HttpServlet {
//    private StudentDao studentDAO;
//
//    @Override
//    public void init() {
//        studentDAO = new StudentDao();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
//            throws ServletException, IOException {
//        
//        String action = request.getParameter("action");
//        
//        if (action == null) {
//            action = "list";
//        }
//        
//        try {
//            switch (action) {
//                case "new":
//                    showNewForm(request, response);
//                    break;
//                case "edit":
//                    showEditForm(request, response);
//                    break;
//                case "add": // Allow GET for testing (not recommended for production)
//                    addStudent(request, response);
//                    break;
//                default:
//                    listStudents(request, response);
//                    break;
//            }
//        } catch (Exception e) {
//            throw new ServletException(e);
//        }
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        
//        // Set character encoding to handle form data properly
//        request.setCharacterEncoding("UTF-8");
//        
//        String action = request.getParameter("action");
//        
//        if (action == null) {
//            response.sendRedirect("students");
//            return;
//        }
//        
//        try {
//            switch (action) {
//                case "add":
//                    addStudent(request, response);
//                    break;
//                case "update":
//                    updateStudent(request, response);
//                    break;
//                case "delete":
//                    deleteStudent(request, response);
//                    break;
//                default:
//                    response.sendRedirect("students");
//                    break;
//            }
//        } catch (Exception e) {
//            throw new ServletException(e);
//        }
//    }
//    
//    private void listStudents(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        List<Student> students = studentDAO.getAllStudent();
//        request.setAttribute("students", students);
//        RequestDispatcher dispatcher = request.getRequestDispatcher("listStudent.jsp");
//        dispatcher.forward(request, response);
//    }
//    
//    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        RequestDispatcher dispatcher = request.getRequestDispatcher("addStudent.jsp");
//        dispatcher.forward(request, response);
//    }
//    
//    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        long id = Long.parseLong(request.getParameter("id"));
//        Student student = studentDAO.getStudentById(id);
//        request.setAttribute("student", student);
//        RequestDispatcher dispatcher = request.getRequestDispatcher("ediStudent.jsp");
//        dispatcher.forward(request, response);
//    }
//    
//    private void addStudent(HttpServletRequest request, HttpServletResponse response)
//            throws IOException {
//        String name = request.getParameter("name");
//        String subject = request.getParameter("subject");
//        String dept = request.getParameter("dept");
//        
//        Student student = new Student(name, subject, dept);
//        studentDAO.addStudent(student);
//        response.sendRedirect("students");
//    }
//    
//    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
//            throws IOException {
//        long id = Long.parseLong(request.getParameter("id"));
//        String name = request.getParameter("name");
//        String subject = request.getParameter("subject");
//        String dept = request.getParameter("dept");
//        
//        Student student = new Student(name, subject, dept);
//        student.setId(id);
//        studentDAO.updateStudent(student);
//        response.sendRedirect("students");
//    }
//    
//    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
//            throws IOException {
//        long id = Long.parseLong(request.getParameter("id"));
//        studentDAO.deleteStudent(id);
//        response.sendRedirect("students");
//    }
//}