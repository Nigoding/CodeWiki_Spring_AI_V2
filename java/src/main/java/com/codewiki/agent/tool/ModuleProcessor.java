package com.codewiki.agent.tool;

import com.codewiki.agent.model.ModuleTask;
import com.codewiki.agent.model.ModuleTree;

public interface ModuleProcessor {

    ModuleTree process(ModuleTask task) throws Exception;
}
