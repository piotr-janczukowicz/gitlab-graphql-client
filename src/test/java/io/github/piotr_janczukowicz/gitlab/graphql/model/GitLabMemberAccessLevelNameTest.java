package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMemberAccessLevelNameTest extends AbstractOpenStringEnumTest<GitLabMemberAccessLevelName> {

    GitLabMemberAccessLevelNameTest() {
        super(
                GitLabMemberAccessLevelName.class,
                GitLabMemberAccessLevelName::of,
                GitLabMemberAccessLevelName::value,
                "unknown-value",
                GitLabMemberAccessLevelName.UNRECOGNIZED);
    }
}
