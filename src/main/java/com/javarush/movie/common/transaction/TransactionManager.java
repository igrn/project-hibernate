package com.javarush.movie.common.transaction;

import com.javarush.movie.common.annotation.Component;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.concurrent.Callable;

@Component
@RequiredArgsConstructor
public class TransactionManager {
    private final SessionFactory sessionFactory;
    private final SessionHolder sessionHolder;

    public Object execute(Callable<?> action) throws Throwable {
        if (sessionHolder.hasSession()) return action.call();

        try (Session session = sessionFactory.openSession()) {
            sessionHolder.setSession(session);
            Transaction transaction = session.beginTransaction();
            try {
                Object result = action.call();
                transaction.commit();
                return result;
            } catch (Throwable throwable) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw throwable;
            } finally {
                sessionHolder.removeSession();
            }
        }
    }
}
