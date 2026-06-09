package com.salas.mcp;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public record Session(
        @JsonProperty("day") String day,
        @JsonProperty("time") String time,
        @JsonProperty("duration") String duration,
        @JsonProperty("title") String title,
        @JsonProperty("type") String type,
        @JsonProperty("room") String room,
        @JsonProperty("speakers") String[] speakers,
        @JsonProperty("track") List<String> track
) {
}
