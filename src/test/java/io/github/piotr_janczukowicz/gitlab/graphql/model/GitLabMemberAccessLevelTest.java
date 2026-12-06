package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberAccessLevelTest extends AbstractClosedStringEnumTest<GitLabMemberAccessLevel> {

    GitLabMemberAccessLevelTest() {
        super(
                GitLabMemberAccessLevel.class,
                GitLabMemberAccessLevel::of,
                GitLabMemberAccessLevel::value,
                "unknown-value");
    }
}
