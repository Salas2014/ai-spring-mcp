package com.salas.mcp;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public record Conference(
        @JsonProperty("name") String name,
        @JsonProperty("year") Integer year,
        @JsonProperty("dates") String[] dates,
        @JsonProperty("location") String location,
        @JsonProperty("tracks") List<String> tracks,
        @JsonProperty("rooms") List<String> rooms,
        @JsonProperty("sessions") List<Session> sessions
) {
}
