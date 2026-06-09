package com.salas.mcp;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class SessionTools {
    private static final Logger LOG = LoggerFactory.getLogger(SessionTools.class);
    private List<Session> sessions = new ArrayList<>();
    private final ObjectMapper mapper;

    public SessionTools(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Tool(name = "spring-io-session", description = "Load sessions from spring io ")
    public List<Session> getSessions() {
        return sessions;
    }

    @PostConstruct
    private void init() {
        LOG.info("loading session from spring io ...");
        try (InputStream inputStream = SessionTools.class.getResourceAsStream("/data/sessions.json")) {
            if (inputStream == null) {
                LOG.error("Sessions file not found at /data/sessions.json");
                throw new RuntimeException("Sessions file not found");
            }
            ConferenceData conferenceData = mapper.readValue(inputStream, ConferenceData.class);
            Conference conference = conferenceData.conference();
            LOG.info("Successfully loaded {} sessions", conference.sessions().size());
            this.sessions = conference.sessions();
        } catch (Exception e) {
            LOG.error("Failed to load sessions", e);
            throw new RuntimeException("Failed to load sessions", e);
        }
    }
}
