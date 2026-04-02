package com.codewiki.agent.repository;

import com.codewiki.agent.config.AgentProperties;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Repository
public class DocRepository {

    private final AgentProperties agentProperties;

    public DocRepository(AgentProperties agentProperties) {
        this.agentProperties = agentProperties;
    }

    public boolean overviewExists(String workingDir) {
        return Files.exists(Paths.get(workingDir, agentProperties.getOverviewFilename()));
    }

    public boolean moduleDocExists(String workingDir, String moduleName) {
        return Files.exists(Paths.get(workingDir, moduleName + ".md"));
    }

    public void writeModuleDoc(String workingDir, String moduleName, String content) throws IOException {
        Path path = Paths.get(workingDir, moduleName + ".md");
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.write(path, content.getBytes(StandardCharsets.UTF_8));
    }
}
