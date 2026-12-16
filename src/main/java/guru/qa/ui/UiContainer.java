package guru.qa.ui;

import guru.qa.service.Session;

public class UiContainer implements UiComponent {

    private final UiComponent[] components;

    public UiContainer(UiComponent... components) {
        this.components = components;
    }

    @Override
    public Session render(Session session) {
        Session currentSession = session;

        for (UiComponent component : components) {
            currentSession = component.render(currentSession);
        }
        return currentSession;
    }
}
