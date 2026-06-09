package com.salas.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ConferenceData(
        @JsonProperty("conference") Conference conference
) {
}

