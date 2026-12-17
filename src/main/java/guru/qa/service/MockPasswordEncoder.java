package guru.qa.service;

public class MockPasswordEncoder implements PasswordEncoder{
    @Override
    public String encode(String password) {
        return password;
    }

    @Override
    public String decode(String password) {
        return password;
    }
}
