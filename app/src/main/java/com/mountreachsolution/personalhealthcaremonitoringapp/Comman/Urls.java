package com.mountreachsolution.personalhealthcaremonitoringapp.Comman;

public class Urls {
    public static final String OnlineAddress ="http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/";
    public static String OnlineImageAddress = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/Images/";
    public static final String urlLoginUser = OnlineAddress + "login_User.php";
    public static final String urlRegisterUser = OnlineAddress +"register_User.php";
    public static final String url_addProfilePhoto = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/addProfilePhoto.php";
    public static final String getExerciseVideoCategory = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/getExerciseVideoCategory.php";
    public static final String getExerciseVideoCategorywiseInfo = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/getExerciseVideoCategorywiseInfo.php";
    public static final String urlGetOnGoingMedicineandHistory = OnlineAddress+"getOnGoingMedicineandHistory.php";
    public static final String urlGetMyProfile = OnlineAddress + "get_my_profile.php";
    public static final String urlGetHospital = OnlineAddress+"get_hospital.php";
    public static final String urlBookMyAppointment = OnlineAddress+"book_My_Appointment.php";
    public static final String urlGetMyBooking = OnlineAddress+"get_my_booking.php";

    public static final String urlGetAllScholarship = OnlineAddress + "getAllScholarship.php";
    public static final String UrlAddAppliedForScholarship = OnlineAddress + "addAppliedForScholarship.php";
    public static final String urlGetScholarshipcategories = OnlineAddress + "getScholarshipCategory.php";
    public static final String urlGetCategorywiseScholarshipDetails = OnlineAddress + "getCategorywiseScholarshipDetails.php";
    public static final String getAppliedScholarshipDetails = OnlineAddress + "getAppliedScholarshipDetails.php";
    public static final String urlDeleteAppliedScholarship = OnlineAddress + "deleteAppliedScholarship.php";
    //Login Admin
    public static final String urlLoginAdmin = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/login_admin.php";
    public static final String urlAddDR = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/addDR.php";
    public static final String url_addDRProfilePhoto = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/addDRProfilePhoto.php";
    public static final String urlGetAllPatient = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/getAllPatient.php";
    public static final String urldeletecustomer = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/deletePatient.php";
    public static final String urlGetAllAppointment = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/getAllAppointment.php";
    public static final String OnlineExerciseImageAddress = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/Images/";
    public static final String urlDeleteExercise = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/deleteExercise.php";
    public static final String urlGetAllExercise = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/getAllExercise.php";
    public static final String urladdExercise = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/addExercise.php";
    public static final String addExerciseCategoryandImage = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/addExerciseCategoryTitle.php";
    public static final String addProfileofExerciseCategory = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Admin/addExerciseCategoryProfile.php";


    //Doctor API
    public static final String urlLoginDoctor = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Doctor/login_doctor.php";
    public static final String urlGetMyAppointment = "http://192.168.43.55:80/PersonalHealthcareMonitoringAPI/Doctor/getMyAppointment.php";


}