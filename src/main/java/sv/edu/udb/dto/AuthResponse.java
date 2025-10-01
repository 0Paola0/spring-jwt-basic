package sv.edu.udb.dto;

//Andrea Paola Calles Arias CA222101

public class AuthResponse {
    private String token;

    public AuthResponse(String token, String refreshToken) {
        this.token = token;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
}
