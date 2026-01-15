package Service;

public interface LoginService extends SuperService {
    boolean authenticate(String username, String password) throws Exception;
}