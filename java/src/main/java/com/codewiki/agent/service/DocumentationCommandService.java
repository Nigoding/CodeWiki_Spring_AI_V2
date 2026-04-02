package com.codewiki.agent.service;

import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;

public interface DocumentationCommandService {

    ModuleTree generateModule(ModuleTask task) throws Exception;
}
