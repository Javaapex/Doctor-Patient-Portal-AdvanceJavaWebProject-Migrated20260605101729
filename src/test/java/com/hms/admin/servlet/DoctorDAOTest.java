package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private DoctorDAO doctorDAO;

    @BeforeEach
    public void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(anyString())).thenReturn(1);
        when(resultSet.getString(anyString())).thenReturn("test");
    }

    @Test
    public void testRegisterDoctor() {
        Doctor doctor = new Doctor();
        doctor.setFullName("test");
        doctor.setDateOfBirth("test");
        doctor.setQualification("test");
        doctor.setSpecialist("test");
        doctor.setEmail("test");
        doctor.setPhone("test");
        doctor.setPassword("test");

        when(pstmt.executeUpdate()).thenReturn(1);

        boolean result = doctorDAO.registerDoctor(doctor);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testRegisterDoctorNull() {
        Doctor doctor = null;

        boolean result = doctorDAO.registerDoctor(doctor);
        assertEquals(false, result);
    }

    @Test
    public void testRegisterDoctorException() {
        Doctor doctor = new Doctor();
        doctor.setFullName("test");
        doctor.setDateOfBirth("test");
        doctor.setQualification("test");
        doctor.setSpecialist("test");
        doctor.setEmail("test");
        doctor.setPhone("test");
        doctor.setPassword("test");

        doThrow(new Exception()).when(pstmt).executeUpdate();

        boolean result = doctorDAO.registerDoctor(doctor);
        assertEquals(false, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testGetAllDoctor() {
        List<Doctor> doctors = doctorDAO.getAllDoctor();
        assertEquals(1, doctors.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllDoctorEmpty() {
        when(resultSet.next()).thenReturn(false);

        List<Doctor> doctors = doctorDAO.getAllDoctor();
        assertEquals(0, doctors.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetDoctorById() {
        Doctor doctor = doctorDAO.getDoctorById(1);
        assertEquals(1, doctor.getId());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetDoctorByIdNull() {
        Doctor doctor = doctorDAO.getDoctorById(0);
        assertEquals(null, doctor);
    }

    @Test
    public void testUpdateDoctor() {
        Doctor doctor = new Doctor();
        doctor.setFullName("test");
        doctor.setDateOfBirth("test");
        doctor.setQualification("test");
        doctor.setSpecialist("test");
        doctor.setEmail("test");
        doctor.setPhone("test");
        doctor.setPassword("test");

        when(pstmt.executeUpdate()).thenReturn(1);

        boolean result = doctorDAO.updateDoctor(doctor);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testUpdateDoctorNull() {
        Doctor doctor = null;

        boolean result = doctorDAO.updateDoctor(doctor);
        assertEquals(false, result);
    }

    @Test
    public void testUpdateDoctorException() {
        Doctor doctor = new Doctor();
        doctor.setFullName("test");
        doctor.setDateOfBirth("test");
        doctor.setQualification("test");
        doctor.setSpecialist("test");
        doctor.setEmail("test");
        doctor.setPhone("test");
        doctor.setPassword("test");

        doThrow(new Exception()).when(pstmt).executeUpdate();

        boolean result = doctorDAO.updateDoctor(doctor);
        assertEquals(false, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testDeleteDoctorById() {
        boolean result = doctorDAO.deleteDoctorById(1);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testDeleteDoctorByIdNull() {
        boolean result = doctorDAO.deleteDoctorById(0);
        assertEquals(false, result);
    }

    @Test
    public void testDeleteDoctorByIdException() {
        doThrow(new Exception()).when(pstmt).executeUpdate();

        boolean result = doctorDAO.deleteDoctorById(1);
        assertEquals(false, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testLoginDoctor() {
        Doctor doctor = doctorDAO.loginDoctor("test", "test");
        assertEquals(1, doctor.getId());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testLoginDoctorNull() {
        Doctor doctor = doctorDAO.loginDoctor("", "");
        assertEquals(null, doctor);
    }

    @Test
    public void testLoginDoctorException() {
        doThrow(new Exception()).when(pstmt).executeQuery();

        Doctor doctor = doctorDAO.loginDoctor("test", "test");
        assertEquals(null, doctor);
        verify(pstmt, times(1)).executeQuery();
    }
}