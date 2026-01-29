package interfaces;

public interface EmployeeValidator {
	
	public boolean isNicExists(String nic);
	public boolean isEmailExists(String email);
    public boolean isUsernameExists(String username);
    public boolean isAgeValid(int age);
    public boolean isNicExists(String nic, String empId); 
    public boolean isUsernameExists(String username, String empId);
    public boolean isEmailExists(String email, String empId);
    public boolean isProfilePicExists(String base64Pic);
 
}
