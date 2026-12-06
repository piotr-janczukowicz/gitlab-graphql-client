package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberRolesOrderByTest extends AbstractClosedStringEnumTest<GitLabMemberRolesOrderBy> {

    GitLabMemberRolesOrderByTest() {
        super(
                GitLabMemberRolesOrderBy.class,
                GitLabMemberRolesOrderBy::of,
                GitLabMemberRolesOrderBy::value,
                "unknown-value");
    }
}
