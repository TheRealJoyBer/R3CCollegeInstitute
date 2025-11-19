public class Userdata {
 // Personal Information
    private String lastName;
    private String firstName;
    private String middleName;
    private String gender;
    private String birthdate;
    private String age;
    private String email;
    private String username;
    private String contactNo;
    private String address;
    private String password;

    // Parent Information
    private String parentName;
    private String parentEmail;
    private String parentRelation;
    private String parentContact;
    private String parentAddress;

    // Educational Background
    private String elementary;
    private String elementarySchoolYear;
    private String highschool;
    private String highschoolSchoolYear;
    private String seniorHighschool;
    private String seniorHighschoolSchoolYear;
    private String courseApplyingFor;
    private String yearLevel;
    private String studentCategory;
    
   public Userdata() {
    }
    
    // Constructor for personal information
    public Userdata(String lastName, String firstName, String middleName, String gender, 
                    String birthdate, String age, String email, String username, String contactNo, 
                    String address, String password) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.age = age;
        this.email = email;
        this.username = username;
        this.contactNo = contactNo;
        this.address = address;
        this.password = password;
    }

    // Constructor for parent information
    public void setParentInfo(String parentName, String parentEmail, String parentRelation, 
                              String parentContact, String parentAddress) {
        this.parentName = parentName;
        this.parentEmail = parentEmail;
        this.parentRelation = parentRelation;
        this.parentContact = parentContact;
        this.parentAddress = parentAddress;
    }

    // Constructor for educational background
    public void setEducationInfo(String elementary, String elementarySchoolYear, 
                                  String highschool, String highschoolSchoolYear,
                                  String seniorHighschool, String seniorHighschoolSchoolYear, 
                                  String courseApplyingFor, String yearLevel, String studentCategory) {
        this.elementary = elementary;
        this.elementarySchoolYear = elementarySchoolYear;
        this.highschool = highschool;
        this.highschoolSchoolYear = highschoolSchoolYear;
        this.seniorHighschool = seniorHighschool;
        this.seniorHighschoolSchoolYear = seniorHighschoolSchoolYear;
        this.courseApplyingFor = courseApplyingFor;
        this.yearLevel = yearLevel;
        this.studentCategory = studentCategory;
    }

    // Getters and Setters for all fields
    // Personal Info Getters and Setters
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBirthdate() { return birthdate; }
    public void setBirthdate(String birthdate) { this.birthdate = birthdate; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Parent Info Getters and Setters
    public String getParentName() { return parentName; }
    public void setParentName(String parentName) { this.parentName = parentName; }

    public String getParentEmail() { return parentEmail; }
    public void setParentEmail(String parentEmail) { this.parentEmail = parentEmail; }

    public String getParentRelation() { return parentRelation; }
    public void setParentRelation(String parentRelation) { this.parentRelation = parentRelation; }

    public String getParentContact() { return parentContact; }
    public void setParentContact(String parentContact) { this.parentContact = parentContact; }

    public String getParentAddress() { return parentAddress; }
    public void setParentAddress(String parentAddress) { this.parentAddress = parentAddress; }

    // Educational Background Getters and Setters
    public String getElementary() { return elementary; }
    public void setElementary(String elementary) { this.elementary = elementary; }

    public String getElementarySchoolYear() { return elementarySchoolYear; }
    public void setElementarySchoolYear(String elementarySchoolYear) { this.elementarySchoolYear = elementarySchoolYear; }

    public String getHighschool() { return highschool; }
    public void setHighschool(String highschool) { this.highschool = highschool; }

    public String getHighschoolSchoolYear() { return highschoolSchoolYear; }
    public void setHighschoolSchoolYear(String highschoolSchoolYear) { this.highschoolSchoolYear = highschoolSchoolYear; }

    public String getSeniorHighschool() { return seniorHighschool; }
    public void setSeniorHighschool(String seniorHighschool) { this.seniorHighschool = seniorHighschool; }

    public String getSeniorHighschoolSchoolYear() { return seniorHighschoolSchoolYear; }
    public void setSeniorHighschoolSchoolYear(String seniorHighschoolSchoolYear) { this.seniorHighschoolSchoolYear = seniorHighschoolSchoolYear; }

    public String getCourseApplyingFor() { return courseApplyingFor; }
    public void setCourseApplyingFor(String courseApplyingFor) { this.courseApplyingFor = courseApplyingFor; }

    public String getYearLevel() { return yearLevel; }
    public void setYearLevel(String yearLevel) { this.yearLevel = yearLevel; }

    public String getStudentCategory() { return studentCategory; }
    public void setStudentCategory(String studentCategory) { this.studentCategory = studentCategory; }

    // toString() method for easy display
    @Override
    public String toString() {
        return "Username: " + username + "\nName: " + firstName + " " + middleName + " " + lastName +
                "\nEmail: " + email + "\nAge: " + age + "\nGender: " + gender;
    }
}


