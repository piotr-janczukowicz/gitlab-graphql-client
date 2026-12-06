package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemAwardEmojiUpdateActionTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemAwardEmojiUpdateAction> {

    GitLabWorkItemAwardEmojiUpdateActionTest() {
        super(
                GitLabWorkItemAwardEmojiUpdateAction.class,
                GitLabWorkItemAwardEmojiUpdateAction::of,
                GitLabWorkItemAwardEmojiUpdateAction::value,
                "unknown-value");
    }
}
