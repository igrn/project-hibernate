package com.javarush.movie.common.transaction;

import com.javarush.movie.common.annotation.Component;
import org.hibernate.Session;

import java.util.Objects;

import static com.javarush.movie.constant.Message.*;

@Component
public class SessionHolder {
    private final ThreadLocal<Session> session = new ThreadLocal<>();

    public boolean hasSession() {
        return session.get() != null;
    }

    public Session getSession() {
        return Objects.requireNonNull(session.get(), SESSION_NOT_FOUND);
    }

    public void setSession(Session session) {
        this.session.set(session);
    }

    public void removeSession() {
        session.remove();
    }
}
