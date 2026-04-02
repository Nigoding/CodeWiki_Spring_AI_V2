package com.codewiki.agent.repository;

import com.codewiki.agent.config.AgentProperties;
import com.codewiki.agent.model.ModuleTree;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

@Repository
public class ModuleTreeRepository {

    private final ObjectMapper objectMapper;
    private final AgentProperties agentProperties;

    public ModuleTreeRepository(ObjectMapper objectMapper, AgentProperties agentProperties) {
        this.objectMapper = objectMapper;
        this.agentProperties = agentProperties;
    }

    public ModuleTree load(String workingDir) throws IOException {
        Path path = Paths.get(workingDir, agentProperties.getModuleTreeFilename());
        ModuleTree tree = new ModuleTree();
        if (!Files.exists(path)) {
            tree.setValues(new LinkedHashMap<String, Object>());
            return tree;
        }

        byte[] content = Files.readAllBytes(path);
        Map<String, Object> values = objectMapper.readValue(content, new TypeReference<Map<String, Object>>() { });
        tree.setValues(values);
        return tree;
    }

    public void save(ModuleTree tree, String workingDir) throws IOException {
        Path path = Paths.get(workingDir, agentProperties.getModuleTreeFilename());
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        byte[] content = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(tree.getValues())
                .getBytes(StandardCharsets.UTF_8);
        Files.write(path, content);
    }
}
