package edu.polina.requestprocessor.core.service;

import edu.polina.requestprocessor.core.model.enums.Type;
import edu.polina.requestprocessor.core.strategy.NotificationStrategy;

public interface StrategyService {

    NotificationStrategy defineStrategy(Type type);
}
