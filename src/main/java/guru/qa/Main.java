package guru.qa;

import guru.qa.data.NoteRepository;
import guru.qa.data.UserRepository;
import guru.qa.service.Session;
import guru.qa.ui.LoginUiComponent;
import guru.qa.ui.MainUiComponent;
import guru.qa.ui.UiContainer;

public class Main {
    static void main() {

        new UiContainer(
            new LoginUiComponent(
                new UserRepository.MockUserRepository()
            ),
            new MainUiComponent(
                new NoteRepository.MockNoteRepository()
            )
        ).render(
            new Session.EmptySession()
        );
    }
}
