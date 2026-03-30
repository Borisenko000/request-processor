package edu.polina.requestprocessor.core.service.impl;

import edu.polina.requestprocessor.core.model.enums.Type;
import edu.polina.requestprocessor.core.service.StrategyService;
import edu.polina.requestprocessor.core.strategy.NotificationStrategy;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class StrategyServiceImpl implements StrategyService {

    private final List<NotificationStrategy> strategiesList;

    private Map<Type, NotificationStrategy> strategies;

    @PostConstruct
    public void init() {
        try {
            strategies = strategiesList.stream()
                    .collect(Collectors.toMap(NotificationStrategy::getType, s -> s));
            log.info("Инициализация стратегий прошла успешно. Количество стратегий: {}", strategies.size());
        } catch (Exception e) {
            log.error("Ошибка инициализации стратегий", e);
            throw e;
        }

    }

    @Override
    public NotificationStrategy defineStrategy(Type type) {
        if (strategies == null || strategies.isEmpty()) {
            throw new IllegalArgumentException("Стратегии уведомлений не инициализированы");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип уведомления не должен быть null");
        }
        NotificationStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегия для типа " + type + " не найдена");
        }
        return strategy;
    }

}
