package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralRemoteCredentialsInput(
        @Experimental @Nullable String username,
        @Experimental @Nullable String password,
        @Experimental @Nullable String authToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password}, {@code authToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabArtifactCentralRemoteCredentialsInput[username=" + username
                + ", password=<redacted>, authToken=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("username", username)
                .value("password", password)
                .value("authToken", authToken)
                .build();
    }
}
