package qa.dto;

import java.util.Objects;

/**
 * DTO для общего ответа API.
 */
public class ApiResponseDto {
    private String code;
    private LoginResponseDto content;

    public ApiResponseDto() {
    }

    public ApiResponseDto(String code, LoginResponseDto content) {
        this.code = code;
        this.content = content;
    }

    public String getCode() {
        return code;
    }

    public LoginResponseDto getContent() {
        return content;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setContent(LoginResponseDto content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ApiResponseDto that = (ApiResponseDto) o;
        return Objects.equals(code, that.code) && Objects.equals(content, that.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, content);
    }
}
