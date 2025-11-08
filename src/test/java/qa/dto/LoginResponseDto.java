package qa.dto;

import java.util.Objects;

/**
 * DTO для контента ответа при логине.
 */
public class LoginResponseDto {
    private String username;
    private String role;
    private String token;

    public LoginResponseDto() {
    }

    public LoginResponseDto(String username, String role, String token) {
        this.username = username;
        this.role = role;
        this.token = token;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getToken() {
        return token;
    }

    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LoginResponseDto that = (LoginResponseDto) o;
        return Objects.equals(username, that.username) && Objects.equals(role, that.role) && Objects.equals(token, that.token);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, role, token);
    }
}
