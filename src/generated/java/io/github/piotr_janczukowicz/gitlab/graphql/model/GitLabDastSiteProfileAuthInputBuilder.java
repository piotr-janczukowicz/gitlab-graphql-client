package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastSiteProfileAuthInputBuilder {

    private Boolean enabled;
    private String url;
    private String usernameField;
    private String passwordField;
    private String username;
    private String password;
    private String submitField;

    private GitLabDastSiteProfileAuthInputBuilder() {}

    public static GitLabDastSiteProfileAuthInputBuilder builder() {
        return new GitLabDastSiteProfileAuthInputBuilder();
    }

    public static GitLabDastSiteProfileAuthInputBuilder builder(final GitLabDastSiteProfileAuthInput from) {
        return new GitLabDastSiteProfileAuthInputBuilder()
                .enabled(from.enabled())
                .url(from.url())
                .usernameField(from.usernameField())
                .passwordField(from.passwordField())
                .username(from.username())
                .password(from.password())
                .submitField(from.submitField());
    }

    public GitLabDastSiteProfileAuthInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder usernameField(final String usernameField) {
        this.usernameField = usernameField;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder passwordField(final String passwordField) {
        this.passwordField = passwordField;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabDastSiteProfileAuthInputBuilder submitField(final String submitField) {
        this.submitField = submitField;
        return this;
    }

    public GitLabDastSiteProfileAuthInput build() {
        return new GitLabDastSiteProfileAuthInput(enabled, url, usernameField, passwordField, username, password, submitField);
    }
}
