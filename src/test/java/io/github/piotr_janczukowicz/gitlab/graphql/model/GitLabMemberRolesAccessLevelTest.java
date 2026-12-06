package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberRolesAccessLevelTest extends AbstractClosedStringEnumTest<GitLabMemberRolesAccessLevel> {

    GitLabMemberRolesAccessLevelTest() {
        super(
                GitLabMemberRolesAccessLevel.class,
                GitLabMemberRolesAccessLevel::of,
                GitLabMemberRolesAccessLevel::value,
                "unknown-value");
    }
}
