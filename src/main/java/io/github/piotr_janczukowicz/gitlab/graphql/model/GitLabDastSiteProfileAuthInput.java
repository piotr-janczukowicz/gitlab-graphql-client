package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteProfileAuthInput(
        @Nullable Boolean enabled,
        @Nullable String url,
        @Nullable String usernameField,
        @Nullable String passwordField,
        @Nullable String username,
        @Nullable String password,
        @Nullable String submitField) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabDastSiteProfileAuthInput[enabled=" + enabled + ", url=" + url + ", usernameField=" + usernameField
                + ", passwordField=" + passwordField + ", username=" + username + ", password=<redacted>, submitField="
                + submitField + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("enabled", enabled)
                .value("url", url)
                .value("usernameField", usernameField)
                .value("passwordField", passwordField)
                .value("username", username)
                .value("password", password)
                .value("submitField", submitField)
                .build();
    }
}
