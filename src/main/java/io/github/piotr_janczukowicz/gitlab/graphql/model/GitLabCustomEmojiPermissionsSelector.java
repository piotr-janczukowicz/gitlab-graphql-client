package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabCustomEmojiPermissionsSelector {

    boolean createCustomEmoji();

    boolean deleteCustomEmoji();

    boolean readCustomEmoji();
}
