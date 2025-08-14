package com.example.backend;

public class BCryptGenerator {

    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();  // Trả về mật khẩu mà không thay đổi
    }


    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return rawPassword.toString().equals(encodedPassword);  // So sánh trực tiếp mật khẩu
    }
}
