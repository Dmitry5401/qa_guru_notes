package guru.qa.ui;

import guru.qa.data.NoteRepository;
import guru.qa.domain.Note;
import guru.qa.domain.User;
import guru.qa.service.Session;

import javax.swing.*;
import java.util.List;

public class MainUiComponent implements UiComponent {

    private final NoteRepository noteRepository;

    public MainUiComponent(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public Session render(Session session) {
        final User user = session.unwrap();
        List<Note> currentNotes = noteRepository.findAllByUsername(user.username());
        renderNotes(currentNotes);

        return session;
    }

    private void renderNotes(List<Note> notes){
        JOptionPane.showMessageDialog(
            null,
            notes,
            "Current notes: ",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
