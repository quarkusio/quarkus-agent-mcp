package io.quarkus.agent.mcp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreateToolsCommandTest {

    @Test
    void cliCommand_streamAndCustomPlatformBom() {
        List<String> streamCmd = CreateTools.buildCliStyleCommand(List.of("quarkus"), "org.acme", "my-app", null,
                null, null, null, null, null, "io.quarkus.platform:3.15", false, false);
        assertTrue(streamCmd.contains("--stream=io.quarkus.platform:3.15"));
        assertFalse(streamCmd.stream().anyMatch(s -> s.startsWith("--platform-bom")));

        List<String> bomCmd = CreateTools.buildCliStyleCommand(List.of("quarkus"), "org.acme", "my-app", null,
                null, null, "com.acme.platform", "acme-bom", "1.0.0", null, false, false);
        assertTrue(bomCmd.contains("--platform-bom=com.acme.platform:acme-bom:1.0.0"));

        List<String> mvnCmd = CreateTools.buildMavenCommand("org.acme", "my-app", null, null, null, null, null,
                null, "3.15", false, false);
        assertTrue(mvnCmd.contains("-Dstream=3.15"));
    }
}
