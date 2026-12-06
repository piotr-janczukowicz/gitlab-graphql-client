package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTrackingEventInputBuilder {

    private String action;
    private String category;
    private GitLabJson extra;
    private String label;
    private String property;
    private String value;

    private GitLabTrackingEventInputBuilder() {}

    public static GitLabTrackingEventInputBuilder builder() {
        return new GitLabTrackingEventInputBuilder();
    }

    public static GitLabTrackingEventInputBuilder builder(final GitLabTrackingEventInput from) {
        return new GitLabTrackingEventInputBuilder()
                .action(from.action())
                .category(from.category())
                .extra(from.extra())
                .label(from.label())
                .property(from.property())
                .value(from.value());
    }

    public GitLabTrackingEventInputBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabTrackingEventInputBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabTrackingEventInputBuilder extra(final GitLabJson extra) {
        this.extra = extra;
        return this;
    }

    public GitLabTrackingEventInputBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabTrackingEventInputBuilder property(final String property) {
        this.property = property;
        return this;
    }

    public GitLabTrackingEventInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabTrackingEventInput build() {
        return new GitLabTrackingEventInput(action, category, extra, label, property, value);
    }
}
