package com.javarush.movie.common.transaction;

import com.javarush.movie.common.annotation.Component;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import net.bytebuddy.implementation.bind.annotation.SuperCall;
import net.bytebuddy.matcher.ElementMatcher;

import java.util.Arrays;
import java.util.concurrent.Callable;

import static net.bytebuddy.matcher.ElementMatchers.*;

@Component
public class ProxyFactory {
    private final Interceptor interceptor;

    public ProxyFactory(TransactionManager transactionManager) {
        interceptor = new Interceptor(transactionManager);
    }

    public static boolean requiresProxy(Class<?> type) {
        return type.isAnnotationPresent(Transactional.class)
                || Arrays.stream(type.getMethods()).anyMatch(
                method -> method.isAnnotationPresent(Transactional.class));
    }

    @SuppressWarnings("resource")
    public <T> Class<? extends T> createProxy(Class<T> type) {
        ElementMatcher.Junction<MethodDescription> matcher =
                type.isAnnotationPresent(Transactional.class)
                        ? isPublic().and(not(isDeclaredBy(Object.class)))
                        : isAnnotatedWith(Transactional.class);

        return new ByteBuddy()
                .subclass(type)
                .method(matcher)
                .intercept(MethodDelegation.to(interceptor))
                .make()
                .load(type.getClassLoader())
                .getLoaded();
    }

    @RequiredArgsConstructor
    public static class Interceptor {
        private final TransactionManager transactionManager;

        @RuntimeType
        public Object intercept(@SuperCall Callable<?> superMethod) throws Throwable {
            return transactionManager.execute(superMethod);
        }
    }
}
