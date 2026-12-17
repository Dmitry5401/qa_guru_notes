package guru.qa;

import guru.qa.data.FileUserRepository;
import guru.qa.data.NoteRepository;
import guru.qa.service.Base64PasswordEncoder;
import guru.qa.service.Session;
import guru.qa.ui.LoginUiComponent;
import guru.qa.ui.MainUiComponent;
import guru.qa.ui.UiContainer;

import java.nio.file.Path;

public class Main {
    static void main() {

        new UiContainer(
            new LoginUiComponent(
                new FileUserRepository(
                    Path.of("users.csv")
                ),
                new Base64PasswordEncoder()
            ),
            new MainUiComponent(
                new NoteRepository.MockNoteRepository()
            )
        ).render(
            new Session.EmptySession()
        );
    }
}
